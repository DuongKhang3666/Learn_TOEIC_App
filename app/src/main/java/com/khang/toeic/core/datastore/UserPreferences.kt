package com.khang.toeic.core.datastore

enum class ThemeMode { SYSTEM, LIGHT, DARK }

/**
 * Lightweight user settings kept in DataStore (spec 7.3).
 * More fields (target score, reminder time, TTS options…) are added in later phases.
 */
data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
)
