package com.khang.toeic.core.datastore

import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.scoring.RealScore
import com.khang.toeic.core.scoring.RealScoreSource
import com.khang.toeic.testing.InMemoryPreferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.time.LocalDate

class UserPreferencesRepositoryTest {

    private val repository = UserPreferencesRepository(InMemoryPreferencesDataStore())

    private suspend fun prefs() = repository.userPreferences.first()

    @Test
    fun defaults_areApplied() = runTest {
        val p = prefs()
        assertEquals(ThemeMode.SYSTEM, p.themeMode)
        assertNull(p.targetScore)
        assertEquals(UserPreferences.DEFAULT_DAILY_MINUTES, p.dailyMinutes)
        assertEquals(Accent.US, p.preferredAccent)
        assertEquals(UserPreferences.DEFAULT_AI_MODEL, p.aiModel)
    }

    @Test
    fun themeMode_persistsChanges() = runTest {
        repository.setThemeMode(ThemeMode.DARK)
        assertEquals(ThemeMode.DARK, prefs().themeMode)
        repository.setThemeMode(ThemeMode.LIGHT)
        assertEquals(ThemeMode.LIGHT, prefs().themeMode)
    }

    @Test
    fun studyGoal_isStoredAndClamped() = runTest {
        repository.setStudyGoal(1200, LocalDate.of(2027, 3, 15), 45)
        val p = prefs()
        assertEquals(990, p.targetScore)
        assertEquals(LocalDate.of(2027, 3, 15), p.examDate)
        assertEquals(45, p.dailyMinutes)

        repository.setStudyGoal(650, null, 30)
        assertNull(prefs().examDate)
    }

    @Test
    fun reminderAndAccent_roundTrip() = runTest {
        repository.setReminder(enabled = true, minuteOfDay = 21 * 60 + 30)
        repository.setPreferredAccent(Accent.UK)
        val p = prefs()
        assertEquals(true, p.reminderEnabled)
        assertEquals(21 * 60 + 30, p.reminderMinuteOfDay)
        assertEquals(Accent.UK, p.preferredAccent)
    }

    @Test
    fun realScores_addSortedAndRemove() = runTest {
        val late = RealScore(LocalDate.of(2026, 9, 1), 400, 350, RealScoreSource.OFFICIAL_EXAM)
        val early = RealScore(LocalDate.of(2026, 3, 1), 300, 250, RealScoreSource.ETS_BOOK)
        repository.addRealScore(late)
        repository.addRealScore(early)
        assertEquals(listOf(early, late), prefs().realScores)
        repository.removeRealScore(late)
        assertEquals(listOf(early), prefs().realScores)
        repository.removeRealScore(early)
        assertEquals(emptyList<RealScore>(), prefs().realScores)
    }
}
