package com.khang.toeic.core.data

import androidx.room.withTransaction
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.entity.PlanTaskEntity
import com.khang.toeic.core.database.entity.StudyPlanEntity
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.PlanTaskType
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.TestType
import com.khang.toeic.feature.roadmap.domain.PlanGenerator
import com.khang.toeic.feature.roadmap.domain.PlanInput
import com.khang.toeic.feature.roadmap.domain.PlanProgress
import com.khang.toeic.feature.roadmap.domain.Streak
import com.khang.toeic.feature.roadmap.domain.TaskProgress
import com.khang.toeic.feature.roadmap.domain.TaskSpec
import com.khang.toeic.feature.roadmap.domain.TodayActivity
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.serialization.json.Json
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import javax.inject.Inject
import javax.inject.Singleton

data class TodayTask(
    val id: Long,
    val type: PlanTaskType,
    val spec: TaskSpec,
    val minutes: Int,
    val progress: TaskProgress,
    val done: Boolean,
)

data class TodayPlan(
    val date: LocalDate,
    val examDate: LocalDate,
    val targetScore: Int,
    val dailyMinutes: Int,
    val tasks: List<TodayTask>,
    /** Minutes per day the target really needs; null when the plan is realistic. */
    val suggestedMinutes: Int?,
) {
    val doneCount: Int get() = tasks.count { it.done }
}

interface StudyPlanRepository {
    fun observeToday(): Flow<TodayPlan?>

    /**
     * Creates the plan, or re-creates it when it is stale (spec 6.5 step 5): goal changed, a new
     * test finished, ≥ 3 days missed, or the plan has no tasks for today. No-op without a goal.
     */
    suspend fun ensurePlan(force: Boolean = false)

    suspend fun setDone(taskId: Long, done: Boolean)
}

