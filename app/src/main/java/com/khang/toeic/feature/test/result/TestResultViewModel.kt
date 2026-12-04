package com.khang.toeic.feature.test.result

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.navigation.TestResultRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TestResultUiState(
    val loading: Boolean = true,
    val details: AttemptDetails? = null,
    /** Total of the previous finished attempt of the same kind, for comparison. */
    val previousTotal: Int? = null,
    val fromOnboarding: Boolean = false,
)

@HiltViewModel
class TestResultViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val loader: AttemptDetailsLoader,
    private val attempts: AttemptRepository,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<TestResultRoute>()
    private val _state = MutableStateFlow(TestResultUiState(fromOnboarding = route.fromOnboarding))
    val state: StateFlow<TestResultUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val details = loader.load(route.attemptId)
            val previous = details?.let { d ->
                attempts.observeFinishedByKinds(listOf(d.attempt.kind)).first()
                    .filter { it.id != d.attempt.id && (it.finishedAt ?: 0) < (d.attempt.finishedAt ?: Long.MAX_VALUE) }
                    .firstNotNullOfOrNull { it.total?.score }
            }
            _state.update { it.copy(loading = false, details = details, previousTotal = previous) }
        }
    }
}
