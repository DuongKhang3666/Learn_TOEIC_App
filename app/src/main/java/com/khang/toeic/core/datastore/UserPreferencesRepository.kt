package com.khang.toeic.core.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.scoring.RealScore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferencesRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) {

    val userPreferences: Flow<UserPreferences> = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { it.toUserPreferences() }

    suspend fun setThemeMode(mode: ThemeMode) = edit { it[Keys.THEME_MODE] = mode.name }

    suspend fun setDisplayName(name: String) = edit { it[Keys.DISPLAY_NAME] = name.trim() }

    /** Saves the study goal chosen in onboarding or in the plan settings (spec 5.1). */
    suspend fun setStudyGoal(targetScore: Int, examDate: LocalDate?, dailyMinutes: Int) = edit {
        it[Keys.TARGET_SCORE] = targetScore.coerceIn(10, 990)
        if (examDate != null) it[Keys.EXAM_DATE] = examDate.toString() else it.remove(Keys.EXAM_DATE)
        it[Keys.DAILY_MINUTES] = dailyMinutes.coerceIn(5, 300)
    }

    suspend fun setOnboardingDone(done: Boolean) = edit { it[Keys.ONBOARDING_DONE] = done }

    suspend fun setFontScale(scale: Float) = edit { it[Keys.FONT_SCALE] = scale.coerceIn(0.85f, 1.5f) }

    suspend fun setPreferredAccent(accent: Accent) = edit { it[Keys.PREFERRED_ACCENT] = accent.name }

    suspend fun setTtsRate(rate: Float) = edit { it[Keys.TTS_RATE] = rate.coerceIn(0.5f, 2f) }

    suspend fun setReminder(enabled: Boolean, minuteOfDay: Int) = edit {
        it[Keys.REMINDER_ENABLED] = enabled
        it[Keys.REMINDER_MINUTE] = minuteOfDay.coerceIn(0, 24 * 60 - 1)
    }

    suspend fun setDesiredRetention(value: Float) = edit {
        it[Keys.DESIRED_RETENTION] = value.coerceIn(UserPreferences.MIN_RETENTION, UserPreferences.MAX_RETENTION)
    }

    suspend fun setCardLimits(newPerDay: Int, maxReviewsPerDay: Int) = edit {
        it[Keys.NEW_CARDS_PER_DAY] = newPerDay.coerceIn(0, 100)
        it[Keys.MAX_REVIEWS_PER_DAY] = maxReviewsPerDay.coerceIn(10, 1000)
    }

    suspend fun setAiSettings(enabled: Boolean, model: String, dailyLimit: Int) = edit {
        it[Keys.AI_ENABLED] = enabled
        it[Keys.AI_MODEL] = model.trim().ifEmpty { UserPreferences.DEFAULT_AI_MODEL }
        it[Keys.AI_DAILY_LIMIT] = dailyLimit.coerceIn(1, 500)
    }

    suspend fun addRealScore(score: RealScore) = edit {
        it[Keys.REAL_SCORES] = encodeScores((decodeScores(it[Keys.REAL_SCORES]) + score).sortedBy { s -> s.date })
    }

    suspend fun removeRealScore(score: RealScore) = edit {
        val list = decodeScores(it[Keys.REAL_SCORES]).toMutableList()
        list.remove(score)
        if (list.isEmpty()) it.remove(Keys.REAL_SCORES) else it[Keys.REAL_SCORES] = encodeScores(list)
    }

    private fun decodeScores(raw: String?): List<RealScore> =
        raw.orEmpty().lines().filter { it.isNotBlank() }.mapNotNull(RealScore::decode)

    private fun encodeScores(list: List<RealScore>) = list.joinToString(SEPARATOR) { it.encode() }

    private suspend fun edit(block: (MutablePreferences) -> Unit) {
        dataStore.edit { block(it) }
    }

    private fun Preferences.toUserPreferences() = UserPreferences(
        displayName = this[Keys.DISPLAY_NAME].orEmpty(),
        targetScore = this[Keys.TARGET_SCORE],
        examDate = this[Keys.EXAM_DATE]?.let { runCatching { LocalDate.parse(it) }.getOrNull() },
        dailyMinutes = this[Keys.DAILY_MINUTES] ?: UserPreferences.DEFAULT_DAILY_MINUTES,
        onboardingDone = this[Keys.ONBOARDING_DONE] ?: false,
        themeMode = enumOrDefault(this[Keys.THEME_MODE], ThemeMode.SYSTEM),
        fontScale = this[Keys.FONT_SCALE] ?: 1f,
        preferredAccent = enumOrDefault(this[Keys.PREFERRED_ACCENT], Accent.US),
        ttsRate = this[Keys.TTS_RATE] ?: 1f,
        reminderEnabled = this[Keys.REMINDER_ENABLED] ?: false,
        reminderMinuteOfDay = this[Keys.REMINDER_MINUTE] ?: UserPreferences.DEFAULT_REMINDER_MINUTE,
        newCardsPerDay = this[Keys.NEW_CARDS_PER_DAY] ?: UserPreferences.DEFAULT_NEW_CARDS,
        maxReviewsPerDay = this[Keys.MAX_REVIEWS_PER_DAY] ?: UserPreferences.DEFAULT_MAX_REVIEWS,
        aiEnabled = this[Keys.AI_ENABLED] ?: false,
        aiModel = this[Keys.AI_MODEL] ?: UserPreferences.DEFAULT_AI_MODEL,
        aiDailyLimit = this[Keys.AI_DAILY_LIMIT] ?: UserPreferences.DEFAULT_AI_DAILY_LIMIT,
        realScores = decodeScores(this[Keys.REAL_SCORES]),
        desiredRetention = this[Keys.DESIRED_RETENTION] ?: UserPreferences.DEFAULT_RETENTION,
    )

    private inline fun <reified E : Enum<E>> enumOrDefault(name: String?, default: E): E =
        name?.let { n -> enumValues<E>().firstOrNull { it.name == n } } ?: default

    private companion object {
        const val SEPARATOR = "\n"
    }

    private object Keys {
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val TARGET_SCORE = intPreferencesKey("target_score")
        val EXAM_DATE = stringPreferencesKey("exam_date")
        val DAILY_MINUTES = intPreferencesKey("daily_minutes")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val PREFERRED_ACCENT = stringPreferencesKey("preferred_accent")
        val TTS_RATE = floatPreferencesKey("tts_rate")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val NEW_CARDS_PER_DAY = intPreferencesKey("new_cards_per_day")
        val MAX_REVIEWS_PER_DAY = intPreferencesKey("max_reviews_per_day")
        val AI_ENABLED = booleanPreferencesKey("ai_enabled")
        val AI_MODEL = stringPreferencesKey("ai_model")
        val AI_DAILY_LIMIT = intPreferencesKey("ai_daily_limit")
        val REAL_SCORES = stringPreferencesKey("real_scores")
        val DESIRED_RETENTION = floatPreferencesKey("desired_retention")
    }
}
