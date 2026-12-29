package com.khang.toeic.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import com.khang.toeic.core.database.entity.AttemptAnswerEntity
import com.khang.toeic.core.database.entity.AttemptEntity
import com.khang.toeic.core.database.entity.BookmarkEntity
import com.khang.toeic.core.database.entity.DailyStatEntity
import com.khang.toeic.core.database.entity.DictationLogEntity
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.database.entity.MistakeEntity
import com.khang.toeic.core.database.entity.PlanTaskEntity
import com.khang.toeic.core.database.entity.PracticeScoreEntity
import com.khang.toeic.core.database.entity.StudyPlanEntity
import com.khang.toeic.core.database.entity.SwResponseEntity
import com.khang.toeic.core.database.entity.SwTestResultEntity
import com.khang.toeic.core.database.entity.UnitProgressEntity
import com.khang.toeic.core.database.entity.VocabCardEntity
import com.khang.toeic.core.database.entity.VocabReviewLogEntity
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.BookmarkType
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

data class PaceRow(val part: Int, val week: Long, val avgMs: Double, val answered: Int)

data class SkillAccuracy(val skillTag: String, val answered: Int, val correct: Int) {
    val percent: Int get() = if (answered == 0) 0 else Math.round(correct * 100f / answered)
}

/** A finished unit check: its key (unit test id or unit id), size and correct answers. */
data class UnitAttemptRow(val testId: String, val questionIds: List<String>, val correct: Int)

/** Answers per Part (and the kind of attempt they were given in). */
/** Per-question answer statistics, for recalibrating difficulty (weakness #3). */
data class QuestionStatRow(
    val questionId: String,
    val groupId: String,
    val part: Int,
    val difficulty: Int,
    val trapTag: String?,
    val answer: Int,
    val answered: Int,
    val correct: Int,
    val firstCorrect: Boolean,
    val avgTimeMs: Long,
    val pickA: Int,
    val pickB: Int,
    val pickC: Int,
    val pickD: Int,
)

data class PartKindCount(val part: Int, val kind: AttemptKind, val answered: Int, val correct: Int)

@Dao
interface AttemptDao {

    @Insert suspend fun insert(attempt: AttemptEntity): Long
    @Update suspend fun update(attempt: AttemptEntity)

    @Query("SELECT * FROM attempt WHERE id = :id")
    suspend fun getById(id: Long): AttemptEntity?

    @Query("DELETE FROM attempt WHERE id = :id")
    suspend fun delete(id: Long)

    /** Only one attempt is resumable at a time; older unfinished ones are abandoned. */
    @Query("UPDATE attempt SET status = 'INTERRUPTED' WHERE status = 'IN_PROGRESS'")
    suspend fun abandonInProgress()

    @Query(
        "UPDATE attempt SET currentIndex = :currentIndex, elapsedMs = :elapsedMs, " +
            "interrupted = :interrupted WHERE id = :id AND status = 'IN_PROGRESS'",
    )
    suspend fun updateProgress(id: Long, currentIndex: Int, elapsedMs: Long, interrupted: Boolean)

    @Query("SELECT * FROM attempt WHERE status = 'IN_PROGRESS' ORDER BY startedAt DESC LIMIT 1")
    fun observeLatestInProgress(): Flow<AttemptEntity?>

    @Query("SELECT * FROM attempt WHERE status = 'DONE' ORDER BY finishedAt DESC LIMIT :limit")
    fun observeRecentFinished(limit: Int = 50): Flow<List<AttemptEntity>>

    @Query("SELECT * FROM attempt WHERE status = 'DONE' AND kind IN (:kinds) ORDER BY finishedAt DESC")
    fun observeFinishedByKinds(kinds: List<AttemptKind>): Flow<List<AttemptEntity>>

    @Upsert suspend fun upsertAnswer(answer: AttemptAnswerEntity)

    @Query("SELECT * FROM attempt_answer WHERE attemptId = :attemptId")
    suspend fun getAnswers(attemptId: Long): List<AttemptAnswerEntity>

    @Query("SELECT * FROM attempt_answer WHERE attemptId = :attemptId AND questionId = :questionId")
    suspend fun getAnswer(attemptId: Long, questionId: String): AttemptAnswerEntity?

    @Query("SELECT DISTINCT questionId FROM attempt_answer WHERE selectedIndex IS NOT NULL")
    suspend fun getAnsweredQuestionIds(): List<String>

