package com.khang.toeic.feature.vocab

import com.khang.toeic.core.audio.TtsEngine
import com.khang.toeic.core.audio.TtsState
import com.khang.toeic.core.audio.VoiceGender
import com.khang.toeic.core.audio.VoiceSpec
import com.khang.toeic.core.datastore.UserPreferencesRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject

/** Reads words and example sentences aloud in the user's preferred accent and speed. */
class WordSpeaker @Inject constructor(
    private val tts: TtsEngine,
    private val preferences: UserPreferencesRepository,
) {
    fun warmUp() = tts.ensureStarted()

    val isAvailable: Boolean get() = tts.state.value is TtsState.Ready

    suspend fun speak(text: String, slow: Boolean = false): Boolean {
        tts.ensureStarted()
        val prefs = preferences.userPreferences.first()
        val rate = if (slow) prefs.ttsRate * SLOW_FACTOR else prefs.ttsRate
        return tts.speak(text, VoiceSpec(prefs.preferredAccent, VoiceGender.NEUTRAL), rate)
    }

    fun stop() = tts.stop()

    private companion object {
        const val SLOW_FACTOR = 0.7f
    }
}
