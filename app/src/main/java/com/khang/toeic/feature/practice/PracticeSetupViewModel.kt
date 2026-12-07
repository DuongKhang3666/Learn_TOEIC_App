package com.khang.toeic.feature.practice

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.DifficultyFilter
import com.khang.toeic.core.data.PracticeFilter
import com.khang.toeic.core.data.PracticeLauncher
import com.khang.toeic.core.data.PracticePool
import com.khang.toeic.core.data.PracticeSource
import com.khang.toeic.navigation.PracticeSetupRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PracticeSetupUiState(
    val part: Int,
    val loading: Boolean = true,
    val filter: PracticeFilter = PracticeFilter(),
    val topics: List<String> = emptyList(),
    /** Questions matching the filter (before the count limit). */
    val matchingQuestions: Int = 0,
    val openMistakesInPart: Int = 0,
    val starting: Boolean = false,
    /** Countdown at exam pace (Reading Parts only). */
    val timed: Boolean = false,
    val startedAttemptId: Long? = null,
)

@HiltViewModel
class PracticeSetupViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val launcher: PracticeLauncher,
) : ViewModel() {

    private val part = savedStateHandle.toRoute<PracticeSetupRoute>().part
    private val _state = MutableStateFlow(PracticeSetupUiState(part))
    val state: StateFlow<PracticeSetupUiState> = _state.asStateFlow()
    private var pool: PracticePool? = null

    init {
        viewModelScope.launch {
            val p = launcher.pool(part)
            pool = p
            _state.update {
                it.copy(
                    loading = false,
                    topics = p.topics,
                    openMistakesInPart = p.groups.flatMap { g -> g.questions }.count { q -> q.id in p.openMistakeIds },
                )
            }
            recount()
        }
    }

    fun setCount(count: Int?) = updateFilter { it.copy(questionCount = count) }
    fun setDifficulty(difficulty: DifficultyFilter) = updateFilter { it.copy(difficulty = difficulty) }
    fun setSource(source: PracticeSource) = updateFilter { it.copy(source = source) }
    fun setTimed(timed: Boolean) = _state.update { it.copy(timed = timed) }
    fun setTopic(topic: String?) = updateFilter { it.copy(topic = topic) }

    private fun updateFilter(change: (PracticeFilter) -> PracticeFilter) {
        _state.update { it.copy(filter = change(it.filter)) }
        recount()
    }

    private fun recount() {
        val p = pool ?: return
        _state.update { it.copy(matchingQuestions = p.matching(it.filter).sumOf { g -> g.questions.size }) }
    }

    fun start() {
        val s = _state.value
        if (s.starting || s.matchingQuestions == 0) return
        _state.update { it.copy(starting = true) }
        viewModelScope.launch {
            val id = launcher.startPart(part, s.filter, timed = s.timed)
            _state.update { it.copy(starting = false, startedAttemptId = id) }
        }
    }

    fun onNavigated() = _state.update { it.copy(startedAttemptId = null) }
}
