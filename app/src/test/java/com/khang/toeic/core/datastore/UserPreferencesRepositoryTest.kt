package com.khang.toeic.core.datastore

import com.khang.toeic.testing.InMemoryPreferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class UserPreferencesRepositoryTest {

    private val repository = UserPreferencesRepository(InMemoryPreferencesDataStore())

    @Test
    fun themeMode_defaultsToSystem() = runTest {
        assertEquals(ThemeMode.SYSTEM, repository.userPreferences.first().themeMode)
    }

    @Test
    fun themeMode_persistsChanges() = runTest {
        repository.setThemeMode(ThemeMode.DARK)
        assertEquals(ThemeMode.DARK, repository.userPreferences.first().themeMode)

        repository.setThemeMode(ThemeMode.LIGHT)
        assertEquals(ThemeMode.LIGHT, repository.userPreferences.first().themeMode)
    }
}
