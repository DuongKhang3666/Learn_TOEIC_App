package com.khang.toeic.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.datastore.ThemeMode
import com.khang.toeic.core.datastore.UserPreferences
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.notifications.ReminderScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class ProfileUiState(
    val loading: Boolean = true,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val targetScore: Int? = null,
    val examDate: LocalDate? = null,
    val dailyMinutes: Int = UserPreferences.DEFAULT_DAILY_MINUTES,
    val reminderEnabled: Boolean = false,
    val reminderMinuteOfDay: Int = UserPreferences.DEFAULT_REMINDER_MINUTE,
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val preferences: UserPreferencesRepository,
    private val reminders: ReminderScheduler,
) : ViewModel() {

    val uiState: StateFlow<ProfileUiState> = preferences.userPreferences
        .map {
            ProfileUiState(
                loading = false,
                themeMode = it.themeMode,
                targetScore = it.targetScore,
                examDate = it.examDate,
                dailyMinutes = it.dailyMinutes,
                reminderEnabled = it.reminderEnabled,
                reminderMinuteOfDay = it.reminderMinuteOfDay,
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ProfileUiState())

    fun onThemeModeSelected(mode: ThemeMode) {
        viewModelScope.launch { preferences.setThemeMode(mode) }
    }

    /** Changing the goal makes Home rebuild the plan (spec 6.5 step 5). */
    fun setGoal(targetScore: Int? = null, examDate: LocalDate? = uiState.value.examDate, dailyMinutes: Int? = null) {
        val s = uiState.value
        val target = targetScore ?: s.targetScore ?: return
        viewModelScope.launch { preferences.setStudyGoal(target, examDate, dailyMinutes ?: s.dailyMinutes) }
    }

    fun setReminder(enabled: Boolean, minuteOfDay: Int = uiState.value.reminderMinuteOfDay) {
        viewModelScope.launch {
            preferences.setReminder(enabled, minuteOfDay)
            reminders.apply(enabled, minuteOfDay)
        }
    }
}