    /** Distinct questions ever answered, per Part (practice hub progress). */
    @Query(
        "SELECT q.part AS part, COUNT(DISTINCT a.questionId) AS count FROM attempt_answer a " +
            "JOIN question q ON q.id = a.questionId WHERE a.selectedIndex IS NOT NULL GROUP BY q.part ORDER BY q.part",
    )
    fun observeAnsweredCountByPart(): Flow<List<PartCount>>

    /** Every answer ever given, per skill tag (spec 6.5 "thống kê theo skill_tag"). */
    @Query(
        "SELECT q.skillTag AS skillTag, COUNT(*) AS answered, SUM(CASE WHEN a.isCorrect THEN 1 ELSE 0 END) AS correct " +
            "FROM attempt_answer a JOIN question q ON q.id = a.questionId " +
            "WHERE a.selectedIndex IS NOT NULL AND q.skillTag IS NOT NULL GROUP BY q.skillTag",
    )
    fun observeAccuracyBySkill(): Flow<List<SkillAccuracy>>

    /** Average seconds per answered question for each Part and week (answers 1 s – 10 min only). */
    @Query(
        "SELECT q.part AS part, a.answeredAt / 604800000 AS week, AVG(a.timeMs) AS avgMs, COUNT(*) AS answered " +
            "FROM attempt_answer a JOIN question q ON q.id = a.questionId " +
            "WHERE a.selectedIndex IS NOT NULL AND a.timeMs BETWEEN 1000 AND 600000 AND a.answeredAt >= :since " +
            "GROUP BY q.part, week ORDER BY q.part, week",
    )
    fun observePaceByPartWeek(since: Long): Flow<List<PaceRow>>

    /** Every answer ever given, per trap tag (column named skillTag to reuse [SkillAccuracy]). */
    @Query(
        "SELECT q.trapTag AS skillTag, COUNT(*) AS answered, SUM(CASE WHEN a.isCorrect THEN 1 ELSE 0 END) AS correct " +
            "FROM attempt_answer a JOIN question q ON q.id = a.questionId " +
            "WHERE a.selectedIndex IS NOT NULL AND q.trapTag IS NOT NULL AND q.trapTag != '' GROUP BY q.trapTag",
    )
    fun observeAccuracyByTrap(): Flow<List<SkillAccuracy>>

    @Query(
        "SELECT a.testId AS testId, a.questionIds AS questionIds, " +
            "(SELECT COUNT(*) FROM attempt_answer x WHERE x.attemptId = a.id AND x.isCorrect = 1) AS correct " +
            "FROM attempt a WHERE a.status = 'DONE' AND a.kind = 'UNIT' AND a.testId IS NOT NULL",
    )
    fun observeUnitAttempts(): Flow<List<UnitAttemptRow>>

    /** Answers given since [since], per Part and attempt kind (plan progress, accuracy stats). */
    @Query(
        "SELECT q.part AS part, t.kind AS kind, COUNT(*) AS answered, " +
            "SUM(CASE WHEN a.isCorrect THEN 1 ELSE 0 END) AS correct " +
            "FROM attempt_answer a JOIN attempt t ON t.id = a.attemptId JOIN question q ON q.id = a.questionId " +
            "WHERE a.selectedIndex IS NOT NULL AND a.answeredAt >= :since GROUP BY q.part, t.kind",
    )
    fun observeAnswersSince(since: Long): Flow<List<PartKindCount>>

    @Query(
        "SELECT q.id AS questionId, q.groupId AS groupId, q.part AS part, q.difficulty AS difficulty, q.trapTag AS trapTag, " +
            "q.answer AS answer, COUNT(*) AS answered, SUM(a.isCorrect) AS correct, " +
            "(SELECT a2.isCorrect FROM attempt_answer a2 WHERE a2.questionId = q.id AND a2.selectedIndex IS NOT NULL " +
            "ORDER BY a2.answeredAt LIMIT 1) AS firstCorrect, " +
            "CAST(AVG(a.timeMs) AS INTEGER) AS avgTimeMs, " +
            "SUM(a.selectedIndex = 0) AS pickA, SUM(a.selectedIndex = 1) AS pickB, " +
            "SUM(a.selectedIndex = 2) AS pickC, SUM(a.selectedIndex = 3) AS pickD " +
            "FROM attempt_answer a JOIN question q ON q.id = a.questionId " +
            "WHERE a.selectedIndex IS NOT NULL GROUP BY q.id ORDER BY q.part, q.id",
    )
    suspend fun questionStats(): List<QuestionStatRow>

