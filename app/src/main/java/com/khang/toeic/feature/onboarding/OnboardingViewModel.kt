package com.khang.toeic.feature.onboarding

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.TestType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

enum class OnboardingStep { GOAL, PLACEMENT }

sealed interface OnboardingResult {
    data class StartPlacement(val testId: String) : OnboardingResult
    data object Skip : OnboardingResult
}

data class OnboardingUiState(
    val step: OnboardingStep = OnboardingStep.GOAL,
    val name: String = "",
    val targetScore: Int = 650,
    val examDate: LocalDate? = null,
    val dailyMinutes: Int = 30,
    val placement: TestDefinition? = null,
    val result: OnboardingResult? = null,
)

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val preferences: UserPreferencesRepository,
    tests: TestRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(OnboardingUiState())
    val state: StateFlow<OnboardingUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            val prefs = preferences.userPreferences.first()
            val placement = tests.observeTestsByType(TestType.PLACEMENT).first().firstOrNull()
            _state.update {
                it.copy(
                    name = prefs.displayName,
                    targetScore = prefs.targetScore ?: it.targetScore,
                    examDate = prefs.examDate,
                    dailyMinutes = prefs.dailyMinutes,
                    placement = placement,
                )
            }
        }
    }

    fun setName(name: String) = _state.update { it.copy(name = name.take(MAX_NAME)) }
    fun setTarget(score: Int) = _state.update { it.copy(targetScore = score) }
    fun setExamDate(date: LocalDate?) = _state.update { it.copy(examDate = date) }
    fun setDailyMinutes(minutes: Int) = _state.update { it.copy(dailyMinutes = minutes) }

    fun next() {
        val s = _state.value
        viewModelScope.launch {
            preferences.setDisplayName(s.name)
            preferences.setStudyGoal(s.targetScore, s.examDate, s.dailyMinutes)
            _state.update { it.copy(step = OnboardingStep.PLACEMENT) }
        }
    }

    fun back() = _state.update { it.copy(step = OnboardingStep.GOAL) }

    fun finish(startPlacement: Boolean) {
        viewModelScope.launch {
            preferences.setOnboardingDone(true)
            val placementId = _state.value.placement?.id
            _state.update {
                it.copy(
                    result = if (startPlacement && placementId != null) {
                        OnboardingResult.StartPlacement(placementId)
                    } else {
                        OnboardingResult.Skip
                    },
                )
            }
        }
    }

    companion object {
        val TARGETS = listOf(450, 550, 650, 750, 850, 900)
        val DAILY_MINUTES = listOf(15, 30, 45, 60, 90)
        private const val MAX_NAME = 40
    }
}
