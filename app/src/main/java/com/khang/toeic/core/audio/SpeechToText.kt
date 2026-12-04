package com.khang.toeic.core.audio

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.util.Locale
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

sealed interface SpeechResult {
    /** Best guesses of the recogniser, most likely first. */
    data class Heard(val alternatives: List<String>) : SpeechResult

    /** Nothing understood (silence, noise). */
    data object NoMatch : SpeechResult

    /** No recogniser, no network for an online one, or no permission. */
    data class Failed(val error: Int) : SpeechResult
}

/** Speech recognition through the device's [SpeechRecognizer] (spec 5.7 shadowing score). */
@Singleton
class SpeechToText @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val _partial = MutableStateFlow("")

    /** Live text while listening, for the UI. */
    val partial: StateFlow<String> = _partial.asStateFlow()

    private val _level = MutableStateFlow(0f)

    /** Input level 0..1 while listening. */
    val level: StateFlow<Float> = _level.asStateFlow()

    fun isAvailable(): Boolean = SpeechRecognizer.isRecognitionAvailable(context)

    /** Listens for one utterance; cancelling the coroutine stops listening. */
    suspend fun listen(locale: Locale = Locale.US): SpeechResult = withContext<SpeechResult>(Dispatchers.Main) {
        if (!isAvailable()) return@withContext SpeechResult.Failed(SpeechRecognizer.ERROR_CLIENT)
        val recognizer = SpeechRecognizer.createSpeechRecognizer(context)
        _partial.value = ""
        _level.value = 0f
        try {
            suspendCancellableCoroutine<SpeechResult> { cont ->
                fun finish(result: SpeechResult) {
                    if (cont.isActive) cont.resume(result)
                }
                recognizer.setRecognitionListener(object : RecognitionListener {
                    override fun onReadyForSpeech(params: Bundle?) = Unit
                    override fun onBeginningOfSpeech() = Unit
                    override fun onRmsChanged(rmsdB: Float) {
                        // Roughly -2 dB (silence) .. 10 dB (loud speech).
                        _level.value = ((rmsdB + 2f) / 12f).coerceIn(0f, 1f)
                    }
                    override fun onBufferReceived(buffer: ByteArray?) = Unit
                    override fun onEndOfSpeech() {
                        _level.value = 0f
                    }

                    override fun onError(error: Int) {
                        finish(
                            if (error == SpeechRecognizer.ERROR_NO_MATCH || error == SpeechRecognizer.ERROR_SPEECH_TIMEOUT) {
                                SpeechResult.NoMatch
                            } else {
                                SpeechResult.Failed(error)
                            },
                        )
                    }

                    override fun onResults(results: Bundle?) {
                        val texts = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty().filter { it.isNotBlank() }
                        finish(if (texts.isEmpty()) SpeechResult.NoMatch else SpeechResult.Heard(texts))
                    }

                    override fun onPartialResults(partialResults: Bundle?) {
                        partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()?.let { _partial.value = it }
                    }

                    override fun onEvent(eventType: Int, params: Bundle?) = Unit
                })
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)
                    .putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    .putExtra(RecognizerIntent.EXTRA_LANGUAGE, locale.toLanguageTag())
                    .putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                    .putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, MAX_RESULTS)
                // Cancelling resumes the finally block below on Main, which destroys the recogniser.
                recognizer.startListening(intent)
            }
        } finally {
            _level.value = 0f
            recognizer.destroy()
        }
    }

    private companion object {
        const val MAX_RESULTS = 5
    }
}