    @Query("SELECT * FROM attempt WHERE status = 'DONE' AND finishedAt >= :since")
    fun observeFinishedSince(since: Long): Flow<List<AttemptEntity>>
}

@Dao
interface MistakeDao {

    @Upsert suspend fun upsert(mistake: MistakeEntity)

    @Query("SELECT * FROM mistake WHERE questionId = :questionId")
    suspend fun get(questionId: String): MistakeEntity?

    @Query("SELECT * FROM mistake WHERE status = 'OPEN' ORDER BY lastWrongAt DESC")
    fun observeOpen(): Flow<List<MistakeEntity>>

    @Query("SELECT COUNT(*) FROM mistake WHERE status = 'OPEN'")
    fun observeOpenCount(): Flow<Int>

    @Query("SELECT * FROM mistake ORDER BY lastWrongAt DESC")
    fun observeAll(): Flow<List<MistakeEntity>>

    @Query("SELECT questionId FROM mistake WHERE status = 'OPEN' ORDER BY lastWrongAt DESC")
    suspend fun getOpenIds(): List<String>

    @Query("SELECT questionId FROM mistake WHERE status = 'OPEN' AND nextReviewAt <= :now ORDER BY nextReviewAt, lastWrongAt DESC")
    suspend fun getDueIds(now: Long): List<String>

    @Query("SELECT COUNT(*) FROM mistake WHERE status = 'OPEN' AND nextReviewAt <= :now")
    fun observeDueCount(now: Long): Flow<Int>
}

@Dao
interface BookmarkDao {

    @Upsert suspend fun upsert(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmark WHERE itemType = :type AND itemId = :itemId")
    suspend fun delete(type: BookmarkType, itemId: String)

    @Query("SELECT * FROM bookmark WHERE itemType = :type ORDER BY createdAt DESC")
    fun observeByType(type: BookmarkType): Flow<List<BookmarkEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM bookmark WHERE itemType = :type AND itemId = :itemId)")
    fun observeIsBookmarked(type: BookmarkType, itemId: String): Flow<Boolean>

    @Query("SELECT * FROM bookmark WHERE itemType = :type AND itemId = :itemId")
    suspend fun get(type: BookmarkType, itemId: String): BookmarkEntity?

    @Query("SELECT COUNT(*) FROM bookmark WHERE itemType = :type")
    fun observeCount(type: BookmarkType): Flow<Int>
}

@Dao
interface VocabCardDao {

    @Upsert suspend fun upsert(card: VocabCardEntity)
    @Upsert suspend fun upsertAll(cards: List<VocabCardEntity>)

    @Query("SELECT * FROM vocab_card WHERE vocabId = :vocabId")
    suspend fun get(vocabId: String): VocabCardEntity?

    @Query("SELECT EXISTS(SELECT 1 FROM vocab_card WHERE vocabId = :vocabId)")
    fun observeExists(vocabId: String): Flow<Boolean>

    @Query("SELECT * FROM vocab_card WHERE state != 'NEW' AND dueAt <= :now ORDER BY dueAt LIMIT :limit")
    suspend fun getDue(now: Long, limit: Int): List<VocabCardEntity>

    @Query("SELECT COUNT(*) FROM vocab_card WHERE state != 'NEW' AND dueAt <= :now")
    fun observeDueCount(now: Long): Flow<Int>

    @Query("SELECT * FROM vocab_card WHERE state = 'NEW' ORDER BY addedAt LIMIT :limit")
    suspend fun getNew(limit: Int): List<VocabCardEntity>

    /** Cards considered learned (interval >= 21 days, spec 6.4). */
    @Query("SELECT COUNT(*) FROM vocab_card WHERE intervalDays >= 21")
    fun observeMatureCount(): Flow<Int>

    @Insert suspend fun insertLog(log: VocabReviewLogEntity): Long

    @Query("DELETE FROM vocab_review_log WHERE id = :id")
    suspend fun deleteLog(id: Long)

    /** Leeches: words forgotten at least [minLapses] times, most-forgotten first. */
    @Query("SELECT * FROM vocab_card WHERE lapses >= :minLapses ORDER BY lapses DESC, dueAt")
    fun observeLeeches(minLapses: Int): Flow<List<VocabCardEntity>>

    @Query("SELECT COUNT(*) FROM vocab_review_log WHERE reviewedAt >= :since")
    suspend fun countReviewsSince(since: Long): Int

