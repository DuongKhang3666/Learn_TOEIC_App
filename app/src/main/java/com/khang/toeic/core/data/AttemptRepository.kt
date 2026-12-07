package com.khang.toeic.core.data

import androidx.room.withTransaction
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.entity.AttemptAnswerEntity
import com.khang.toeic.core.database.entity.AttemptEntity
import com.khang.toeic.core.database.entity.DailyStatEntity
import com.khang.toeic.core.database.entity.MistakeEntity
import com.khang.toeic.core.database.dao.QuestionStatRow
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.AttemptStatus
import com.khang.toeic.core.model.MistakeStatus
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SessionMode
import com.khang.toeic.core.scoring.ScoreEstimate
import com.khang.toeic.core.scoring.ScoreLevel
import com.khang.toeic.core.scoring.TestScore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import javax.inject.Inject

/** One test or practice session (domain view of `attempt`). */
data class Attempt(
    val id: Long,
    val testId: String?,
    val kind: AttemptKind,
    val mode: SessionMode,
    val partFilter: Int?,
    val questionIds: List<String>,
    val startedAt: Long,
    val finishedAt: Long?,
    val status: AttemptStatus,
    val elapsedMs: Long,
    val currentIndex: Int,
    val interrupted: Boolean,
    val listeningRaw: Int?,
    val listeningTotal: Int?,
    val readingRaw: Int?,
    val readingTotal: Int?,
    val listeningScaled: Int?,
    val readingScaled: Int?,
    val estLow: Int?,
    val estHigh: Int?,
    val timeLimitMs: Long? = null,
) {
    /** Estimated total L&R score, if the attempt was scored. */
    val total: ScoreEstimate?
        get() {
            if (listeningScaled == null && readingScaled == null) return null
            val score = (listeningScaled ?: 5) + (readingScaled ?: 5)
            return ScoreEstimate(score, estLow ?: score, estHigh ?: score)
        }

    val level: ScoreLevel? get() = total?.let { ScoreLevel.forTotal(it.score) }
}

data class AttemptAnswer(
    val questionId: String,
    val selectedIndex: Int?,
    val isCorrect: Boolean,
    val timeMs: Long,
    val flagged: Boolean,
)

interface AttemptRepository {
    /**
     * Creates an IN_PROGRESS attempt over [groups] (questions in display order). Any other
     * unfinished attempt is marked INTERRUPTED: only the newest one can be resumed.
     */
    suspend fun start(
        testId: String?,
        kind: AttemptKind,
        mode: SessionMode,
        groups: List<QuestionGroup>,
        partFilter: Int? = null,
        timeLimitMs: Long? = null,
    ): Long

    suspend fun getAttempt(id: Long): Attempt?
    fun observeInProgress(): Flow<Attempt?>
    fun observeFinished(limit: Int = 50): Flow<List<Attempt>>
    fun observeFinishedByKinds(kinds: List<AttemptKind>): Flow<List<Attempt>>

    suspend fun getAnswers(attemptId: Long): List<AttemptAnswer>
    suspend fun saveAnswer(attemptId: Long, answer: AttemptAnswer)
    suspend fun saveProgress(attemptId: Long, currentIndex: Int, elapsedMs: Long, interrupted: Boolean)

    /**
     * Marks the attempt DONE, stores the score, updates the mistake notebook and today's stats
     * in one transaction. With [scaled] false only the raw counts are kept (practice, unit checks).
     */
    suspend fun finish(attemptId: Long, elapsedMs: Long, score: TestScore?, scaled: Boolean = true): Attempt

    suspend fun discard(attemptId: Long)

    /** CSV of per-question accuracy and answer choices (weakness #3: recalibrating `d=`). */
    suspend fun questionStatsCsv(): String
}

