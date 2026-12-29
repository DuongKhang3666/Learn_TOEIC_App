package com.khang.toeic.core.data

import androidx.room.withTransaction
import com.khang.toeic.core.content.toModel
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.entity.DailyStatEntity
import com.khang.toeic.core.database.entity.VocabCardEntity
import com.khang.toeic.core.database.entity.VocabReviewLogEntity
import com.khang.toeic.core.model.CardOrigin
import com.khang.toeic.core.model.CardState
import com.khang.toeic.core.model.VocabItem
import com.khang.toeic.core.srs.Rating
import com.khang.toeic.core.srs.FsrsScheduler
import com.khang.toeic.core.srs.SrsCard
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import com.khang.toeic.core.datastore.UserPreferencesRepository
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import javax.inject.Inject

/** A word with its SRS card (null = never studied). */
data class StudyWord(val vocab: VocabItem, val card: SrsCard?) {
    val status: WordStatus
        get() = when {
            card == null -> WordStatus.UNSTARTED
            card.state == CardState.NEW -> WordStatus.NEW
            card.isMature -> WordStatus.KNOWN
            else -> WordStatus.LEARNING
        }
}

/** What [VocabStudyRepository.undo] needs to put a card back as it was before a rating. */
data class UndoToken(val vocabId: String, val previous: VocabCardEntity?, val logId: Long, val reviewedAt: Long)

data class RateResult(val card: SrsCard, val undo: UndoToken)

/** Forgotten this many times after learning = a leech, "từ hay quên" (Anki uses 8; 3 suits a word list). */
const val LEECH_LAPSES = 3

/** Notebook filter (spec 5.5): not in notebook / new / learning / known. */
enum class WordStatus { UNSTARTED, NEW, LEARNING, KNOWN }

data class VocabSummary(
    val dueCount: Int = 0,
    /** New words that may still be started today (daily limit and pool size). */
    val newAvailable: Int = 0,
    val reviewedToday: Int = 0,
    val newStartedToday: Int = 0,
    val notebookCount: Int = 0,
    val knownCount: Int = 0,
    val totalWords: Int = 0,
)

interface VocabStudyRepository {
    fun observeSummary(newPerDay: Int): Flow<VocabSummary>
    fun observeDueCount(): Flow<Int>

    /** Every word with its card, for the notebook / topic lists. */
    fun observeWords(): Flow<List<StudyWord>>

    /** Cards due now (learning first, then oldest due). */
    suspend fun getDue(limit: Int): List<StudyWord>

    /** Next new words: words the user added first, then unstudied words from the easiest level. */
    suspend fun getNew(limit: Int): List<StudyWord>
    suspend fun getAllVocab(): List<VocabItem>

    /** Applies [rating], logs it and counts it in today's stats; returns the updated card. */
    suspend fun rate(vocabId: String, rating: Rating): RateResult

    /** Takes back a rating: restores the card, deletes its log entry and today's count. */
    suspend fun undo(token: UndoToken)

    /** Words forgotten again and again ("từ hay quên"), most-forgotten first. */
    fun observeLeeches(): Flow<List<StudyWord>>

    /** Time until due (ms) that each rating would give [card] (null = a word never studied). */
    fun preview(card: SrsCard?): Map<Rating, Long>

    /** Adds every word of [topic] that has no card yet as a NEW card; returns how many. */
    suspend fun addTopic(topic: String): Int
    suspend fun add(vocabId: String): Boolean
    suspend fun remove(vocabId: String)
    suspend fun reviewsToday(): Int

    /** Adds the time spent in a study session to today's stats. */
    suspend fun addStudyTime(ms: Long)

    /** Recall of learnt cards over the last [days] days: (remembered, reviewed). */
    fun observeRetention(days: Int = 30): Flow<Pair<Int, Int>>

    /** Learnt cards coming due on each of the next [days] days (index 0 = today, overdue included). */
    fun observeForecast(days: Int = 14): Flow<List<Int>>
}

