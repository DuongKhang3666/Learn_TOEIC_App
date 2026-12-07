package com.khang.toeic.core.data

import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.dao.PartKindCount
import com.khang.toeic.core.database.entity.UnitProgressEntity
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.UnitStatus
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.scoring.AppSectionScores
import com.khang.toeic.core.scoring.Calibration
import com.khang.toeic.core.scoring.ScoreCalibrator
import com.khang.toeic.core.scoring.ScoreEstimate
import com.khang.toeic.core.scoring.ScoreLevel
import com.khang.toeic.feature.roadmap.domain.CurrentScore
import com.khang.toeic.feature.roadmap.domain.PartAccuracy
import com.khang.toeic.feature.roadmap.domain.RoadmapLogic
import com.khang.toeic.feature.roadmap.domain.ScoredResult
import com.khang.toeic.feature.roadmap.domain.Streak
import com.khang.toeic.feature.roadmap.domain.StreakInfo
import com.khang.toeic.feature.roadmap.domain.UnitResult
import com.khang.toeic.feature.roadmap.domain.UnitState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import javax.inject.Inject

/** One day of study (domain view of `daily_stat`). */
data class DayStat(
    val date: LocalDate,
    val studyMs: Long,
    val questions: Int,
    val correct: Int,
    val cardsReviewed: Int,
    val xp: Int,
)

/** Scores, accuracy, streak and roadmap progress derived from what the learner did. */
interface LearningProgressRepository {
    /** Correction fitted from the real scores the learner entered (weakness #4). */
    fun observeCalibration(): Flow<Calibration>

    /** Finished placement / full / mini tests with a total (calibrated), oldest first; retakes excluded. */
    fun observeScoredResults(): Flow<List<ScoredResult>>

    /** Accuracy per Part over the last [days] days (null = all time). */
    fun observePartAccuracy(days: Long? = null): Flow<List<PartAccuracy>>

    /** Spec 6.3; null until there is a placement or a test. */
    fun observeCurrentScore(): Flow<ScoreEstimate?>

    fun observeDayStats(): Flow<List<DayStat>>
    fun observeStreak(): Flow<StreakInfo>
    fun observeUnitStates(): Flow<List<UnitState>>
    suspend fun unlockUnit(unitId: String)
}

class DefaultLearningProgressRepository @Inject constructor(
    db: AppDatabase,
    private val attempts: AttemptRepository,
    private val roadmap: RoadmapRepository,
    private val prefs: UserPreferencesRepository,
    private val clock: Clock,
) : LearningProgressRepository {

    private val attemptDao = db.attemptDao()
    private val dailyStatDao = db.dailyStatDao()
    private val planDao = db.planDao()
    private val unitDao = db.unitProgressDao()

    private fun today() = LocalDate.now(clock)
    private fun startOf(date: LocalDate) = date.atStartOfDay(clock.zone).toInstant().toEpochMilli()

    private fun dateOf(a: Attempt) = Instant.ofEpochMilli(a.finishedAt ?: a.startedAt).atZone(clock.zone).toLocalDate()

    override fun observeCalibration(): Flow<Calibration> =
        combine(attempts.observeFinishedByKinds(SCORED_KINDS), prefs.userPreferences) { list, p ->
            if (p.realScores.isEmpty()) return@combine Calibration.NONE
            val app = Retakes.firstAttempts(list).filter { it.total != null }.map { AppSectionScores(dateOf(it), it.listeningScaled, it.readingScaled) }
            ScoreCalibrator.calibrate(p.realScores, app)
        }

    override fun observeScoredResults(): Flow<List<ScoredResult>> =
        combine(attempts.observeFinishedByKinds(SCORED_KINDS), observeCalibration()) { list, cal ->
            Retakes.firstAttempts(list).mapNotNull { a ->
                val total = a.total ?: return@mapNotNull null
                ScoredResult(a.kind, dateOf(a), cal.total(a.listeningScaled, a.readingScaled, total))
            }.sortedBy { it.date }
        }

    override fun observePartAccuracy(days: Long?): Flow<List<PartAccuracy>> {
        val since = days?.let { startOf(today().minusDays(it - 1)) } ?: 0L
        return attemptDao.observeAnswersSince(since).map { it.byPart() }
    }

    override fun observeCurrentScore(): Flow<ScoreEstimate?> =
        combine(observeScoredResults(), observePartAccuracy(PRACTICE_DAYS)) { results, practice ->
            CurrentScore.estimate(results, practice, today())
        }

    override fun observeDayStats(): Flow<List<DayStat>> = dailyStatDao.observeAll().map { list ->
        list.map { DayStat(it.date, it.studyMs, it.questions, it.correct, it.cardsReviewed, it.xp) }
    }

    override fun observeStreak(): Flow<StreakInfo> =
        combine(dailyStatDao.observeAll(), planDao.observeDoneDates()) { stats, doneDates ->
            val active = stats.filter { it.studyMs >= Streak.MIN_STUDY_MS }.map { it.date }.toSet() + doneDates
            Streak.compute(active, today())
        }

    override fun observeUnitStates(): Flow<List<UnitState>> = combine(
        roadmap.observeUnits(),
        unitDao.observeAll(),
        attemptDao.observeUnitAttempts(),
        observeCurrentScore(),
    ) { units, progress, unitAttempts, current ->
        val opened = progress.filter { it.status != UnitStatus.LOCKED }.map { it.unitId }.toSet()
        val results = unitAttempts.map { UnitResult(it.testId, it.correct, it.questionIds.size) }
        val level = current?.let { ScoreLevel.forTotal(it.score).index } ?: 0
        RoadmapLogic.states(units, opened, results, level)
    }

    override suspend fun unlockUnit(unitId: String) {
        val existing = unitDao.get(unitId)
        if (existing == null || existing.status == UnitStatus.LOCKED) {
            unitDao.upsert(UnitProgressEntity(unitId = unitId, status = UnitStatus.OPEN))
        }
    }

    companion object {
        val SCORED_KINDS = listOf(AttemptKind.PLACEMENT, AttemptKind.FULL, AttemptKind.MINI)

        /** Spec 6.3: practice accuracy of the last 14 days. */
        const val PRACTICE_DAYS = 14L
    }
}

internal fun List<PartKindCount>.byPart(): List<PartAccuracy> =
    groupBy { it.part }.map { (part, rows) -> PartAccuracy(part, rows.sumOf { it.answered }, rows.sumOf { it.correct }) }
        .sortedBy { it.part }
