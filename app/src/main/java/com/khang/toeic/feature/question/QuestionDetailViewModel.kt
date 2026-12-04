package com.khang.toeic.feature.question

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.QuestionRepository
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.navigation.QuestionDetailRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuestionDetailUiState(
    val loading: Boolean = true,
    /** The whole group (context), with [questionId] highlighted. */
    val group: QuestionGroup? = null,
    val questionId: String = "",
)

/** One question shown with its answer and explanation (from the mistake notebook / bookmarks). */
@HiltViewModel
class QuestionDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    questions: QuestionRepository,
) : ViewModel() {

    private val questionId = savedStateHandle.toRoute<QuestionDetailRoute>().questionId
    private val _state = MutableStateFlow(QuestionDetailUiState(questionId = questionId))
    val state: StateFlow<QuestionDetailUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val ref = questions.getGroupsForQuestions(listOf(questionId)).firstOrNull()
            // Load the full group so conversations/passages keep all their questions as context.
            val group = ref?.let { questions.getGroup(it.id) }
            _state.value = QuestionDetailUiState(loading = false, group = group, questionId = questionId)
        }
    }
}
