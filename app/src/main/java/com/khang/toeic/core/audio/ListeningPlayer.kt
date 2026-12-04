package com.khang.toeic.core.audio

import kotlinx.coroutines.delay
import javax.inject.Inject

/**
 * Plays an [AudioScript] segment by segment. Pausing = cancelling the calling coroutine;
 * resuming = calling [play] again from the last reported segment.
 */
class ListeningPlayer @Inject constructor(
    private val tts: TtsEngine,
    private val clips: AudioClipPlayer,
) {
    /**
     * @param speed playback speed (0.75–1.5). TTS uses it as speech rate × the user's base rate.
     * @param onSegment called before each segment starts, so the UI can highlight the line.
     * @return true if every segment played (false if speech or a clip failed).
     */
    suspend fun play(
        script: AudioScript,
        fromSegment: Int = 0,
        speed: Float = 1f,
        baseRate: Float = 1f,
        onSegment: (index: Int, segment: AudioSegment) -> Unit = { _, _ -> },
    ): Boolean {
        var ok = true
        try {
            for (i in fromSegment.coerceAtLeast(0) until script.segments.size) {
                val segment = script.segments[i]
                onSegment(i, segment)
                when (segment) {
                    is AudioSegment.Speech -> ok = tts.speak(segment.text, segment.voice, baseRate * speed) && ok
                    is AudioSegment.Pause -> delay(segment.ms)
                    is AudioSegment.Clip -> ok = clips.play(segment.assetPath, speed) && ok
                }
            }
        } finally {
            // Also runs on cancellation so nothing keeps talking after a pause or page change.
            tts.stop()
            clips.stop()
        }
        return ok
    }
}
