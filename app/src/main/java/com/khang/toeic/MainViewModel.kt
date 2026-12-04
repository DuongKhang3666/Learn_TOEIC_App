package com.khang.toeic

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.content.ContentSeeder
import com.khang.toeic.core.content.SeedState
import com.khang.toeic.core.datastore.ThemeMode
import com.khang.toeic.core.datastore.UserPreferencesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    preferences: UserPreferencesRepository,
    private val contentSeeder: ContentSeeder,
) : ViewModel() {

    val themeMode: StateFlow<ThemeMode> = preferences.userPreferences
        .map { it.themeMode }
        .stateIn(viewModelScope, SharingStarted.Eagerly, ThemeMode.SYSTEM)

    val seedState: StateFlow<SeedState> = contentSeeder.state

    init {
        seed()
    }

    fun seed() {
        viewModelScope.launch { contentSeeder.ensureSeeded() }
    }
}
