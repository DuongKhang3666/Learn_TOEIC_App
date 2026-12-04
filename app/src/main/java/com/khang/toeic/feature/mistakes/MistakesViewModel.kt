package com.khang.toeic.feature.mistakes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.MistakeItem
import com.khang.toeic.core.data.MistakeRepository
import com.khang.toeic.core.data.PracticeLauncher
import com.khang.toeic.core.model.MistakeStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class MistakeGrouping { PART, SKILL, TRAP }

data class MistakesUiState(
    val loading: Boolean = true,
    val items: List<MistakeItem> = emptyList(),
    val grouping: MistakeGrouping = MistakeGrouping.PART,
    val includeFixed: Boolean = false,
    val starting: Boolean = false,
    val startedAttemptId: Long? = null,
) {
    val openCount: Int get() = items.count { it.status == MistakeStatus.OPEN }

    /** Section key → items; the screen turns keys into labels. Sections ordered by size then key. */
    val sections: List<Pair<String, List<MistakeItem>>>
        get() = when (grouping) {
            MistakeGrouping.PART -> items.groupBy { it.part.toString() }.toList().sortedBy { it.first }
            MistakeGrouping.SKILL -> items.groupBy { it.skillTag.orEmpty() }.toList()
                .sortedWith(compareByDescending<Pair<String, List<MistakeItem>>> { it.second.size }.thenBy { it.first })
            MistakeGrouping.TRAP -> items.groupBy { it.trapTag.orEmpty() }.toList()
                .sortedWith(compareByDescending<Pair<String, List<MistakeItem>>> { it.second.size }.thenBy { it.first })
        }
}

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class MistakesViewModel @Inject constructor(
    mistakes: MistakeRepository,
    private val launcher: PracticeLauncher,
) : ViewModel() {

    private val controls = MutableStateFlow(MistakesUiState())

    val state: StateFlow<MistakesUiState> = combine(
        controls,
        controls.map { it.includeFixed }.distinctUntilChanged().flatMapLatest { mistakes.observeMistakes(it) },
    ) { c, items -> c.copy(loading = false, items = items) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), MistakesUiState())

    fun setGrouping(grouping: MistakeGrouping) = controls.update { it.copy(grouping = grouping) }
    fun setIncludeFixed(include: Boolean) = controls.update { it.copy(includeFixed = include) }

    fun redo() {
        if (controls.value.starting) return
        controls.update { it.copy(starting = true) }
        viewModelScope.launch {
            val id = launcher.startMistakes()
            controls.update { it.copy(starting = false, startedAttemptId = id) }
        }
    }

    fun onNavigated() = controls.update { it.copy(startedAttemptId = null) }
}
