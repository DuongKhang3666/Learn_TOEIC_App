package com.khang.toeic.feature.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.DayStat
import com.khang.toeic.core.data.LearningProgressRepository
import com.khang.toeic.core.data.PracticeLauncher
import com.khang.toeic.core.data.PracticeStatsRepository
import com.khang.toeic.core.data.ReadingPace
import com.khang.toeic.core.data.WeakSpot
import com.khang.toeic.core.data.WeakSpots
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.scoring.ScoreEstimate
import com.khang.toeic.feature.roadmap.domain.Forecast
import com.khang.toeic.feature.roadmap.domain.PartAccuracy
import com.khang.toeic.feature.roadmap.domain.ScoreTrend
import com.khang.toeic.feature.roadmap.domain.ScoredResult
import com.khang.toeic.feature.roadmap.domain.StreakInfo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

data class StatsUiState(
    val loading: Boolean = true,
    val today: LocalDate = LocalDate.MIN,
    val current: ScoreEstimate? = null,
    val target: Int? = null,
    val forecast: Forecast? = null,
    val scores: List<ScoredResult> = emptyList(),
    val partAccuracy: List<PartAccuracy> = emptyList(),
    val days: List<DayStat> = emptyList(),
    val streak: StreakInfo = StreakInfo(0, 0, false),
    val knownWords: Int = 0,
    val weakSpots: List<WeakSpot> = emptyList(),
    val pace: List<ReadingPace.PartPace> = emptyList(),
    val startingSpot: WeakSpot? = null,
    val startedAttemptId: Long? = null,
    val unitsDone: Int = 0,
    val setsPassed: Int = 0,
    /** Learnt-card reviews of the last 30 days: remembered, reviewed. */
    val retention: Pair<Int, Int> = 0 to 0,
    val retentionTarget: Float = 0.9f,
    /** Learnt cards due on each of the next 14 days (0 = today, overdue included). */
    val dueForecast: List<Int> = emptyList(),
) {
    val xpLevel: XpLevel get() = XpLevel.of(totalXp)
    val badges: List<Badge> get() = Achievements.badges(
        AchievementInput(
            knownWords = knownWords,
            longestStreak = streak.longest,
            fullTests = scores.count { it.kind == com.khang.toeic.core.model.AttemptKind.FULL },
            questions = totalQuestions,
            setsPassed = setsPassed,
            unitsDone = unitsDone,
            xp = totalXp,
            bestScore = scores.maxOfOrNull { it.total.score } ?: 0,
        ),
    )
    val retentionAdvice: RetentionAdvice get() = RetentionCheck.advice(retention.first, retention.second, retentionTarget)

    val totalQuestions: Int get() = days.sumOf { it.questions }
    val totalXp: Int get() = days.sumOf { it.xp }
    val totalMinutes: Long get() = days.sumOf { it.studyMs } / 60_000
}

@HiltViewModel
class StatsViewModel @Inject constructor(
    progress: LearningProgressRepository,
    preferences: UserPreferencesRepository,
    vocab: VocabStudyRepository,
    practiceStats: PracticeStatsRepository,
    private val launcher: PracticeLauncher,
    sets: com.khang.toeic.core.data.PracticeSets,
    clock: Clock,
) : ViewModel() {

    private val launch = MutableStateFlow<Pair<WeakSpot?, Long?>>(null to null)

    private val analysis = combine(
        practiceStats.observeAccuracyBySkill(),
        practiceStats.observeAccuracyByTrap(),
        practiceStats.observePace(clock.millis() - ReadingPace.WEEKS * 7L * 86_400_000L),
        launch,
    ) { skills, traps, pace, l -> Triple(WeakSpots.pick(skills.values, traps.values), ReadingPace.summarize(pace), l) }

    @OptIn(ExperimentalCoroutinesApi::class)
    private val knownWords = preferences.userPreferences.map { it.newCardsPerDay }.distinctUntilChanged()
        .flatMapLatest { vocab.observeSummary(it) }
        .map { it.knownCount }

    private val scores = combine(
        progress.observeScoredResults(),
        progress.observeCurrentScore(),
        preferences.userPreferences.map { it.targetScore },
    ) { results, current, target -> Triple(results, current, target) }

    private val memory = combine(
        vocab.observeRetention(30),
        vocab.observeForecast(14),
        preferences.userPreferences.map { it.desiredRetention }.distinctUntilChanged(),
        sets.observeScores().map { m -> m.values.count { it.passed } },
        progress.observeUnitStates().map { l -> l.count { it.status == com.khang.toeic.core.model.UnitStatus.DONE } },
    ) { r, f, target, passed, units -> Extra(r, f, target, passed, units) }

    private data class Extra(val retention: Pair<Int, Int>, val forecast: List<Int>, val target: Float, val passed: Int, val units: Int)

    private val base: kotlinx.coroutines.flow.Flow<StatsUiState> = combine(
        scores,
        progress.observePartAccuracy(),
        progress.observeDayStats(),
        progress.observeStreak(),
        combine(knownWords, analysis) { k, a -> k to a },
    ) { (results, current, target), accuracy, days, streak, (known, extra) ->
        val today = LocalDate.now(clock)
        StatsUiState(
            loading = false,
            today = today,
            current = current,
            target = target,
            forecast = target?.let { ScoreTrend.forecast(results, current?.score, it, today) },
            scores = results,
            partAccuracy = accuracy,
            days = days,
            streak = streak,
            knownWords = known,
            weakSpots = extra.first,
            pace = extra.second,
            startingSpot = extra.third.first,
            startedAttemptId = extra.third.second,
        )
    }

    val state: StateFlow<StatsUiState> = combine(base, memory) { s, m ->
        s.copy(
            retention = m.retention,
            dueForecast = m.forecast,
            retentionTarget = m.target,
            setsPassed = m.passed,
            unitsDone = m.units,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatsUiState())

    fun practice(spot: WeakSpot) {
        if (launch.value.first != null) return
        launch.value = spot to null
        viewModelScope.launch {
            val id = launcher.startWeakSpot(spot)
            launch.value = null to id
        }
    }

    fun onNavigated() = launch.update { null to null }
}
