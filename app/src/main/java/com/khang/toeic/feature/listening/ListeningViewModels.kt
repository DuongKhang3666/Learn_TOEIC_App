package com.khang.toeic.feature.listening

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.audio.AudioScript
import com.khang.toeic.core.audio.AudioSegment
import com.khang.toeic.core.audio.AudioClipPlayer
import com.khang.toeic.core.audio.ListeningPlayer
import com.khang.toeic.core.audio.Recorder
import com.khang.toeic.core.audio.SpeechResult
import com.khang.toeic.core.audio.SpeechToText
import com.khang.toeic.core.audio.TtsEngine
import com.khang.toeic.core.audio.TtsState
import com.khang.toeic.core.data.DrillGroup
import com.khang.toeic.core.data.DrillResult
import com.khang.toeic.core.data.ListeningDrillRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.feature.listening.domain.DrillSentence
import com.khang.toeic.feature.listening.domain.WordDiff
import com.khang.toeic.feature.listening.domain.WordDiffResult
import com.khang.toeic.navigation.DictationRoute
import com.khang.toeic.navigation.DrillListRoute
import com.khang.toeic.navigation.ShadowingRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale
import javax.inject.Inject

// ---------------------------------------------------------------- list

data class DrillListUiState(
    val loading: Boolean = true,
    val mode: DrillMode = DrillMode.DICTATION,
    val part: Int? = null,
    val groups: List<DrillGroup> = emptyList(),
) {
    val visible: List<DrillGroup> get() = groups.filter { part == null || it.group.part == part }
}

@HiltViewModel
class DrillListViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    drills: ListeningDrillRepository,
) : ViewModel() {
    private val mode = savedStateHandle.toRoute<DrillListRoute>().mode
    private val part = MutableStateFlow<Int?>(null)

    val state: StateFlow<DrillListUiState> = combine(drills.observeGroups(), part) { groups, p ->
        DrillListUiState(loading = false, mode = mode, part = p, groups = groups)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DrillListUiState(mode = mode))

    fun setPart(p: Int?) {
        part.value = p
    }
}

// ---------------------------------------------------------------- shared

/** Plays one sentence with TTS at the learner's base rate × [speed]. */
class SentenceAudio @Inject constructor(
    private val player: ListeningPlayer,
    private val tts: TtsEngine,
    private val preferences: UserPreferencesRepository,
) {
    suspend fun ready(): Boolean = tts.awaitReady()

    val unavailable: Boolean get() = tts.state.value is TtsState.Unavailable

    suspend fun play(sentence: DrillSentence, speed: Float): Boolean {
        val base = preferences.userPreferences.first().ttsRate
        return player.play(AudioScript(listOf(AudioSegment.Speech(sentence.text, sentence.voice))), speed = speed, baseRate = base)
    }
}

/** Study time between actions, capped so a phone left open does not count. */
private class ActivityClock {
    private var last = System.currentTimeMillis()

    fun lap(): Long {
        val now = System.currentTimeMillis()
        val ms = (now - last).coerceIn(0, MAX_GAP_MS)
        last = now
        return ms
    }

    private companion object {
        const val MAX_GAP_MS = 120_000L
    }
}

// ---------------------------------------------------------------- dictation

data class DictationUiState(
    val loading: Boolean = true,
    val notFound: Boolean = false,
    val part: Int = 0,
    val topic: String = "",
    val sentences: List<DrillSentence> = emptyList(),
    val index: Int = 0,
    val input: String = "",
    val hint: Boolean = false,
    val speed: Float = 1f,
    val playing: Boolean = false,
    val ttsUnavailable: Boolean = false,
    /** Result of the current sentence, once checked. */
    val result: WordDiffResult? = null,
    /** Accuracy of each sentence checked in this session. */
    val scores: Map<Int, Float> = emptyMap(),
    /** Past accuracies of the current sentence, newest first. */
    val history: List<Float> = emptyList(),
    val finished: Boolean = false,
) {
    val sentence: DrillSentence? get() = sentences.getOrNull(index)
    val isLast: Boolean get() = index == sentences.lastIndex
    val averagePercent: Int get() = if (scores.isEmpty()) 0 else (scores.values.sum() / scores.size * 100).toInt()
}

