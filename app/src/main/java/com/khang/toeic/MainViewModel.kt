package com.khang.toeic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.content.ContentSeeder
import com.khang.toeic.core.content.SeedState
import com.khang.toeic.core.datastore.ThemeMode
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.navigation.HomeRoute
import com.khang.toeic.navigation.OnboardingRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val preferences: UserPreferencesRepository,
    private val contentSeeder: ContentSeeder,
) : ViewModel() {

    val themeMode: StateFlow<ThemeMode> = preferences.userPreferences
        .map { it.themeMode }
        .stateIn(viewModelScope, SharingStarted.Eagerly, ThemeMode.SYSTEM)

    /** In-app text size on top of the system one (spec 5.12). */
    val fontScale: StateFlow<Float> = preferences.userPreferences
        .map { it.fontScale }
        .stateIn(viewModelScope, SharingStarted.Eagerly, 1f)

    val seedState: StateFlow<SeedState> = contentSeeder.state

    /** Decided once at launch: onboarding until it has been completed. Null while loading. */
    val startDestination: StateFlow<Any?> = flow<Any?> {
        emit(if (preferences.userPreferences.first().onboardingDone) HomeRoute else OnboardingRoute)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    init {
        seed()
    }

    fun seed() {
        viewModelScope.launch { contentSeeder.ensureSeeded() }
    }
}
