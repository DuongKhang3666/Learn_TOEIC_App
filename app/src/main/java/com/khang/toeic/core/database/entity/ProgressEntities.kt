package com.khang.toeic.core.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.AttemptStatus
import com.khang.toeic.core.model.BookmarkType
import com.khang.toeic.core.model.CardOrigin
import com.khang.toeic.core.model.CardState
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.MistakeStatus
import com.khang.toeic.core.model.PlanTaskType
import com.khang.toeic.core.model.SessionMode
import com.khang.toeic.core.model.UnitStatus
import java.time.LocalDate

/* User progress (spec 7.3). Timestamps are epoch milliseconds. */

@Entity(tableName = "attempt", indices = [Index("kind"), Index("status"), Index("startedAt")])
data class AttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val testId: String?,
    val kind: AttemptKind,
    val partFilter: Int?,
    /** Question ids in the order shown, so an unfinished attempt resumes identically. */
    val questionIds: List<String>,
    val startedAt: Long,
    val finishedAt: Long? = null,
    val status: AttemptStatus = AttemptStatus.IN_PROGRESS,
    val elapsedMs: Long = 0,
    /** Index of the current page (question group) in the session. */
    val currentIndex: Int = 0,
    val listeningRaw: Int? = null,
    val listeningTotal: Int? = null,
    val readingRaw: Int? = null,
    val readingTotal: Int? = null,
    val listeningScaled: Int? = null,
    val readingScaled: Int? = null,
    val estLow: Int? = null,
    val estHigh: Int? = null,
    /** Added in DB v2. */
    @ColumnInfo(defaultValue = "EXAM") val mode: SessionMode = SessionMode.EXAM,
    /** True when the app was left mid-exam (audio stopped); shown on resume. Added in DB v2. */
    @ColumnInfo(defaultValue = "0") val interrupted: Boolean = false,
    /** Countdown for timed practice (exam pace); null = no limit. Added in DB v6. */
    val timeLimitMs: Long? = null,
)

@Entity(
    tableName = "attempt_answer",
    foreignKeys = [
        ForeignKey(
            entity = AttemptEntity::class,
            parentColumns = ["id"],
            childColumns = ["attemptId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index(value = ["attemptId", "questionId"], unique = true), Index("questionId")],
)
data class AttemptAnswerEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val attemptId: Long,
    val questionId: String,
    val selectedIndex: Int?,
    val isCorrect: Boolean,
    val timeMs: Long,
    val flagged: Boolean = false,
    val answeredAt: Long,
)

@Entity(tableName = "mistake", indices = [Index("status")])
data class MistakeEntity(
    @PrimaryKey val questionId: String,
    val firstWrongAt: Long,
    val lastWrongAt: Long,
    val wrongCount: Int = 1,
    val correctStreak: Int = 0,
    val lastCorrectAt: Long? = null,
    val status: MistakeStatus = MistakeStatus.OPEN,
    /** When the question is due for its next review (spaced re-test); 0 = due now. */
    @ColumnInfo(defaultValue = "0") val nextReviewAt: Long = 0,
)

@Entity(
    tableName = "bookmark",
    indices = [Index(value = ["itemType", "itemId"], unique = true)],
)
data class BookmarkEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val itemType: BookmarkType,
    val itemId: String,
    val note: String? = null,
    val createdAt: Long,
)

@Entity(tableName = "vocab_card", indices = [Index("state"), Index("dueAt")])
data class VocabCardEntity(
    @PrimaryKey val vocabId: String,
    val state: CardState = CardState.NEW,
    val ease: Double = 2.5,
    val intervalDays: Double = 0.0,
    /** Index into the learning steps while LEARNING/RELEARNING. */
    val step: Int = 0,
    val reps: Int = 0,
    val lapses: Int = 0,
    val dueAt: Long,
    val lastReviewAt: Long? = null,
    val origin: CardOrigin = CardOrigin.SYSTEM,
    val addedAt: Long,
    /** FSRS memory state (v7); 0 on cards last scheduled by SM-2. */
    @ColumnInfo(defaultValue = "0") val stability: Double = 0.0,
    @ColumnInfo(defaultValue = "0") val difficulty: Double = 0.0,
)

@Entity(tableName = "vocab_review_log", indices = [Index("vocabId"), Index("reviewedAt")])
data class VocabReviewLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val vocabId: String,
    /** 1 = Again, 2 = Hard, 3 = Good, 4 = Easy */
    val rating: Int,
    val reviewedAt: Long,
    val prevIntervalDays: Double,
    val newIntervalDays: Double,
)