@HiltViewModel
class DictationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val drills: ListeningDrillRepository,
    private val audio: SentenceAudio,
) : ViewModel() {
    private val groupId = savedStateHandle.toRoute<DictationRoute>().groupId
    private val _state = MutableStateFlow(DictationUiState())
    val state: StateFlow<DictationUiState> = _state.asStateFlow()

    private var playJob: Job? = null
    private var history: List<DrillResult> = emptyList()
    private val clock = ActivityClock()

    init {
        viewModelScope.launch {
            val lesson = drills.getLesson(groupId)
            if (lesson == null || lesson.sentences.isEmpty()) {
                _state.update { it.copy(loading = false, notFound = true) }
                return@launch
            }
            _state.update {
                it.copy(loading = false, part = lesson.group.part, topic = lesson.group.topic, sentences = lesson.sentences)
            }
            play()
        }
        viewModelScope.launch {
            drills.observeHistory(groupId, DrillMode.DICTATION).collect { list ->
                history = list
                refreshHistory()
            }
        }
    }

    private fun refreshHistory() = _state.update { s ->
        s.copy(history = history.filter { it.sentenceIndex == s.index }.map { it.accuracy }.take(HISTORY_SIZE))
    }

    fun play() {
        val sentence = _state.value.sentence ?: return
        playJob?.cancel()
        playJob = viewModelScope.launch {
            _state.update { it.copy(playing = true) }
            try {
                val ok = audio.play(sentence, _state.value.speed)
                if (!ok && audio.unavailable) _state.update { it.copy(ttsUnavailable = true) }
            } finally {
                // A newer play() may already be running: only the latest job clears the flag.
                if (playJob === coroutineContext[Job]) _state.update { it.copy(playing = false) }
            }
        }
    }

    fun stop() {
        playJob?.cancel()
    }

    fun setSpeed(speed: Float) {
        _state.update { it.copy(speed = speed) }
        play()
    }

    fun setInput(text: String) = _state.update { it.copy(input = text) }

    fun toggleHint() = _state.update { it.copy(hint = !it.hint) }

    fun check() {
        val s = _state.value
        val sentence = s.sentence ?: return
        if (s.result != null || s.input.isBlank()) return
        val result = WordDiff.diff(sentence.text, s.input)
        _state.update { it.copy(result = result, scores = it.scores + (it.index to result.accuracy)) }
        viewModelScope.launch {
            drills.saveResult(groupId, s.index, DrillMode.DICTATION, s.input.trim(), result.accuracy)
            drills.addStudyTime(clock.lap())
        }
    }

    fun retry() {
        _state.update { it.copy(result = null, input = "") }
        play()
    }

    fun next() {
        val s = _state.value
        if (s.isLast) {
            stop()
            _state.update { it.copy(finished = true) }
            return
        }
        goTo(s.index + 1)
    }

    fun previous() {
        if (_state.value.index > 0) goTo(_state.value.index - 1)
    }

    private fun goTo(index: Int) {
        _state.update { it.copy(index = index, input = "", result = null, hint = false) }
        refreshHistory()
        play()
    }

    fun restart() {
        _state.update { it.copy(finished = false, scores = emptyMap()) }
        goTo(0)
    }

    override fun onCleared() {
        playJob?.cancel()
    }

    private companion object {
        const val HISTORY_SIZE = 5
    }
}

// ---------------------------------------------------------------- shadowing

enum class ShadowPhase { IDLE, PLAYING, RECORDING, PLAYING_MINE, LISTENING }

enum class ShadowMessage { NO_MATCH, STT_FAILED, RECORD_FAILED }

data class ShadowResult(val heard: String, val diff: WordDiffResult)

