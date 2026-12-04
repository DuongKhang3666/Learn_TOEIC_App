package com.khang.toeic.feature.roadmap

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.GrammarRepository
import com.khang.toeic.core.data.LearningProgressRepository
import com.khang.toeic.core.data.PracticeLauncher
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.GrammarTopic
import com.khang.toeic.core.scoring.ScoreLevel
import com.khang.toeic.feature.roadmap.domain.LevelState
import com.khang.toeic.feature.roadmap.domain.RoadmapLogic
import com.khang.toeic.feature.roadmap.domain.UnitState
import com.khang.toeic.navigation.UnitRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RoadmapUiState(
    val loading: Boolean = true,
    val levels: List<LevelState> = emptyList(),
    val currentLevel: Int = 0,
    val targetLevel: Int? = null,
    val next: UnitState? = null,
)

@HiltViewModel
class RoadmapViewModel @Inject constructor(
    progress: LearningProgressRepository,
    preferences: UserPreferencesRepository,
) : ViewModel() {

    val state: StateFlow<RoadmapUiState> = combine(
        progress.observeUnitStates(),
        progress.observeCurrentScore(),
        preferences.userPreferences,
    ) { units, current, prefs ->
        val level = current?.let { ScoreLevel.forTotal(it.score).index } ?: 0
        RoadmapUiState(
            loading = false,
            levels = RoadmapLogic.levels(units),
            currentLevel = level,
            targetLevel = prefs.targetScore?.let { ScoreLevel.forTotal(it).index },
            next = RoadmapLogic.nextUnit(units, level),
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RoadmapUiState())
}

data class UnitUiState(
    val loading: Boolean = true,
    val unit: UnitState? = null,
    val grammar: List<GrammarTopic> = emptyList(),
)

/** One-off navigation requests from the unit screen. */
sealed interface UnitEvent {
    data class OpenAttempt(val attemptId: Long) : UnitEvent
    data class OpenTest(val testId: String) : UnitEvent
    data object NothingToPractice : UnitEvent
}

@HiltViewModel
class UnitViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val progress: LearningProgressRepository,
    private val launcher: PracticeLauncher,
    grammar: GrammarRepository,
) : ViewModel() {

    private val unitId = savedStateHandle.toRoute<UnitRoute>().unitId

    val state: StateFlow<UnitUiState> = combine(progress.observeUnitStates(), grammar.observeTopics()) { units, topics ->
        val unit = units.firstOrNull { it.unit.id == unitId }
        UnitUiState(
            loading = false,
            unit = unit,
            grammar = unit?.unit?.grammarTopicIds.orEmpty().mapNotNull { id -> topics.firstOrNull { it.id == id } },
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), UnitUiState())

    private val _event = MutableStateFlow<UnitEvent?>(null)
    val event: StateFlow<UnitEvent?> = _event

    fun eventHandled() = _event.update { null }

    fun unlock() {
        viewModelScope.launch { progress.unlockUnit(unitId) }
    }

    fun startPractice(index: Int) {
        val spec = state.value.unit?.unit?.practice?.getOrNull(index) ?: return
        viewModelScope.launch {
            _event.value = launcher.startUnitPractice(spec)?.let { UnitEvent.OpenAttempt(it) } ?: UnitEvent.NothingToPractice
        }
    }

    fun startTest() {
        val unit = state.value.unit?.unit ?: return
        val testId = unit.unitTestId
        if (testId != null) {
            _event.value = UnitEvent.OpenTest(testId)
            return
        }
        viewModelScope.launch {
            _event.value = launcher.startUnitCheck(unit)?.let { UnitEvent.OpenAttempt(it) } ?: UnitEvent.NothingToPractice
        }
    }
}
