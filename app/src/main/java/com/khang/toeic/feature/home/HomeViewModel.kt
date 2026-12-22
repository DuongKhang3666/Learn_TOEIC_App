package com.khang.toeic.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.Attempt
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.data.DefaultLearningProgressRepository
import com.khang.toeic.core.data.LearningProgressRepository
import com.khang.toeic.core.data.MistakeRepository
import com.khang.toeic.core.data.PracticeLauncher
import com.khang.toeic.core.data.StudyPlanRepository
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.data.TodayPlan
import com.khang.toeic.core.data.TodayTask
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.data.leastRecentlyTaken
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.PlanTaskType
import com.khang.toeic.core.model.TestType
import com.khang.toeic.core.scoring.ScoreEstimate
import com.khang.toeic.feature.roadmap.domain.Streak
import com.khang.toeic.feature.roadmap.domain.StreakInfo
import com.khang.toeic.feature.vocab.study.StudyKind
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class HomeUiState(
    val loading: Boolean = true,
    val displayName: String = "",
    val targetScore: Int? = null,
    val examDate: LocalDate? = null,
    val inProgress: Attempt? = null,
    val inProgressTitle: String? = null,
    /** Latest attempt that produced an L&R estimate (placement, full, mini…). */
    val latestScored: Attempt? = null,
    /** Spec 6.3 weighted estimate. */
    val currentScore: ScoreEstimate? = null,
    val placementTestId: String? = null,
    val openMistakes: Int = 0,
    val dueCards: Int = 0,
    val today: TodayPlan? = null,
    val streak: StreakInfo = StreakInfo(0, 0, false),
    /** Minutes studied today and the daily goal (onboarding). */
    val todayMinutes: Int = 0,
    val dailyMinutes: Int = 0,
    /** Last 7 days, oldest first: did the learner study that day? */
    val week: List<DayActivity> = emptyList(),
)

data class DayActivity(val date: LocalDate, val minutes: Int, val active: Boolean)