data class ShadowingUiState(
    val loading: Boolean = true,
    val notFound: Boolean = false,
    val part: Int = 0,
    val topic: String = "",
    val sentences: List<DrillSentence> = emptyList(),
    val index: Int = 0,
    val speed: Float = 1f,
    val phase: ShadowPhase = ShadowPhase.IDLE,
    /** Sentence being read in "play all" / A–B loop mode (karaoke highlight). */
    val playingIndex: Int? = null,
    val loopA: Int? = null,
    val loopB: Int? = null,
    val recorded: Set<Int> = emptySet(),
    val results: Map<Int, ShadowResult> = emptyMap(),
    val message: ShadowMessage? = null,
    val errorCode: Int = 0,
    val sttAvailable: Boolean = true,
    val ttsUnavailable: Boolean = false,
) {
    val sentence: DrillSentence? get() = sentences.getOrNull(index)
    val busy: Boolean get() = phase != ShadowPhase.IDLE
    val averagePercent: Int
        get() = if (results.isEmpty()) 0 else (results.values.sumOf { it.diff.accuracy.toDouble() } / results.size * 100).toInt()
}

@HiltViewModel
class ShadowingViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val drills: ListeningDrillRepository,
    private val audio: SentenceAudio,
    private val recorder: Recorder,
    private val clips: AudioClipPlayer,
    private val speech: SpeechToText,
) : ViewModel() {
    private val groupId = savedStateHandle.toRoute<ShadowingRoute>().groupId
    private val _state = MutableStateFlow(ShadowingUiState(sttAvailable = speech.isAvailable()))
    val state: StateFlow<ShadowingUiState> = _state.asStateFlow()

    /** Live recogniser text and input level, while listening. */
    val partial: StateFlow<String> = speech.partial
    val level: StateFlow<Float> = speech.level

    private var job: Job? = null
    private val clock = ActivityClock()

    init {
        viewModelScope.launch {
            val lesson = drills.getLesson(groupId)
            if (lesson == null || lesson.sentences.isEmpty()) {
                _state.update { it.copy(loading = false, notFound = true) }
                return@launch
            }
            _state.update {
                it.copy(loading = false, part = lesson.group.part, topic = lesson.group.topic, sentences = lesson.sentences)
            }
            // Recordings from an earlier visit are still in the cache.
            val kept = lesson.sentences.indices.filter { fileFor(it).exists() }.toSet()
            _state.update { it.copy(recorded = kept) }
        }
    }

    private fun fileFor(index: Int): File = recorder.fileFor("${groupId}_$index")

    /** Stops whatever is running (speech, playback, recording, recognition). */
    fun stop() {
        job?.cancel()
        job = null
        if (recorder.isRecording) finishRecording()
        _state.update { it.copy(phase = ShadowPhase.IDLE, playingIndex = null) }
    }

    private fun launchPhase(phase: ShadowPhase, block: suspend () -> Unit) {
        stop()
        _state.update { it.copy(phase = phase, message = null) }
        job = viewModelScope.launch {
            try {
                block()
            } finally {
                // stop() or a newer phase may already own the state.
                if (job === coroutineContext[Job]) _state.update { it.copy(phase = ShadowPhase.IDLE, playingIndex = null) }
            }
        }
    }

    fun select(index: Int) {
        if (index == _state.value.index && !_state.value.busy) return
        stop()
        _state.update { it.copy(index = index, message = null) }
    }

    fun setSpeed(speed: Float) = _state.update { it.copy(speed = speed) }

    fun playSentence() {
        val s = _state.value
        val sentence = s.sentence ?: return
        launchPhase(ShadowPhase.PLAYING) { playOrFlag(sentence, s.speed) }
    }

    private suspend fun playOrFlag(sentence: DrillSentence, speed: Float): Boolean {
        val ok = audio.play(sentence, speed)
        if (!ok && audio.unavailable) _state.update { it.copy(ttsUnavailable = true) }
        return ok
    }

    /** Karaoke: reads the text (or the A–B range, looping) and highlights each sentence. */
    fun playAll() {
        val s = _state.value
        val from = s.loopA ?: 0
        val to = if (s.loopA != null) s.loopB ?: s.loopA else s.sentences.lastIndex
        val loop = s.loopA != null && s.loopB != null
        launchPhase(ShadowPhase.PLAYING) {
            do {
                for (i in from..to) {
                    _state.update { it.copy(playingIndex = i, index = i) }
                    if (!playOrFlag(_state.value.sentences[i], _state.value.speed)) return@launchPhase
                    delay(SENTENCE_GAP_MS)
                }
            } while (loop)
        }
    }

    /** Off → A = current sentence → B = current sentence (loop A..B) → off. */
    fun cycleLoop() {
        val s = _state.value
        _state.update {
            when {
                s.loopA == null -> it.copy(loopA = s.index, loopB = null)
                s.loopB == null -> it.copy(loopA = minOf(s.loopA, s.index), loopB = maxOf(s.loopA, s.index))
                else -> it.copy(loopA = null, loopB = null)
            }
        }
    }

    /** Requires RECORD_AUDIO (asked for by the screen). Tapping again stops. */
    fun toggleRecording() {
        if (_state.value.phase == ShadowPhase.RECORDING) {
            stop()
            return
        }
        stop()
        val index = _state.value.index
        if (!recorder.start(fileFor(index))) {
            _state.update { it.copy(message = ShadowMessage.RECORD_FAILED) }
            return
        }
        _state.update { it.copy(phase = ShadowPhase.RECORDING, message = null, recorded = it.recorded - index) }
        job = viewModelScope.launch {
            delay(MAX_RECORDING_MS)
            stop()
        }
    }

    private fun finishRecording() {
        val index = _state.value.index
        val file = recorder.stop()
        _state.update { it.copy(recorded = if (file != null) it.recorded + index else it.recorded - index) }
        viewModelScope.launch { drills.addStudyTime(clock.lap()) }
    }

    fun playMine() {
        val file = fileFor(_state.value.index)
        if (!file.exists()) return
        launchPhase(ShadowPhase.PLAYING_MINE) { clips.playFile(file) }
    }

    /** Original sentence, then the learner's recording. */
    fun compare() {
        val s = _state.value
        val sentence = s.sentence ?: return
        val file = fileFor(s.index)
        launchPhase(ShadowPhase.PLAYING) {
            playOrFlag(sentence, s.speed)
            delay(SENTENCE_GAP_MS)
            _state.update { it.copy(phase = ShadowPhase.PLAYING_MINE) }
            if (file.exists()) clips.playFile(file)
        }
    }

    /** Requires RECORD_AUDIO. Listens once and scores the best guess of the recogniser. */
    fun score() {
        val s = _state.value
        val sentence = s.sentence ?: return
        val index = s.index
        launchPhase(ShadowPhase.LISTENING) {
            when (val heard = speech.listen(Locale.US)) {
                is SpeechResult.Heard -> {
                    // The recogniser's n-best list: keep the guess closest to the sentence.
                    val best = heard.alternatives
                        .map { it to WordDiff.diff(sentence.text, it) }
                        .maxBy { it.second.accuracy }
                    _state.update { it.copy(results = it.results + (index to ShadowResult(best.first, best.second))) }
                    drills.saveResult(groupId, index, DrillMode.SHADOWING, best.first, best.second.accuracy)
                    drills.addStudyTime(clock.lap())
                }
                SpeechResult.NoMatch -> _state.update { it.copy(message = ShadowMessage.NO_MATCH) }
                is SpeechResult.Failed -> _state.update { it.copy(message = ShadowMessage.STT_FAILED, errorCode = heard.error) }
            }
        }
    }

    fun next() {
        val s = _state.value
        if (s.index < s.sentences.lastIndex) select(s.index + 1)
    }

    fun previous() {
        if (_state.value.index > 0) select(_state.value.index - 1)
    }

    override fun onCleared() {
        job?.cancel()
        recorder.cancel()
    }

    private companion object {
        const val SENTENCE_GAP_MS = 350L
        const val MAX_RECORDING_MS = 30_000L
    }
}
