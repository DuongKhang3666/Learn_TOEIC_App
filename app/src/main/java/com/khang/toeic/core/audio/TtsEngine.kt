package com.khang.toeic.core.audio

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import android.util.Log
import com.khang.toeic.core.model.Accent
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicLong
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.coroutines.resume

sealed interface TtsState {
    data object Initializing : TtsState
    /** [perAccent]: installed offline voices per accent; empty lists fall back to US/default. */
    data class Ready(val voiceCount: Int, val perAccent: Map<Accent, Int> = emptyMap()) : TtsState

    /** No engine, or no English voice data installed. */
    data class Unavailable(val reason: String) : TtsState
}

/**
 * Multi-voice text-to-speech on the device engine (spec 5.3). Voices are picked per accent
 * (US/GB/AU/CA) and per speaker gender where the engine's voice names reveal it; pitch is
 * shifted as well so M and W stay distinguishable on engines with a single voice.
 */
@Singleton
class TtsEngine @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val _state = MutableStateFlow<TtsState>(TtsState.Initializing)
    val state: StateFlow<TtsState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var voicesByAccent: Map<Accent, List<Voice>> = emptyMap()
    private val pending = ConcurrentHashMap<String, CompletableDeferred<Boolean>>()
    private val ids = AtomicLong()

    /** Starts the engine once; later calls are no-ops unless the previous attempt failed. */
    @Synchronized
    fun ensureStarted() {
        if (tts != null && _state.value !is TtsState.Unavailable) return
        tts?.shutdown()
        _state.value = TtsState.Initializing
        tts = TextToSpeech(context) { status -> onInit(status) }
    }

    /** Restarts after the user installed voice data. */
    fun restart() {
        synchronized(this) {
            tts?.shutdown()
            tts = null
        }
        ensureStarted()
    }

    suspend fun awaitReady(): Boolean {
        ensureStarted()
        return state.first { it !is TtsState.Initializing } is TtsState.Ready
    }

    private fun onInit(status: Int) {
        val engine = tts
        if (status != TextToSpeech.SUCCESS || engine == null) {
            _state.value = TtsState.Unavailable("init status $status")
            return
        }
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) = Unit
            override fun onDone(utteranceId: String?) {
                utteranceId?.let { pending.remove(it)?.complete(true) }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                utteranceId?.let { pending.remove(it)?.complete(false) }
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                utteranceId?.let { pending.remove(it)?.complete(false) }
            }

            override fun onStop(utteranceId: String?, interrupted: Boolean) {
                utteranceId?.let { pending.remove(it)?.complete(false) }
            }
        })
        val english = runCatching { engine.voices.orEmpty() }.getOrDefault(emptySet())
            .filter { it.locale.language == "en" && !it.isNetworkConnectionRequired }
            .filter { TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED !in it.features.orEmpty() }
            .sortedBy { it.name }
        voicesByAccent = Accent.entries.associateWith { accent ->
            english.filter { it.locale.country.equals(accent.country, ignoreCase = true) }
        }
        val usAvailable = engine.isLanguageAvailable(Locale.US) >= TextToSpeech.LANG_AVAILABLE
        _state.value = if (english.isEmpty() && !usAvailable) {
            TtsState.Unavailable("no English voice")
        } else {
            TtsState.Ready(english.size, voicesByAccent.mapValues { it.value.size })
        }
        Log.i(TAG, "TTS ready: ${english.size} English voices " + voicesByAccent.mapValues { it.value.size })
    }

    /** Speaks [text] and suspends until it finishes; cancelling stops speech. Returns false on error. */
    suspend fun speak(text: String, voice: VoiceSpec, rate: Float): Boolean {
        if (!awaitReady()) return false
        val engine = tts ?: return false
        val id = "u${ids.incrementAndGet()}"
        val done = CompletableDeferred<Boolean>()
        pending[id] = done
        synchronized(this) {
            applyVoice(engine, voice)
            engine.setSpeechRate(rate.coerceIn(0.5f, 2f))
            val result = engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, id)
            if (result != TextToSpeech.SUCCESS) {
                pending.remove(id)
                return false
            }
        }
        return suspendCancellableCoroutine { cont ->
            cont.invokeOnCancellation {
                pending.remove(id)
                engine.stop()
            }
            done.invokeOnCompletion { cont.resume(done.getCompleted()) }
        }
    }

    fun stop() {
        tts?.stop()
        pending.values.forEach { it.complete(false) }
        pending.clear()
    }

    private fun applyVoice(engine: TextToSpeech, spec: VoiceSpec) {
        val candidates = voicesByAccent[spec.accent].orEmpty().ifEmpty { voicesByAccent[Accent.US].orEmpty() }
        val chosen = pickVoice(candidates, spec)
        if (chosen != null) {
            engine.voice = chosen
        } else {
            engine.language = spec.accent.locale.takeIf {
                engine.isLanguageAvailable(it) >= TextToSpeech.LANG_AVAILABLE
            } ?: Locale.US
        }
        // Pitch keeps speakers distinct when the engine offers only one voice per accent.
        val chosenGender = chosen?.let { genderOf(it) }
        val pitch = when {
            chosenGender != null && chosenGender == spec.gender -> 1f
            spec.gender == VoiceGender.MALE -> MALE_PITCH
            spec.gender == VoiceGender.FEMALE -> FEMALE_PITCH
            else -> 1f
        }
        engine.setPitch(pitch + spec.variant * VARIANT_PITCH_STEP)
    }

    private fun pickVoice(candidates: List<Voice>, spec: VoiceSpec): Voice? {
        if (candidates.isEmpty()) return null
        val local = candidates.filterNot { it.isNetworkConnectionRequired }
        val sameGender = local.filter { genderOf(it) == spec.gender }
        val pool = sameGender.ifEmpty { local }.ifEmpty { candidates }
        return pool[spec.variant % pool.size]
    }

    companion object {
        private const val TAG = "TtsEngine"
        private const val MALE_PITCH = 0.85f
        private const val FEMALE_PITCH = 1.15f
        private const val VARIANT_PITCH_STEP = 0.07f

        /** Google TTS voice codes known to be male / female (e.g. "en-us-x-iom-local"). */
        private val MALE_CODES = setOf("iol", "iom", "tpd", "gbb", "gbd", "rjs", "aub", "aud", "cxx", "ahp")
        private val FEMALE_CODES = setOf("iob", "iog", "sfg", "tpc", "tpf", "gba", "gbc", "gbg", "afa", "aua", "auc")

        fun genderOf(voice: Voice): VoiceGender? {
            val name = voice.name.lowercase(Locale.ROOT)
            return when {
                "female" in name -> VoiceGender.FEMALE
                "male" in name -> VoiceGender.MALE
                MALE_CODES.any { "-x-$it" in name } -> VoiceGender.MALE
                FEMALE_CODES.any { "-x-$it" in name } -> VoiceGender.FEMALE
                else -> null
            }
        }
    }
}

val Accent.country: String
    get() = when (this) {
        Accent.US -> "US"
        Accent.UK -> "GB"
        Accent.AU -> "AU"
        Accent.CA -> "CA"
    }

val Accent.locale: Locale get() = Locale.Builder().setLanguage("en").setRegion(country).build()
