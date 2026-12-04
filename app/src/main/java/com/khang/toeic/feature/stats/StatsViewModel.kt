package com.khang.toeic.feature.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.DayStat
import com.khang.toeic.core.data.LearningProgressRepository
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
) {
    val totalQuestions: Int get() = days.sumOf { it.questions }
    val totalXp: Int get() = days.sumOf { it.xp }
    val totalMinutes: Long get() = days.sumOf { it.studyMs } / 60_000
}

@HiltViewModel
class StatsViewModel @Inject constructor(
    progress: LearningProgressRepository,
    preferences: UserPreferencesRepository,
    vocab: VocabStudyRepository,
    clock: Clock,
) : ViewModel() {

    @OptIn(ExperimentalCoroutinesApi::class)
    private val knownWords = preferences.userPreferences.map { it.newCardsPerDay }.distinctUntilChanged()
        .flatMapLatest { vocab.observeSummary(it) }
        .map { it.knownCount }

    private val scores = combine(
        progress.observeScoredResults(),
        progress.observeCurrentScore(),
        preferences.userPreferences.map { it.targetScore },
    ) { results, current, target -> Triple(results, current, target) }

    val state: StateFlow<StatsUiState> = combine(
        scores,
        progress.observePartAccuracy(),
        progress.observeDayStats(),
        progress.observeStreak(),
        knownWords,
    ) { (results, current, target), accuracy, days, streak, known ->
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
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), StatsUiState())
}