@Entity(tableName = "sw_response", indices = [Index("taskId"), Index("createdAt")])
data class SwResponseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val taskId: String,
    val attemptId: Long? = null,
    val audioPath: String? = null,
    val transcript: String? = null,
    val text: String? = null,
    val durationMs: Long = 0,
    /** JSON: words per minute, match %, word count… */
    val localMetrics: String? = null,
    val aiScore: Int? = null,
    val aiMax: Int? = null,
    /** JSON feedback returned by the AI grader. */
    val aiFeedback: String? = null,
    val selfScore: Int? = null,
    val createdAt: Long,
)

/**
 * One sitting of a full Speaking or Writing test (added in DB v4). Its answers are sw_response
 * rows with attemptId = id; the score is filled in once every answer is self-scored.
 */
@Entity(tableName = "sw_test_result", indices = [Index("startedAt")])
data class SwTestResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val testId: String,
    val skill: SwSkill,
    val startedAt: Long,
    val finishedAt: Long? = null,
    val rawScore: Int? = null,
    val rawMax: Int,
    val scaledScore: Int? = null,
)

@Entity(tableName = "dictation_log", indices = [Index("groupId")])
data class DictationLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val groupId: String,
    val sentenceIndex: Int,
    /** Typed text (dictation) or recognised speech (shadowing). */
    val userText: String,
    val accuracy: Float,
    val createdAt: Long,
    @ColumnInfo(defaultValue = "DICTATION") val mode: DrillMode = DrillMode.DICTATION,
)

@Entity(tableName = "unit_progress")
data class UnitProgressEntity(
    @PrimaryKey val unitId: String,
    val status: UnitStatus,
    val bestScore: Int? = null,
    val completedAt: Long? = null,
)

@Entity(tableName = "study_plan")
data class StudyPlanEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val createdAt: Long,
    val startScore: Int,
    val targetScore: Int,
    val examDate: LocalDate,
    val dailyMinutes: Int,
    val active: Boolean = true,
)

@Entity(
    tableName = "plan_task",
    foreignKeys = [
        ForeignKey(
            entity = StudyPlanEntity::class,
            parentColumns = ["id"],
            childColumns = ["planId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("planId"), Index("date")],
)
data class PlanTaskEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val planId: Long,
    val date: LocalDate,
    val type: PlanTaskType,
    /** JSON describing what to open (part, counts, ids…). */
    val spec: String,
    val minutes: Int,
    val done: Boolean = false,
    val doneAt: Long? = null,
)

@Entity(tableName = "daily_stat")
data class DailyStatEntity(
    @PrimaryKey val date: LocalDate,
    val studyMs: Long = 0,
    val questions: Int = 0,
    val correct: Int = 0,
    val cardsReviewed: Int = 0,
    val xp: Int = 0,
)

/**
 * Best result of one fixed practice set (vocab quiz lesson, sentence builder set, confusable
 * group, find-the-error topic). [setId] is "<kind>:<id>", e.g. "vq:office:3".
 */
@Entity(tableName = "practice_score")
data class PracticeScoreEntity(
    @PrimaryKey val setId: String,
    val best: Int,
    val total: Int,
    val attempts: Int,
    val lastAt: Long,
)
