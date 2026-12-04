package com.khang.toeic.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.Attempt
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.TestType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import com.khang.toeic.core.data.MistakeRepository
import com.khang.toeic.core.data.VocabStudyRepository
import kotlinx.coroutines.flow.stateIn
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
    val placementTestId: String? = null,
    val openMistakes: Int = 0,
    val dueCards: Int = 0,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    preferences: UserPreferencesRepository,
    attempts: AttemptRepository,
    tests: TestRepository,
    mistakes: MistakeRepository,
    vocab: VocabStudyRepository,
) : ViewModel() {

    private val base = combine(
        preferences.userPreferences,
        attempts.observeInProgress(),
        attempts.observeFinishedByKinds(SCORED_KINDS),
        tests.observeAllTests(),
        mistakes.observeOpenCount(),
    ) { prefs, inProgress, scored, allTests, openMistakes ->
        HomeUiState(
            loading = false,
            displayName = prefs.displayName,
            targetScore = prefs.targetScore,
            examDate = prefs.examDate,
            inProgress = inProgress,
            inProgressTitle = inProgress?.testId?.let { id -> allTests.firstOrNull { it.id == id }?.title },
            latestScored = scored.firstOrNull { it.total != null && it.listeningScaled != null && it.readingScaled != null }
                ?: scored.firstOrNull { it.total != null },
            placementTestId = allTests.firstOrNull { it.type == TestType.PLACEMENT }?.id,
            openMistakes = openMistakes,
        )
    }

    val state: StateFlow<HomeUiState> = combine(base, vocab.observeDueCount()) { s, due ->
        s.copy(dueCards = due)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), HomeUiState())

    private companion object {
        val SCORED_KINDS = listOf(AttemptKind.PLACEMENT, AttemptKind.FULL, AttemptKind.MINI)
    }
}