    @Query("SELECT COUNT(*) FROM vocab_review_log WHERE reviewedAt >= :since")
    fun observeReviewsSince(since: Long): Flow<Int>

    /** Cards whose very first review happened since [since] = new words started today. */
    @Query(
        "SELECT COUNT(*) FROM vocab_review_log l WHERE l.reviewedAt >= :since AND NOT EXISTS " +
            "(SELECT 1 FROM vocab_review_log p WHERE p.vocabId = l.vocabId AND p.id < l.id)",
    )
    fun observeIntroducedSince(since: Long): Flow<Int>

    @Query("SELECT * FROM vocab_card")
    fun observeAll(): Flow<List<VocabCardEntity>>

    @Query("SELECT COUNT(*) FROM vocab_card")
    fun observeCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM vocab_card WHERE state = 'NEW'")
    fun observeNewCount(): Flow<Int>

    @Query("DELETE FROM vocab_card WHERE vocabId = :vocabId")
    suspend fun delete(vocabId: String)

    @Query("SELECT * FROM vocab_review_log WHERE vocabId = :vocabId ORDER BY reviewedAt")
    suspend fun getLogs(vocabId: String): List<VocabReviewLogEntity>

    /** Reviews of cards that were already learnt (interval of a day or more) since [since]. */
    @Query("SELECT COUNT(*) FROM vocab_review_log WHERE reviewedAt >= :since AND prevIntervalDays >= 1")
    fun observeMatureReviewsSince(since: Long): Flow<Int>

    /** The same reviews answered Hard, Good or Easy. */
    @Query("SELECT COUNT(*) FROM vocab_review_log WHERE reviewedAt >= :since AND prevIntervalDays >= 1 AND rating > 1")
    fun observeMatureRecallsSince(since: Long): Flow<Int>

    /** Due times of every learnt card due before [until], for the review forecast. */
    @Query("SELECT dueAt FROM vocab_card WHERE state != 'NEW' AND dueAt < :until")
    fun observeDueTimesBefore(until: Long): Flow<List<Long>>
}

@Dao
interface SwResponseDao {

    @Insert suspend fun insert(response: SwResponseEntity): Long
    @Update suspend fun update(response: SwResponseEntity)

    @Query("SELECT * FROM sw_response WHERE id = :id")
    suspend fun getById(id: Long): SwResponseEntity?

    @Query("SELECT * FROM sw_response WHERE taskId = :taskId ORDER BY createdAt DESC")
    fun observeByTask(taskId: String): Flow<List<SwResponseEntity>>

    @Query("SELECT * FROM sw_response ORDER BY createdAt DESC LIMIT :limit")
    fun observeRecent(limit: Int = 50): Flow<List<SwResponseEntity>>

    @Query("SELECT * FROM sw_response ORDER BY createdAt DESC, id DESC")
    fun observeAll(): Flow<List<SwResponseEntity>>

    @Query(
        "SELECT t.skill AS skill, COUNT(*) AS count FROM sw_response r JOIN sw_task t ON t.id = r.taskId " +
            "WHERE r.createdAt >= :since AND (r.text IS NULL OR r.text != '') GROUP BY t.skill",
    )
    fun observeCountSince(since: Long): Flow<List<SwSkillCount>>

    @Query("SELECT * FROM sw_response WHERE attemptId = :resultId ORDER BY id")
    suspend fun getByTestResult(resultId: Long): List<SwResponseEntity>

    @Query("SELECT * FROM sw_response WHERE attemptId = :resultId ORDER BY id")
    fun observeByTestResult(resultId: Long): Flow<List<SwResponseEntity>>

    @Insert suspend fun insertResult(result: SwTestResultEntity): Long
    @Update suspend fun updateResult(result: SwTestResultEntity)

    @Query("SELECT * FROM sw_test_result WHERE id = :id")
    suspend fun getResult(id: Long): SwTestResultEntity?

    @Query("SELECT * FROM sw_test_result WHERE id = :id")
    fun observeResult(id: Long): Flow<SwTestResultEntity?>

    @Query("SELECT * FROM sw_test_result WHERE finishedAt IS NOT NULL ORDER BY startedAt DESC, id DESC")
    fun observeResults(): Flow<List<SwTestResultEntity>>

    @Query("SELECT id FROM sw_test_result WHERE finishedAt IS NULL")
    suspend fun getUnfinishedResultIds(): List<Long>