class DefaultAttemptRepository @Inject constructor(
    private val db: AppDatabase,
    private val clock: Clock,
) : AttemptRepository {

    private val attemptDao = db.attemptDao()
    private val mistakeDao = db.mistakeDao()
    private val dailyStatDao = db.dailyStatDao()

    override suspend fun start(
        testId: String?,
        kind: AttemptKind,
        mode: SessionMode,
        groups: List<QuestionGroup>,
        partFilter: Int?,
        timeLimitMs: Long?,
    ): Long {
        require(groups.isNotEmpty()) { "an attempt needs at least one group" }
        return db.withTransaction {
            attemptDao.abandonInProgress()
            attemptDao.insert(
                AttemptEntity(
                    testId = testId,
                    kind = kind,
                    mode = mode,
                    partFilter = partFilter,
                    questionIds = groups.flatMap { g -> g.questions.map { it.id } },
                    startedAt = clock.millis(),
                    timeLimitMs = timeLimitMs,
                ),
            )
        }
    }

    override suspend fun getAttempt(id: Long) = attemptDao.getById(id)?.toModel()

    override fun observeInProgress() = attemptDao.observeLatestInProgress().map { it?.toModel() }

    override fun observeFinished(limit: Int) =
        attemptDao.observeRecentFinished(limit).map { list -> list.map { it.toModel() } }

    override fun observeFinishedByKinds(kinds: List<AttemptKind>) =
        attemptDao.observeFinishedByKinds(kinds).map { list -> list.map { it.toModel() } }

    override suspend fun getAnswers(attemptId: Long) = attemptDao.getAnswers(attemptId).map {
        AttemptAnswer(it.questionId, it.selectedIndex, it.isCorrect, it.timeMs, it.flagged)
    }

    override suspend fun saveAnswer(attemptId: Long, answer: AttemptAnswer) = db.withTransaction {
        val existing = attemptDao.getAnswer(attemptId, answer.questionId)
        // Practice: the first choice is final, so the notebook and today's stats are updated at
        // once (sessions are often left without submitting).
        val firstPracticeAnswer = answer.selectedIndex != null && existing?.selectedIndex == null &&
            attemptDao.getById(attemptId)?.mode == SessionMode.PRACTICE
        attemptDao.upsertAnswer(
            AttemptAnswerEntity(
                id = existing?.id ?: 0,
                attemptId = attemptId,
                questionId = answer.questionId,
                selectedIndex = answer.selectedIndex,
                isCorrect = answer.isCorrect,
                timeMs = answer.timeMs,
                flagged = answer.flagged,
                answeredAt = clock.millis(),
            ),
        )
        if (firstPracticeAnswer) {
            val now = clock.millis()
            val today = today(now)
            updateMistake(attemptDao.getAnswer(attemptId, answer.questionId)!!, now, today)
            addToDailyStat(today, questions = 1, correct = if (answer.isCorrect) 1 else 0, studyMs = 0, sessions = 0)
        }
    }

    override suspend fun saveProgress(attemptId: Long, currentIndex: Int, elapsedMs: Long, interrupted: Boolean) =
        attemptDao.updateProgress(attemptId, currentIndex, elapsedMs, interrupted)

    override suspend fun finish(attemptId: Long, elapsedMs: Long, score: TestScore?, scaled: Boolean): Attempt = db.withTransaction {
        val attempt = checkNotNull(attemptDao.getById(attemptId)) { "attempt $attemptId not found" }
        check(attempt.status == AttemptStatus.IN_PROGRESS) { "attempt $attemptId already finished" }
        val now = clock.millis()
        val total = score?.total?.takeIf { scaled }
        val finished = attempt.copy(
            finishedAt = now,
            status = AttemptStatus.DONE,
            elapsedMs = elapsedMs,
            interrupted = false,
            listeningRaw = score?.listening?.correct,
            listeningTotal = score?.listening?.total,
            readingRaw = score?.reading?.correct,
            readingTotal = score?.reading?.total,
            listeningScaled = score?.listening?.estimate?.score?.takeIf { scaled },
            readingScaled = score?.reading?.estimate?.score?.takeIf { scaled },
            estLow = total?.low,
            estHigh = total?.high,
        )
        attemptDao.update(finished)

        val today = today(now)
        if (attempt.mode == SessionMode.EXAM) {
            val answers = attemptDao.getAnswers(attemptId).filter { it.selectedIndex != null }
            answers.forEach { updateMistake(it, now, today) }
            addToDailyStat(today, answers.size, answers.count { it.isCorrect }, elapsedMs, sessions = 1)
        } else {
            // Practice answers were counted one by one in saveAnswer.
            addToDailyStat(today, questions = 0, correct = 0, studyMs = elapsedMs, sessions = 1)
        }
        finished.toModel()
    }

    private suspend fun addToDailyStat(today: LocalDate, questions: Int, correct: Int, studyMs: Long, sessions: Int) {
        val stat = dailyStatDao.get(today) ?: DailyStatEntity(date = today)
        dailyStatDao.upsert(
            stat.copy(
                studyMs = stat.studyMs + studyMs.coerceAtLeast(0),
                questions = stat.questions + questions,
                correct = stat.correct + correct,
                xp = stat.xp + correct * XP_PER_CORRECT + sessions * XP_PER_SESSION,
            ),
        )
    }

    /** Spec 5.10 + spaced review: wrong → OPEN, due tomorrow; right on review days → 3 d, 7 d, then FIXED. */
    private suspend fun updateMistake(answer: AttemptAnswerEntity, now: Long, today: LocalDate) {
        val existing = mistakeDao.get(answer.questionId)
        if (!answer.isCorrect) {
            mistakeDao.upsert(
                existing?.copy(
                    lastWrongAt = now,
                    wrongCount = existing.wrongCount + 1,
                    correctStreak = 0,
                    status = MistakeStatus.OPEN,
                    nextReviewAt = MistakeSchedule.nextReviewAt(0, today, clock.zone),
                ) ?: MistakeEntity(
                    questionId = answer.questionId,
                    firstWrongAt = now,
                    lastWrongAt = now,
                    nextReviewAt = MistakeSchedule.nextReviewAt(0, today, clock.zone),
                ),
            )
            return
        }
        if (existing == null || existing.status == MistakeStatus.FIXED) return
        val lastCorrectDay = existing.lastCorrectAt?.let { today(it) }
        if (lastCorrectDay == today || now < existing.nextReviewAt) return // only due reviews count
        val streak = existing.correctStreak + 1
        mistakeDao.upsert(
            existing.copy(
                correctStreak = streak,
                lastCorrectAt = now,
                status = if (streak >= MistakeSchedule.FIXED_AFTER_STREAK) MistakeStatus.FIXED else MistakeStatus.OPEN,
                nextReviewAt = MistakeSchedule.nextReviewAt(streak, today, clock.zone),
            ),
        )
    }

    override suspend fun discard(attemptId: Long) = attemptDao.delete(attemptId)

    override suspend fun questionStatsCsv(): String = QuestionStatsCsv.build(attemptDao.questionStats())

    private fun today(millis: Long): LocalDate = Instant.ofEpochMilli(millis).atZone(clock.zone).toLocalDate()

    private companion object {
        const val XP_PER_CORRECT = 1
        const val XP_PER_SESSION = 5
    }
}

