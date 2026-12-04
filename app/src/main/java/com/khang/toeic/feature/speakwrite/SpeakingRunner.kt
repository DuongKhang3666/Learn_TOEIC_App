package com.khang.toeic.feature.speakwrite

import android.speech.SpeechRecognizer
import com.khang.toeic.core.audio.Beeper
import com.khang.toeic.core.audio.Recorder
import com.khang.toeic.core.audio.SpeechResult
import com.khang.toeic.core.audio.SpeechToText
import com.khang.toeic.core.model.SwTask
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import java.io.File
import java.util.Locale
import javax.inject.Inject

enum class SpeakPhase { IDLE, PREP, RESPONSE, SAVING, DONE }

/** What the timed run of one Speaking task shows. */
data class SpeakRunState(
    val phase: SpeakPhase = SpeakPhase.IDLE,
    val remainingMs: Long = 0,
    val totalMs: Long = 0,
    /** Recognised text so far (finished utterances). */
    val transcript: String = "",
    val recordFailed: Boolean = false,
    /** Recogniser error code, or 0. */
    val sttError: Int = 0,
) {
    val progress: Float get() = if (totalMs <= 0) 0f else 1f - remainingMs.toFloat() / totalMs
    val running: Boolean get() = phase == SpeakPhase.PREP || phase == SpeakPhase.RESPONSE
}

/** How to capture an answer: either or both may be on (some phones cannot share the mic). */
data class CaptureOptions(val record: Boolean = true, val transcribe: Boolean = true)

data class SpeakCapture(val audio: File?, val transcript: String, val durationMs: Long)

/**
 * Runs one Speaking task like the test (spec 5.8): beep, preparation countdown, beep, response
 * countdown while recording and recognising speech, beep. [skip] ends the current countdown
 * early. Not a singleton: each screen owns one.
 */
class SpeakingRunner @Inject constructor(
    private val recorder: Recorder,
    private val speech: SpeechToText,
    private val beeper: Beeper,
) {
    private val _state = MutableStateFlow(SpeakRunState())
    val state: StateFlow<SpeakRunState> = _state.asStateFlow()

    val partial: StateFlow<String> get() = speech.partial
    val level: StateFlow<Float> get() = speech.level
    val sttAvailable: Boolean get() = speech.isAvailable()

    private val skipSignal = Channel<Unit>(Channel.CONFLATED)

    /** Partial text already handled when the last utterance ended, so it is not added twice. */
    private var consumedPartial = ""

    fun skip() {
        skipSignal.trySend(Unit)
    }

    fun reset() {
        _state.value = SpeakRunState()
    }

    /** Runs the whole task; cancelling stops everything and throws away the recording. */
    suspend fun run(task: SwTask, audioFile: File, options: CaptureOptions, prep: Boolean = true): SpeakCapture {
        skipSignal.tryReceive()
        consumedPartial = speech.partial.value
        _state.value = SpeakRunState()
        try {
            if (prep && task.prepSec > 0) {
                beeper.beep()
                countdown(SpeakPhase.PREP, task.prepSec * 1000L)
            }
            beeper.beep()
            val recording = options.record && recorder.start(audioFile)
            if (options.record && !recording) _state.update { it.copy(recordFailed = true) }
            val started = System.nanoTime()
            val transcript = StringBuilder()
            coroutineScope {
                val stt = if (options.transcribe && speech.isAvailable()) launch { listenLoop(transcript) } else null
                countdown(SpeakPhase.RESPONSE, task.responseSec * 1000L)
                stt?.cancel()
            }
            // The utterance still being recognised when time ran out.
            speech.partial.value.takeIf { options.transcribe && it != consumedPartial }?.let { append(transcript, it) }
            val durationMs = (System.nanoTime() - started) / 1_000_000
            _state.update { it.copy(phase = SpeakPhase.SAVING, transcript = transcript.toString()) }
            val file = if (recording) recorder.stop() else null
            beeper.beep()
            return SpeakCapture(file, transcript.toString().trim(), durationMs)
        } finally {
            if (recorder.isRecording) recorder.cancel()
        }
    }

    fun markDone() = _state.update { it.copy(phase = SpeakPhase.DONE) }

    private suspend fun countdown(phase: SpeakPhase, totalMs: Long) {
        val start = System.nanoTime()
        _state.update { it.copy(phase = phase, totalMs = totalMs, remainingMs = totalMs) }
        while (true) {
            val left = totalMs - (System.nanoTime() - start) / 1_000_000
            _state.update { it.copy(remainingMs = left.coerceAtLeast(0)) }
            if (left <= 0) break
            val skipped = withTimeoutOrNull(TICK_MS.coerceAtMost(left)) { skipSignal.receive() }
            // A "skip preparation" tap that lands just after the answer started must not end it.
            val guarded = phase == SpeakPhase.RESPONSE && totalMs - left < SKIP_GUARD_MS
            if (skipped != null && !guarded) break
        }
        _state.update { it.copy(remainingMs = 0) }
    }

    /** Recognises utterance after utterance until cancelled, appending each to [out]. */
    private suspend fun listenLoop(out: StringBuilder) = coroutineScope {
        var failures = 0
        while (isActive) {
            val r = speech.listen(Locale.US)
            consumedPartial = speech.partial.value
            when (r) {
                is SpeechResult.Heard -> {
                    failures = 0
                    append(out, r.alternatives.first())
                    _state.update { it.copy(transcript = out.toString()) }
                }
                SpeechResult.NoMatch -> failures = 0
                is SpeechResult.Failed -> {
                    failures++
                    _state.update { it.copy(sttError = r.error) }
                    if (r.error in FATAL || failures >= MAX_FAILURES) return@coroutineScope
                    delay(RETRY_MS)
                }
            }
        }
    }

    private fun append(out: StringBuilder, text: String) {
        val t = text.trim()
        if (t.isEmpty()) return
        if (out.isNotEmpty()) out.append(' ')
        out.append(t)
    }

    private companion object {
        const val TICK_MS = 100L
        const val SKIP_GUARD_MS = 1_000L
        // SpeechRecognizer.ERROR_LANGUAGE_* (API 31); older recognisers never report them.
        const val ERROR_LANGUAGE_NOT_SUPPORTED = 12
        const val ERROR_LANGUAGE_UNAVAILABLE = 13
        const val RETRY_MS = 300L
        const val MAX_FAILURES = 3
        val FATAL = setOf(
            SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS,
            SpeechRecognizer.ERROR_CLIENT,
            SpeechRecognizer.ERROR_NETWORK,
            ERROR_LANGUAGE_NOT_SUPPORTED,
            ERROR_LANGUAGE_UNAVAILABLE,
        )
    }
}
