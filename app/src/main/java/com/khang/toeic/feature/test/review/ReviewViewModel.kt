package com.khang.toeic.feature.test.review

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.model.Question
import com.khang.toeic.feature.test.result.AttemptDetails
import com.khang.toeic.feature.test.result.AttemptDetailsLoader
import com.khang.toeic.feature.test.session.SessionPage
import com.khang.toeic.navigation.ReviewRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class ReviewFilter { ALL, WRONG, FLAGGED, BLANK }

/** A page with only the questions that pass the filter (and their printed numbers). */
data class ReviewPage(val page: SessionPage, val questions: List<Pair<Int, Question>>)

data class ReviewUiState(
    val loading: Boolean = true,
    val details: AttemptDetails? = null,
    val filter: ReviewFilter = ReviewFilter.ALL,
    val pages: List<ReviewPage> = emptyList(),
    val counts: Map<ReviewFilter, Int> = emptyMap(),
)

@HiltViewModel
class ReviewViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val loader: AttemptDetailsLoader,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<ReviewRoute>()
    private val _state = MutableStateFlow(ReviewUiState())
    val state: StateFlow<ReviewUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val details = loader.load(route.attemptId)
            _state.update { it.copy(loading = false, details = details) }
            details?.let { d ->
                _state.update { s ->
                    s.copy(counts = ReviewFilter.entries.associateWith { f -> filterPages(d, f).sumOf { it.questions.size } })
                }
            }
            setFilter(ReviewFilter.ALL)
        }
    }

    fun setFilter(filter: ReviewFilter) {
        val details = _state.value.details ?: return
        _state.update { it.copy(filter = filter, pages = filterPages(details, filter)) }
    }

    private fun filterPages(details: AttemptDetails, filter: ReviewFilter): List<ReviewPage> =
        details.pages.mapNotNull { page ->
            val questions = page.group.questions.mapIndexedNotNull { i, q ->
                val answer = details.answers[q.id]
                val keep = when (filter) {
                    ReviewFilter.ALL -> true
                    ReviewFilter.WRONG -> answer?.selectedIndex != null && answer.selectedIndex != q.answer
                    ReviewFilter.FLAGGED -> answer?.flagged == true
                    ReviewFilter.BLANK -> answer?.selectedIndex == null
                }
                if (keep) (page.firstNumber + i) to q else null
            }
            if (questions.isEmpty()) null else ReviewPage(page, questions)
        }
}