@OptIn(ExperimentalCoroutinesApi::class)
class DefaultVocabStudyRepository(
    private val db: AppDatabase,
    private val clock: Clock,
    /** Target recall chosen in Settings (FSRS desired retention). */
    private val desiredRetention: suspend () -> Double,
) : VocabStudyRepository {

    @Inject
    constructor(db: AppDatabase, clock: Clock, preferences: UserPreferencesRepository) :
        this(db, clock, { preferences.userPreferences.first().desiredRetention.toDouble() })

    /** Tests: the default 90% retention. */
    constructor(db: AppDatabase, clock: Clock) : this(db, clock, { FsrsScheduler.DESIRED_RETENTION })

    private val cards = db.vocabCardDao()
    private val vocab = db.vocabDao()
    private val dailyStats = db.dailyStatDao()
    @Volatile private var scheduler = FsrsScheduler()

    /** Rebuilds the scheduler when the retention setting changed (cheap: it only holds constants). */
    private suspend fun refreshScheduler() {
        val r = desiredRetention()
        if (r != scheduler.retention) scheduler = FsrsScheduler(desiredRetention = r)
    }

    private fun startOfToday(): Long =
        LocalDate.now(clock).atStartOfDay(clock.zone).toInstant().toEpochMilli()

    /**
     * "Now" and "today" move: the queries are re-run every minute so learning cards that come
     * due, and the day rollover, show up without leaving the screen.
     */
    private fun minuteTicks(): Flow<Long> = flow {
        while (true) {
            emit(clock.millis())
            delay(TICK_MS)
        }
    }

    override fun observeSummary(newPerDay: Int): Flow<VocabSummary> =
        minuteTicks().flatMapLatest { summaryAt(newPerDay, it) }.distinctUntilChanged()

    private fun summaryAt(newPerDay: Int, now: Long): Flow<VocabSummary> {
        val since = startOfToday()
        val counts = combine(
            cards.observeDueCount(now),
            cards.observeReviewsSince(since),
            cards.observeIntroducedSince(since),
            cards.observeNewCount(),
            vocab.observeUnstartedCount(),
        ) { due, reviewed, introduced, newCards, unstarted ->
            VocabSummary(
                dueCount = due,
                newAvailable = minOf((newPerDay - introduced).coerceAtLeast(0), newCards + unstarted),
                reviewedToday = reviewed,
                newStartedToday = introduced,
            )
        }
        return combine(counts, cards.observeCount(), cards.observeMatureCount(), vocab.observeCount()) { s, notebook, known, total ->
            s.copy(notebookCount = notebook, knownCount = known, totalWords = total)
        }
    }

    override fun observeDueCount(): Flow<Int> =
        minuteTicks().flatMapLatest { cards.observeDueCount(it) }.distinctUntilChanged()

    override fun observeWords(): Flow<List<StudyWord>> =
        combine(vocab.observeAll(), cards.observeAll()) { words, allCards ->
            val byId = allCards.associateBy { it.vocabId }
            words.map { StudyWord(it.toModel(), byId[it.id]?.toSrs()) }
        }

    override suspend fun getDue(limit: Int): List<StudyWord> {
        refreshScheduler()
        if (limit <= 0) return emptyList()
        val due = cards.getDue(clock.millis(), limit)
            .sortedWith(compareBy<VocabCardEntity> { it.state == CardState.REVIEW }.thenBy { it.dueAt })
        return withVocab(due)
    }

    override suspend fun getNew(limit: Int): List<StudyWord> {
        refreshScheduler()
        if (limit <= 0) return emptyList()
        val added = withVocab(cards.getNew(limit))
        val rest = limit - added.size
        val unstarted = if (rest > 0) vocab.getUnstarted(rest).map { StudyWord(it.toModel(), null) } else emptyList()
        return added + unstarted
    }

    override suspend fun getAllVocab(): List<VocabItem> = vocab.observeAll().first().map { it.toModel() }

    private suspend fun withVocab(list: List<VocabCardEntity>): List<StudyWord> {
        if (list.isEmpty()) return emptyList()
        val words = list.map { it.vocabId }.chunked(900).flatMap { vocab.getByIds(it) }.associateBy { it.id }
        return list.mapNotNull { c -> words[c.vocabId]?.let { StudyWord(it.toModel(), c.toSrs()) } }
    }

    override suspend fun rate(vocabId: String, rating: Rating): RateResult = db.withTransaction {
        refreshScheduler()
        val now = clock.millis()
        val existing = cards.get(vocabId)
        val before = existing?.toSrs() ?: SrsCard()
        val after = scheduler.review(before, rating, now)
        cards.upsert(
            VocabCardEntity(
                vocabId = vocabId,
                state = after.state,
                ease = after.ease,
                intervalDays = after.intervalDays,
                step = after.step,
                reps = after.reps,
                lapses = after.lapses,
                dueAt = after.dueAt,
                lastReviewAt = after.lastReviewAt,
                origin = existing?.origin ?: CardOrigin.SYSTEM,
                addedAt = existing?.addedAt ?: now,
                stability = after.stability,
                difficulty = after.difficulty,
            ),
        )
        val logId = cards.insertLog(
            VocabReviewLogEntity(
                vocabId = vocabId,
                rating = rating.value,
                reviewedAt = now,
                prevIntervalDays = before.intervalDays,
                newIntervalDays = after.intervalDays,
            ),
        )
        val today = Instant.ofEpochMilli(now).atZone(clock.zone).toLocalDate()
        val stat = dailyStats.get(today) ?: DailyStatEntity(date = today)
        dailyStats.upsert(stat.copy(cardsReviewed = stat.cardsReviewed + 1, xp = stat.xp + XP_PER_CARD))
        RateResult(after, UndoToken(vocabId, existing, logId, now))
    }

    override suspend fun undo(token: UndoToken): Unit = db.withTransaction {
        if (token.previous == null) cards.delete(token.vocabId) else cards.upsert(token.previous)
        cards.deleteLog(token.logId)
        val day = Instant.ofEpochMilli(token.reviewedAt).atZone(clock.zone).toLocalDate()
        dailyStats.get(day)?.let {
            dailyStats.upsert(
                it.copy(cardsReviewed = (it.cardsReviewed - 1).coerceAtLeast(0), xp = (it.xp - XP_PER_CARD).coerceAtLeast(0)),
            )
        }
    }

    override fun observeLeeches(): Flow<List<StudyWord>> =
        combine(vocab.observeAll(), cards.observeLeeches(LEECH_LAPSES)) { words, leeches ->
            val byId = words.associateBy { it.id }
            leeches.mapNotNull { c -> byId[c.vocabId]?.let { StudyWord(it.toModel(), c.toSrs()) } }
        }

    override fun observeRetention(days: Int): Flow<Pair<Int, Int>> {
        val since = startOfToday() - (days - 1) * DAY_MS
        return combine(cards.observeMatureRecallsSince(since), cards.observeMatureReviewsSince(since)) { ok, all -> ok to all }
    }

    override fun observeForecast(days: Int): Flow<List<Int>> {
        val start = startOfToday()
        return cards.observeDueTimesBefore(start + days * DAY_MS).map { times ->
            val out = IntArray(days)
            times.forEach { t -> out[((t - start) / DAY_MS).toInt().coerceIn(0, days - 1)]++ }
            out.toList()
        }
    }

    override fun preview(card: SrsCard?): Map<Rating, Long> = scheduler.preview(card ?: SrsCard(), clock.millis())

    override suspend fun addTopic(topic: String): Int = db.withTransaction {
        val now = clock.millis()
        val fresh = vocab.getByTopic(topic).filter { cards.get(it.id) == null }
        cards.upsertAll(fresh.map { VocabCardEntity(vocabId = it.id, dueAt = now, origin = CardOrigin.USER, addedAt = now) })
        fresh.size
    }

    override suspend fun add(vocabId: String): Boolean {
        if (cards.get(vocabId) != null) return false
        val now = clock.millis()
        cards.upsert(VocabCardEntity(vocabId = vocabId, dueAt = now, origin = CardOrigin.USER, addedAt = now))
        return true
    }

    override suspend fun remove(vocabId: String) = cards.delete(vocabId)

    override suspend fun reviewsToday(): Int = cards.countReviewsSince(startOfToday())

    override suspend fun addStudyTime(ms: Long) {
        if (ms <= 0) return
        db.withTransaction {
            val today = LocalDate.now(clock)
            val stat = dailyStats.get(today) ?: DailyStatEntity(date = today)
            dailyStats.upsert(stat.copy(studyMs = stat.studyMs + ms))
        }
    }

    private companion object {
        const val XP_PER_CARD = 1
        const val TICK_MS = 60_000L
        const val DAY_MS = 86_400_000L
    }
}

internal fun VocabCardEntity.toSrs() = SrsCard(
    state = state,
    ease = ease,
    intervalDays = intervalDays,
    step = step,
    reps = reps,
    lapses = lapses,
    dueAt = dueAt,
    lastReviewAt = lastReviewAt,
    stability = stability,
    difficulty = difficulty,
)