@Singleton
class DefaultStudyPlanRepository @Inject constructor(
    private val db: AppDatabase,
    private val preferences: UserPreferencesRepository,
    private val progress: LearningProgressRepository,
    private val roadmap: RoadmapRepository,
    private val tests: TestRepository,
    private val attempts: AttemptRepository,
    private val mistakes: MistakeRepository,
    private val vocab: VocabStudyRepository,
    private val clock: Clock,
) : StudyPlanRepository {

    private val planDao = db.planDao()
    private val attemptDao = db.attemptDao()
    private val dailyStatDao = db.dailyStatDao()
    private val mutex = Mutex()

    private fun today() = LocalDate.now(clock)
    private fun startOf(date: LocalDate) = date.atStartOfDay(clock.zone).toInstant().toEpochMilli()

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun observeToday(): Flow<TodayPlan?> = combine(planDao.observeActivePlan(), dayTicks()) { plan, day ->
        plan to day
    }.flatMapLatest { (plan, date) ->
        if (plan == null) return@flatMapLatest flowOf(null)
        val since = startOf(date)
        val drills = db.dictationDao().observeCountSince(since).map { rows -> rows.associate { it.mode to it.count } }
        val swAnswers = db.swResponseDao().observeCountSince(since).map { rows -> rows.associate { it.skill to it.count } }
        combine(
            combine(planDao.observeTasksForDate(plan.id, date), drills, swAnswers) { a, b, c -> Triple(a, b, c) },
            dailyStatDao.observeRange(date, date),
            attemptDao.observeAnswersSince(since),
            attemptDao.observeFinishedSince(since),
            vocabSummary(),
        ) { (tasks, drillCounts, swCounts), stats, answers, finished, vocabSummary ->
            val activity = TodayActivity(
                cardsReviewed = stats.firstOrNull()?.cardsReviewed ?: 0,
                answeredByPart = answers.groupBy { it.part }.mapValues { (_, rows) -> rows.sumOf { it.answered } },
                mistakesRedone = answers.filter { it.kind == AttemptKind.REVIEW_MISTAKES }.sumOf { it.answered },
                finishedTests = finished.map { it.kind }.toSet(),
                cardsAvailable = vocabSummary.dueCount + vocabSummary.newAvailable,
                dictationSentences = drillCounts[DrillMode.DICTATION] ?: 0,
                shadowingSentences = drillCounts[DrillMode.SHADOWING] ?: 0,
                speakingAnswers = swCounts[SwSkill.SPEAKING] ?: 0,
                writingAnswers = swCounts[SwSkill.WRITING] ?: 0,
            )
            tasks to activity
        }.onEach { (tasks, activity) ->
            // Tick tasks the learner completed elsewhere, so the streak sees them too.
            tasks.filter { !it.done && PlanProgress.of(it.type, decode(it.spec), activity).complete }.forEach {
                planDao.updateTask(it.copy(done = true, doneAt = clock.millis()))
            }
        }.map { (tasks, activity) ->
            val days = ChronoUnit.DAYS.between(date, plan.examDate).toInt()
            TodayPlan(
                date = date,
                examDate = plan.examDate,
                targetScore = plan.targetScore,
                dailyMinutes = plan.dailyMinutes,
                tasks = tasks.map { t ->
                    val spec = decode(t.spec)
                    PlanProgress.of(t.type, spec, activity).let { p -> TodayTask(t.id, t.type, spec, t.minutes, p, t.done || p.complete) }
                },
                // Without a placement/test score the gap is unknown: no warning yet.
                suggestedMinutes = plan.startScore.takeIf { it > 0 }
                    ?.let { PlanGenerator.suggestedMinutes(it, plan.targetScore, days, plan.dailyMinutes) },
            )
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun vocabSummary(): Flow<VocabSummary> =
        preferences.userPreferences.map { it.newCardsPerDay }.distinctUntilChanged().flatMapLatest { vocab.observeSummary(it) }

    /** Today's date, re-checked every minute so the card rolls over at midnight. */
    private fun dayTicks(): Flow<LocalDate> = flow {
        while (true) {
            emit(today())
            delay(DAY_CHECK_MS)
        }
    }.distinctUntilChanged()

    override suspend fun ensurePlan(force: Boolean) = mutex.withLock {
        val prefs = preferences.userPreferences.first()
        val target = prefs.targetScore ?: return@withLock
        val date = today()
        val plan = planDao.getActivePlan()
        if (!force && plan != null && !isStale(plan, prefs.examDate, target, prefs.dailyMinutes, date)) return@withLock

        val current = progress.observeCurrentScore().first()?.score
        val units = roadmap.observeUnits().first()
        val finished = attempts.observeFinishedByKinds(listOf(AttemptKind.MINI, AttemptKind.FULL)).first()
        suspend fun nextTest(type: TestType) = leastRecentlyTaken(tests.observeTestsByType(type).first().map { it.id }, finished)
        val input = PlanInput(
            today = date,
            currentScore = current,
            targetScore = target,
            examDate = prefs.examDate,
            dailyMinutes = prefs.dailyMinutes,
            partAccuracy = progress.observePartAccuracy(DefaultLearningProgressRepository.PRACTICE_DAYS).first(),
            unitsPerLevel = units.groupingBy { it.level }.eachCount(),
            miniTestId = nextTest(TestType.MINI),
            fullTestId = nextTest(TestType.FULL),
            openMistakes = mistakes.getOpenIds().size,
            swAvailable = db.swTaskDao().observeCount(SwSkill.SPEAKING).first() + db.swTaskDao().observeCount(SwSkill.WRITING).first() > 0,
            backlogMinutes = plan?.let { backlog(it, date, prefs.dailyMinutes) } ?: 0,
        )
        val generated = PlanGenerator.generate(input)
        db.withTransaction {
            val doneToday = plan?.let { old ->
                planDao.getTasksBetween(old.id, date, date).filter { it.done }.map { it.type to decode(it.spec).part }.toSet()
            }.orEmpty()
            plan?.let { planDao.deletePendingTasksFrom(it.id, date) }
            planDao.deactivateAll()
            val id = planDao.insertPlan(
                StudyPlanEntity(
                    createdAt = clock.millis(),
                    startScore = current ?: 0,
                    targetScore = target,
                    examDate = generated.examDate,
                    dailyMinutes = prefs.dailyMinutes,
                ),
            )
            planDao.insertTasks(
                generated.tasks.map { t ->
                    val done = t.date == date && (t.type to t.spec.part) in doneToday
                    PlanTaskEntity(
                        planId = id,
                        date = t.date,
                        type = t.type,
                        spec = JSON.encodeToString(TaskSpec.serializer(), t.spec),
                        minutes = t.minutes,
                        done = done,
                        doneAt = if (done) clock.millis() else null,
                    )
                },
            )
        }
    }

    private suspend fun isStale(plan: StudyPlanEntity, examDate: LocalDate?, target: Int, minutes: Int, date: LocalDate): Boolean {
        if (plan.targetScore != target || plan.dailyMinutes != minutes) return true
        if (examDate != null && examDate != plan.examDate) return true
        if (planDao.getTasksBetween(plan.id, date, date).isEmpty()) return true
        val newTest = attempts.observeFinishedByKinds(DefaultLearningProgressRepository.SCORED_KINDS).first()
            .any { (it.finishedAt ?: 0) > plan.createdAt }
        if (newTest) return true
        return missedDays(plan, date).size >= MISSED_DAYS_TO_REPLAN
    }

    /** Days since the plan started (at most a week back) with tasks but no study at all. */
    private suspend fun missedDays(plan: StudyPlanEntity, date: LocalDate): List<LocalDate> {
        val created = Instant.ofEpochMilli(plan.createdAt).atZone(clock.zone).toLocalDate()
        val from = maxOf(created, date.minusDays(LOOK_BACK_DAYS))
        val to = date.minusDays(1)
        if (from.isAfter(to)) return emptyList()
        val studied = dailyStatDao.observeRange(from, to).first()
            .filter { it.studyMs >= Streak.MIN_STUDY_MS }.map { it.date }.toSet()
        return planDao.getTasksBetween(plan.id, from, to).groupBy { it.date }
            .filter { (day, tasks) -> tasks.none { it.done } && day !in studied }
            .keys.toList()
    }

    /** Minutes of unfinished tasks on missed days, to spread over the coming days. */
    private suspend fun backlog(plan: StudyPlanEntity, date: LocalDate, dailyMinutes: Int): Int {
        val missed = missedDays(plan, date).toSet()
        if (missed.isEmpty()) return 0
        val minutes = planDao.getTasksBetween(plan.id, missed.min(), missed.max())
            .filter { it.date in missed && !it.done }.sumOf { it.minutes }
        return minutes.coerceAtMost(dailyMinutes * MAX_BACKLOG_DAYS)
    }

    override suspend fun setDone(taskId: Long, done: Boolean) {
        val task = planDao.getTask(taskId) ?: return
        planDao.updateTask(task.copy(done = done, doneAt = if (done) clock.millis() else null))
    }

    private fun decode(spec: String): TaskSpec = runCatching { JSON.decodeFromString(TaskSpec.serializer(), spec) }
        .getOrDefault(TaskSpec())

    private companion object {
        val JSON = Json { ignoreUnknownKeys = true }
        const val MISSED_DAYS_TO_REPLAN = 3
        const val LOOK_BACK_DAYS = 7L
        const val MAX_BACKLOG_DAYS = 2
        const val DAY_CHECK_MS = 60_000L
    }
}
