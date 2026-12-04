package com.khang.toeic.core.audio

import android.media.AudioManager
import android.media.ToneGenerator
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

/** Short beep marking the start and end of a timed answer (spec 5.8). */
@Singleton
class Beeper @Inject constructor() {

    suspend fun beep(durationMs: Int = BEEP_MS) {
        val tone = runCatching { ToneGenerator(AudioManager.STREAM_MUSIC, VOLUME) }.getOrNull() ?: return
        try {
            tone.startTone(ToneGenerator.TONE_PROP_BEEP, durationMs)
            delay(durationMs + 50L)
        } finally {
            tone.release()
        }
    }

    private companion object {
        const val BEEP_MS = 300
        const val VOLUME = 80
    }
}