    @Query("DELETE FROM sw_test_result WHERE id = :id")
    suspend fun deleteResult(id: Long)

    @Query("DELETE FROM sw_response WHERE attemptId = :resultId")
    suspend fun deleteByTestResult(resultId: Long)
}

data class SwSkillCount(val skill: SwSkill, val count: Int)

data class DrillModeCount(val mode: DrillMode, val count: Int)

@Dao
interface DictationDao {

    @Insert suspend fun insert(log: DictationLogEntity): Long

    @Query("SELECT * FROM dictation_log WHERE groupId = :groupId ORDER BY createdAt DESC, id DESC")
    fun observeByGroup(groupId: String): Flow<List<DictationLogEntity>>

    @Query("SELECT * FROM dictation_log ORDER BY createdAt DESC, id DESC")
    fun observeAll(): Flow<List<DictationLogEntity>>

    /** Sentences done since [since], per mode (plan progress). */
    @Query("SELECT mode, COUNT(*) AS count FROM dictation_log WHERE createdAt >= :since GROUP BY mode")
    fun observeCountSince(since: Long): Flow<List<DrillModeCount>>
}

@Dao
interface UnitProgressDao {

    @Upsert suspend fun upsert(progress: UnitProgressEntity)

    @Query("SELECT * FROM unit_progress")
    fun observeAll(): Flow<List<UnitProgressEntity>>

    @Query("SELECT * FROM unit_progress WHERE unitId = :unitId")
    suspend fun get(unitId: String): UnitProgressEntity?
}

@Dao
interface PlanDao {

    @Insert suspend fun insertPlan(plan: StudyPlanEntity): Long
    @Insert suspend fun insertTasks(tasks: List<PlanTaskEntity>)
    @Update suspend fun updateTask(task: PlanTaskEntity)

    @Query("UPDATE study_plan SET active = 0 WHERE active = 1")
    suspend fun deactivateAll()

    @Query("SELECT * FROM study_plan WHERE active = 1 ORDER BY createdAt DESC LIMIT 1")
    fun observeActivePlan(): Flow<StudyPlanEntity?>

    @Query("SELECT * FROM plan_task WHERE planId = :planId AND date = :date ORDER BY id")
    fun observeTasksForDate(planId: Long, date: LocalDate): Flow<List<PlanTaskEntity>>

    @Query("DELETE FROM plan_task WHERE planId = :planId AND date >= :fromDate AND done = 0")
    suspend fun deletePendingTasksFrom(planId: Long, fromDate: LocalDate)

    @Query("SELECT * FROM study_plan WHERE active = 1 ORDER BY createdAt DESC LIMIT 1")
    suspend fun getActivePlan(): StudyPlanEntity?

    @Query("SELECT * FROM plan_task WHERE id = :id")
    suspend fun getTask(id: Long): PlanTaskEntity?

    @Query("SELECT * FROM plan_task WHERE planId = :planId AND date BETWEEN :from AND :to ORDER BY date, id")
    suspend fun getTasksBetween(planId: Long, from: LocalDate, to: LocalDate): List<PlanTaskEntity>

    /** Days with at least one finished plan task (streak). */
    @Query("SELECT DISTINCT date FROM plan_task WHERE done = 1")
    fun observeDoneDates(): Flow<List<LocalDate>>
}

@Dao
interface DailyStatDao {

    @Upsert suspend fun upsert(stat: DailyStatEntity)

    @Query("SELECT * FROM daily_stat WHERE date = :date")
    suspend fun get(date: LocalDate): DailyStatEntity?

    @Query("SELECT * FROM daily_stat WHERE date BETWEEN :from AND :to ORDER BY date")
    fun observeRange(from: LocalDate, to: LocalDate): Flow<List<DailyStatEntity>>

    @Query("SELECT * FROM daily_stat ORDER BY date DESC")
    suspend fun getAllDesc(): List<DailyStatEntity>

    @Query("SELECT * FROM daily_stat ORDER BY date")
    fun observeAll(): Flow<List<DailyStatEntity>>
}

@Dao
interface PracticeScoreDao {

    @Upsert suspend fun upsert(score: PracticeScoreEntity)

    @Query("SELECT * FROM practice_score WHERE setId = :setId")
    suspend fun get(setId: String): PracticeScoreEntity?

    @Query("SELECT * FROM practice_score")
    fun observeAll(): Flow<List<PracticeScoreEntity>>
}
