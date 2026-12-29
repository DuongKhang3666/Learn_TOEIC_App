package com.khang.toeic.core.data

import androidx.room.withTransaction
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.entity.DailyStatEntity
import com.khang.toeic.core.database.entity.PracticeScoreEntity
import com.khang.toeic.core.database.entity.VocabCardEntity
import com.khang.toeic.core.database.entity.VocabEntity
import com.khang.toeic.core.model.CardOrigin
import com.khang.toeic.core.model.ContentSource
import com.khang.toeic.core.model.VocabItem
import com.khang.toeic.core.content.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Clock
import java.time.Instant
import javax.inject.Inject
import javax.inject.Singleton

/** Best result of a fixed practice set; [pct] is 0–100. */
data class SetScore(val best: Int, val total: Int, val attempts: Int) {
    val pct: Int get() = if (total == 0) 0 else best * 100 / total
    val passed: Boolean get() = pct >= PracticeSets.PASS_PCT
}

/**
 * Fixed practice sets (vocab quiz lessons, sentence builder sets, confusable groups, find-the-error
 * topics): the best score of each, the XP they earn, and how a list of sets is split.
 */
@Singleton
class PracticeSets @Inject constructor(
    private val db: AppDatabase,
    private val clock: Clock,
) {
    private val scores = db.practiceScoreDao()
    private val stats = db.dailyStatDao()

    fun observeScores(): Flow<Map<String, SetScore>> =
        scores.observeAll().map { list -> list.associate { it.setId to SetScore(it.best, it.total, it.attempts) } }

    /** Saves a finished set (keeps the best score) and adds the day's XP and question counts. */
    suspend fun record(setId: String, correct: Int, total: Int): SetScore = db.withTransaction {
        val now = clock.millis()
        val old = scores.get(setId)
        val best = maxOf(old?.best ?: 0, correct)
        scores.upsert(PracticeScoreEntity(setId, best, total, (old?.attempts ?: 0) + 1, now))
        val day = Instant.ofEpochMilli(now).atZone(clock.zone).toLocalDate()
        val stat = stats.get(day) ?: DailyStatEntity(date = day)
        stats.upsert(stat.copy(questions = stat.questions + total, correct = stat.correct + correct, xp = stat.xp + correct + XP_PER_SET))
        SetScore(best, total, (old?.attempts ?: 0) + 1)
    }

    companion object {
        const val PASS_PCT = 70
        const val SET_SIZE = 10
        const val XP_PER_SET = 5

        /** Splits [items] into sets of about [SET_SIZE]; a short tail joins the previous set. */
        fun <T> chunk(items: List<T>, size: Int = SET_SIZE): List<List<T>> {
            if (items.size <= size) return listOf(items).filter { it.isNotEmpty() }
            val sets = items.chunked(size).toMutableList()
            if (sets.size > 1 && sets.last().size < size / 2) {
                val tail = sets.removeAt(sets.lastIndex)
                sets[sets.lastIndex] = sets.last() + tail
            }
            return sets
        }

        /** Index of the first set not yet passed (the one to do next), or null when all are passed. */
        fun nextIndex(ids: List<String>, scores: Map<String, SetScore>): Int? =
            ids.indexOfFirst { scores[it]?.passed != true }.takeIf { it >= 0 }
    }
}

/** Words the learner adds by hand ("Từ của tôi"). Stored as imported vocab, so backups keep them. */
@Singleton
class MyWordsRepository @Inject constructor(
    private val db: AppDatabase,
    private val clock: Clock,
) {
    private val vocab = db.vocabDao()
    private val cards = db.vocabCardDao()

    fun observe(): Flow<List<VocabItem>> = vocab.observeByTopic(TOPIC).map { list -> list.map { it.toModel() }.sortedBy { it.word.lowercase() } }

    /** Bundled words spelled like [word], so the learner adds those instead of typing a meaning. */
    suspend fun findExisting(word: String): List<VocabItem> {
        val w = word.trim()
        if (w.isEmpty()) return emptyList()
        return vocab.getByWord(w).map { it.toModel() }
    }

    /** Adds a word of your own and puts it in the flashcards. Returns its id. */
    suspend fun add(word: String, meaningVi: String, pos: String, exampleEn: String?, exampleVi: String?): String = db.withTransaction {
        val now = clock.millis()
        val id = "$ID_PREFIX$now"
        vocab.upsertVocab(
            listOf(
                VocabEntity(
                    id = id, word = word.trim(), ipaUs = null, ipaUk = null, pos = pos.trim().ifEmpty { "n" },
                    meaningVi = meaningVi.trim(), definitionEn = null,
                    exampleEn = exampleEn?.trim()?.ifEmpty { null }, exampleVi = exampleVi?.trim()?.ifEmpty { null },
                    collocations = emptyList(), wordFamily = emptyList(), synonyms = emptyList(),
                    topic = TOPIC, level = 1, source = ContentSource.IMPORTED,
                ),
            ),
        )
        cards.upsert(VocabCardEntity(vocabId = id, dueAt = now, origin = CardOrigin.USER, addedAt = now))
        id
    }

    suspend fun delete(id: String) = db.withTransaction {
        if (!id.startsWith(ID_PREFIX)) return@withTransaction
        cards.delete(id)
        vocab.deleteById(id)
    }

    companion object {
        const val TOPIC = "mine"
        const val ID_PREFIX = "my_"
    }
}