private fun AttemptEntity.toModel() = Attempt(
    id = id, testId = testId, kind = kind, mode = mode, partFilter = partFilter,
    questionIds = questionIds, startedAt = startedAt, finishedAt = finishedAt, status = status,
    elapsedMs = elapsedMs, currentIndex = currentIndex, interrupted = interrupted,
    listeningRaw = listeningRaw, listeningTotal = listeningTotal, readingRaw = readingRaw,
    readingTotal = readingTotal, listeningScaled = listeningScaled, readingScaled = readingScaled,
    estLow = estLow, estHigh = estHigh, timeLimitMs = timeLimitMs,
)

/**
 * Of several equivalent tests (placement forms, mini tests...), the one to offer next: one never
 * taken, otherwise the one taken longest ago, so repeats rotate instead of reusing the same test.
 * [finishedNewestFirst] is a list of finished attempts, newest first.
 */
fun leastRecentlyTaken(testIds: List<String>, finishedNewestFirst: List<Attempt>): String? =
    testIds.maxByOrNull { id ->
        finishedNewestFirst.indexOfFirst { it.testId == id }.let { if (it < 0) Int.MAX_VALUE else it }
    }

/** Builds the per-question statistics file read by tools/content-gen/recalibrate.py. */
object QuestionStatsCsv {
    const val HEADER = "question_id,group_id,part,difficulty,trap,answer,answered,correct,accuracy,first_correct,avg_time_s,pick_a,pick_b,pick_c,pick_d"

    fun build(rows: List<QuestionStatRow>): String = buildString {
        appendLine(HEADER)
        rows.forEach { r ->
            val accuracy = if (r.answered == 0) 0.0 else r.correct.toDouble() / r.answered
            appendLine(
                listOf(
                    r.questionId, r.groupId, r.part, r.difficulty, r.trapTag.orEmpty(), "ABCD"[r.answer.coerceIn(0, 3)],
                    r.answered, r.correct, "%.2f".format(java.util.Locale.ROOT, accuracy), if (r.firstCorrect) 1 else 0,
                    "%.1f".format(java.util.Locale.ROOT, r.avgTimeMs / 1000.0), r.pickA, r.pickB, r.pickC, r.pickD,
                ).joinToString(","),
            )
        }
    }
}
