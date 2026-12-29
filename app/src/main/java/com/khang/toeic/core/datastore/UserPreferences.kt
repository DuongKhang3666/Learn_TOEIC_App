package com.khang.toeic.core.datastore

import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.scoring.RealScore
import java.time.LocalDate

enum class ThemeMode { SYSTEM, LIGHT, DARK }

/** Lightweight user settings kept in DataStore (spec 7.3). */
data class UserPreferences(
    val displayName: String = "",
    /** Target TOEIC L&R score; null until onboarding sets it. */
    val targetScore: Int? = null,
    val examDate: LocalDate? = null,
    val dailyMinutes: Int = DEFAULT_DAILY_MINUTES,
    val onboardingDone: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val fontScale: Float = 1f,
    val preferredAccent: Accent = Accent.US,
    val ttsRate: Float = 1f,
    val reminderEnabled: Boolean = false,
    /** Minutes after midnight, e.g. 20:00 = 1200. */
    val reminderMinuteOfDay: Int = DEFAULT_REMINDER_MINUTE,
    val newCardsPerDay: Int = DEFAULT_NEW_CARDS,
    val maxReviewsPerDay: Int = DEFAULT_MAX_REVIEWS,
    val aiEnabled: Boolean = false,
    val aiModel: String = DEFAULT_AI_MODEL,
    val aiDailyLimit: Int = DEFAULT_AI_DAILY_LIMIT,
    /** Real scores entered for calibration (weakness #4), oldest first. */
    val realScores: List<RealScore> = emptyList(),
    /** FSRS target recall, 0.80–0.95: higher means more reviews and firmer memory. */
    val desiredRetention: Float = DEFAULT_RETENTION,
) {
    companion object {
        const val DEFAULT_DAILY_MINUTES = 30
        const val DEFAULT_REMINDER_MINUTE = 20 * 60
        const val DEFAULT_NEW_CARDS = 15
        const val DEFAULT_MAX_REVIEWS = 200
        const val DEFAULT_AI_MODEL = "claude-sonnet-5-5"
        const val DEFAULT_AI_DAILY_LIMIT = 30
        const val DEFAULT_RETENTION = 0.9f
        const val MIN_RETENTION = 0.8f
        const val MAX_RETENTION = 0.95f
    }
}