/** Where a plan task leads. */
sealed interface HomeEvent {
    data class OpenAttempt(val attemptId: Long) : HomeEvent
    data class OpenTest(val testId: String) : HomeEvent
    data class OpenVocab(val kind: StudyKind) : HomeEvent
    data object OpenMistakes : HomeEvent
    data class OpenDrills(val mode: DrillMode) : HomeEvent
    data class OpenSw(val skill: SwSkill) : HomeEvent
    data object NothingToDo : HomeEvent
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    preferences: UserPreferencesRepository,
    attempts: AttemptRepository,
    tests: TestRepository,
    mistakes: MistakeRepository,
    private val vocab: VocabStudyRepository,
    progress: LearningProgressRepository,
    private val plan: StudyPlanRepository,
    private val launcher: PracticeLauncher,
) : ViewModel() {

    private val base = combine(
        preferences.userPreferences,
        attempts.observeInProgress(),
        attempts.observeFinishedByKinds(DefaultLearningProgressRepository.SCORED_KINDS),
        tests.observeAllTests(),
        mistakes.observeDueCount(),
    ) { prefs, inProgress, scored, allTests, openMistakes ->
        HomeUiState(
            loading = false,
            displayName = prefs.displayName,
            targetScore = prefs.targetScore,
            examDate = prefs.examDate,
            inProgress = inProgress,
            inProgressTitle = inProgress?.testId?.let { id -> allTests.firstOrNull { it.id == id }?.title },
            latestScored = scored.firstOrNull { it.total != null },
            placementTestId = leastRecentlyTaken(allTests.filter { it.type == TestType.PLACEMENT }.map { it.id }, scored),
            openMistakes = openMistakes,
            dailyMinutes = prefs.dailyMinutes,
        )
    }

    private val week = progress.observeDayStats().map { stats ->
        val byDate = stats.associateBy { it.date }
        val today = LocalDate.now()
        (6 downTo 0).map { back ->
            val d = today.minusDays(back.toLong())
            val ms = byDate[d]?.studyMs ?: 0L
            DayActivity(d, (ms / 60_000L).toInt(), ms >= Streak.MIN_STUDY_MS)
        }
    }

    val state: StateFlow<HomeUiState> = combine(
        base,
        vocab.observeDueCount(),
        progress.observeCurrentScore(),
        plan.observeToday(),
        combine(progress.observeStreak(), week) { streak, days -> streak to days },
    ) { s, due, current, today, (streak, days) ->
        // Today also counts once a plan task is done (spec 5.11), as for the streak.
        val week = if (streak.activeToday && days.isNotEmpty()) days.dropLast(1) + days.last().copy(active = true) else days
        s.copy(
            dueCards = due,
            currentScore = current,
            today = today,
            streak = streak,
            week = week,
            todayMinutes = days.lastOrNull()?.minutes ?: 0,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    private val _event = MutableStateFlow<HomeEvent?>(null)
    val event: StateFlow<HomeEvent?> = _event.asStateFlow()

    init {
        // (Re)build the plan whenever the goal changes or a new test is finished.
        viewModelScope.launch {
            combine(
                preferences.userPreferences.map { Triple(it.targetScore, it.examDate, it.dailyMinutes) }.distinctUntilChanged(),
                attempts.observeFinishedByKinds(DefaultLearningProgressRepository.SCORED_KINDS).map { it.size }.distinctUntilChanged(),
            ) { _, _ -> }.collect { plan.ensurePlan() }
        }
    }

    /** Called when Home comes back on screen (a new day, a missed day…). */
    fun refresh() {
        viewModelScope.launch { plan.ensurePlan() }
    }

    fun eventHandled() = _event.update { null }

    /**
     * The one big "Học tiếp" button: the most useful next step, in this order — finish the open
     * test, the next task of today's plan, due flashcards, due mistakes, then the placement test.
     */
    fun continueStudy() {
        val s = state.value
        s.inProgress?.let { _event.value = HomeEvent.OpenAttempt(it.id); return }
        s.today?.tasks?.firstOrNull { !it.done }?.let { open(it); return }
        _event.value = when {
            s.dueCards > 0 -> HomeEvent.OpenVocab(StudyKind.REVIEW)
            s.openMistakes > 0 -> HomeEvent.OpenMistakes
            s.latestScored == null && s.placementTestId != null -> HomeEvent.OpenTest(s.placementTestId)
            else -> HomeEvent.OpenVocab(StudyKind.NEW)
        }
    }

    fun setDone(task: TodayTask, done: Boolean) {
        viewModelScope.launch { plan.setDone(task.id, done) }
    }

    fun open(task: TodayTask) {
        viewModelScope.launch {
            val remaining = (task.progress.target - task.progress.done).coerceAtLeast(1)
            _event.value = when (task.type) {
                PlanTaskType.VOCAB -> HomeEvent.OpenVocab(if (vocab.getDue(1).isNotEmpty()) StudyKind.REVIEW else StudyKind.NEW)
                PlanTaskType.GRAMMAR, PlanTaskType.PRACTICE -> task.spec.part
                    ?.let { launcher.startPlanPractice(it, remaining) }
                    ?.let { HomeEvent.OpenAttempt(it) }
                    ?: HomeEvent.NothingToDo
                PlanTaskType.MISTAKES -> launcher.startMistakes()?.let { HomeEvent.OpenAttempt(it) } ?: HomeEvent.OpenMistakes
                PlanTaskType.MINI_TEST, PlanTaskType.FULL_TEST -> task.spec.testId?.let { HomeEvent.OpenTest(it) } ?: HomeEvent.NothingToDo
                PlanTaskType.DICTATION -> HomeEvent.OpenDrills(DrillMode.DICTATION)
                PlanTaskType.SHADOWING -> HomeEvent.OpenDrills(DrillMode.SHADOWING)
                PlanTaskType.SPEAKING -> HomeEvent.OpenSw(SwSkill.SPEAKING)
                PlanTaskType.WRITING -> HomeEvent.OpenSw(SwSkill.WRITING)
                else -> HomeEvent.NothingToDo
            }
        }
    }
}
