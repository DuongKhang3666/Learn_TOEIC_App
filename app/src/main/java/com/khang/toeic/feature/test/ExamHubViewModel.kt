package com.khang.toeic.feature.test

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.Attempt
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.model.TestDefinition
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class ExamHubUiState(
    val loading: Boolean = true,
    val tests: List<TestDefinition> = emptyList(),
    val inProgress: Attempt? = null,
    val history: List<Attempt> = emptyList(),
    /** testId → title, for naming attempts. */
    val titles: Map<String, String> = emptyMap(),
    /** Tests already taken in exam mode: a retake does not count for the score estimate. */
    val doneTestIds: Set<String> = emptySet(),
)

@HiltViewModel
class ExamHubViewModel @Inject constructor(
    tests: TestRepository,
    attempts: AttemptRepository,
) : ViewModel() {

    val state: StateFlow<ExamHubUiState> = combine(
        tests.observeAllTests(),
        attempts.observeInProgress(),
        attempts.observeFinished(limit = 30),
        attempts.observeFinishedByKinds(com.khang.toeic.core.data.DefaultLearningProgressRepository.SCORED_KINDS),
    ) { all, inProgress, history, scored ->
        ExamHubUiState(
            loading = false,
            tests = all.filter { it.type != com.khang.toeic.core.model.TestType.UNIT }.sortedBy { it.type.ordinal },
            inProgress = inProgress,
            history = history,
            doneTestIds = scored.mapNotNull { it.testId }.toSet(),
            titles = all.associate { it.id to it.title },
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExamHubUiState())
}
