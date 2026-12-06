package com.khang.toeic.feature.speakwrite

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.audio.AudioClipPlayer
import com.khang.toeic.core.audio.AudioScript
import com.khang.toeic.core.audio.AudioSegment
import com.khang.toeic.core.audio.ListeningPlayer
import com.khang.toeic.core.audio.Recorder
import com.khang.toeic.core.audio.TtsEngine
import com.khang.toeic.core.audio.TtsState
import com.khang.toeic.core.audio.VoiceGender
import com.khang.toeic.core.audio.VoiceSpec
import com.khang.toeic.core.data.SpeakWriteRepository
import com.khang.toeic.core.data.SwResponse
import com.khang.toeic.core.data.SwTaskItem
import com.khang.toeic.core.data.SwTestResult
import com.khang.toeic.core.data.SwTestReview
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.TestType
import com.khang.toeic.feature.listening.domain.WordDiffResult
import com.khang.toeic.feature.speakwrite.domain.SentenceCheck
import com.khang.toeic.feature.speakwrite.domain.SpeakingAnalyzer
import com.khang.toeic.feature.speakwrite.domain.Remark
import com.khang.toeic.feature.speakwrite.domain.SpeakingMetrics
import com.khang.toeic.feature.speakwrite.domain.SwCoach
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import com.khang.toeic.feature.speakwrite.domain.SwTiming
import com.khang.toeic.feature.speakwrite.domain.WritingAnalyzer
import com.khang.toeic.feature.speakwrite.domain.WritingMetrics
import com.khang.toeic.core.text.DeviceSpellChecker
import com.khang.toeic.navigation.SpeakingTaskRoute
import com.khang.toeic.navigation.SwHubRoute
import com.khang.toeic.navigation.SwReviewRoute
import com.khang.toeic.navigation.SwTestRoute
import com.khang.toeic.navigation.WritingTaskRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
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
import kotlinx.coroutines.withContext
import java.io.File
import javax.inject.Inject

/** Sample answers read by TTS, and recorded answers played back. */
class SwAudio @Inject constructor(
    private val player: ListeningPlayer,
    private val tts: TtsEngine,
    private val clips: AudioClipPlayer,
    private val preferences: UserPreferencesRepository,
) {
    val ttsUnavailable: Boolean get() = tts.state.value is TtsState.Unavailable

    suspend fun speak(text: String): Boolean {
        tts.awaitReady()
        val prefs = preferences.userPreferences.first()
        val voice = VoiceSpec(prefs.preferredAccent, VoiceGender.FEMALE)
        return player.play(AudioScript(listOf(AudioSegment.Speech(text, voice))), baseRate = prefs.ttsRate)
    }

    suspend fun playFile(path: String): Boolean = File(path).takeIf { it.exists() }?.let { clips.playFile(it) } ?: false
}

/** What is being played: the sample answer, the text to read, or a recorded answer (by response id). */
sealed interface Playing {
    data object Sample : Playing
    data class Answer(val responseId: Long) : Playing
}

/** Self-scoring state of one answer: ticked rubric criteria and the chosen score. */
data class RubricState(val checked: Set<Int> = emptySet(), val score: Int? = null)

/** Shared play/stop logic for the screens that play samples and recordings. */
private class PlaybackHelper(
    private val vm: ViewModel,
    private val audio: SwAudio,
    private val onChange: (Playing?) -> Unit,
) {
    private var job: Job? = null

    fun play(target: Playing, block: suspend () -> Unit) {
        stop()
        // Lazy, so [job] is set before the body can finish and compare against it.
        val j = vm.viewModelScope.launch(start = CoroutineStart.LAZY) {
            onChange(target)
            try {
                block()
            } finally {
                if (job === coroutineContext[Job]) onChange(null)
            }
        }
        job = j
        j.start()
    }

    fun stop() {
        job?.cancel()
        job = null
        onChange(null)
    }

    fun speak(text: String) = play(Playing.Sample) { audio.speak(text) }

    fun answer(response: SwResponse) {
        val path = response.audioPath ?: return
        play(Playing.Answer(response.id)) { audio.playFile(path) }
    }
}

// ---------------------------------------------------------------- hub

data class SwHubUiState(
    val loading: Boolean = true,
    val skill: SwSkill = SwSkill.SPEAKING,
    val tasks: List<SwTaskItem> = emptyList(),
    val tests: List<TestDefinition> = emptyList(),
    val results: List<SwTestResult> = emptyList(),
)

@HiltViewModel
class SwHubViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    repository: SpeakWriteRepository,
    tests: TestRepository,
) : ViewModel() {
    val skill = savedStateHandle.toRoute<SwHubRoute>().skill

    val state: StateFlow<SwHubUiState> = combine(
        repository.observeTaskItems(skill),
        tests.observeTestsByType(if (skill == SwSkill.SPEAKING) TestType.SPEAKING else TestType.WRITING),
        repository.observeTestResults(),
    ) { tasks, testList, results ->
        SwHubUiState(loading = false, skill = skill, tasks = tasks, tests = testList, results = results.filter { it.skill == skill })
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SwHubUiState(skill = skill))
}

// ---------------------------------------------------------------- speaking practice

data class SpeakingResult(
    val responseId: Long,
    val audioPath: String?,
    val transcript: String,
    val metrics: SpeakingMetrics,
    val diff: WordDiffResult?,
    /** Rule-based remarks (weakness #5). */
    val remarks: List<Remark> = emptyList(),
    val durationMs: Long = 0,
)

data class SpeakingTaskUiState(
    val loading: Boolean = true,
    val notFound: Boolean = false,
    val task: SwTask? = null,
    val options: CaptureOptions = CaptureOptions(),
    val sttAvailable: Boolean = true,
    val result: SpeakingResult? = null,
    val rubric: RubricState = RubricState(),
    val playing: Playing? = null,
    val history: List<SwResponse> = emptyList(),
    val ttsUnavailable: Boolean = false,
) {
    val type: SwTaskType? get() = task?.let { SwTaskType.of(it.skill, it.taskNo) }
}

@HiltViewModel
class SpeakingTaskViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: SpeakWriteRepository,
    private val recorder: Recorder,
    val runner: SpeakingRunner,
    private val audio: SwAudio,
) : ViewModel() {
    private val taskId = savedStateHandle.toRoute<SpeakingTaskRoute>().taskId
    private val _state = MutableStateFlow(SpeakingTaskUiState(sttAvailable = runner.sttAvailable))
    val state: StateFlow<SpeakingTaskUiState> = _state.asStateFlow()

    private var runJob: Job? = null
    private val playback = PlaybackHelper(this, audio) { p -> _state.update { it.copy(playing = p) } }

    init {
        if (!runner.sttAvailable) _state.update { it.copy(options = CaptureOptions(record = true, transcribe = false)) }
        viewModelScope.launch {
            val task = repository.getTask(taskId)
            _state.update { it.copy(loading = false, notFound = task == null, task = task) }
        }
        viewModelScope.launch {
            repository.observeHistory(taskId).collect { list -> _state.update { it.copy(history = list) } }
        }
    }

    fun setRecord(on: Boolean) = _state.update { s ->
        s.copy(options = s.options.copy(record = on, transcribe = s.options.transcribe || !on))
    }

    fun setTranscribe(on: Boolean) = _state.update { s ->
        s.copy(options = s.options.copy(transcribe = on && s.sttAvailable, record = s.options.record || !on))
    }

    /** Starts the timed run (the screen asks for the microphone first). */
    fun start() {
        val task = _state.value.task ?: return
        if (runJob?.isActive == true) return
        playback.stop()
        _state.update { it.copy(result = null, rubric = RubricState()) }
        val started = System.currentTimeMillis()
        runJob = viewModelScope.launch {
            val file = recorder.keptFileFor("${task.id}_$started")
            val capture = runner.run(task, file, _state.value.options)
            val readText = task.prompt.takeIf { task.taskNo <= 2 }
            val metrics = SpeakingAnalyzer.metrics(capture.transcript, capture.durationMs, readText)
            val id = withContext(NonCancellable) {
                repository.saveSpeaking(task, null, capture.audio, capture.transcript, capture.durationMs, metrics).also {
                    repository.addStudyTime(System.currentTimeMillis() - started)
                }
            }
            _state.update {
                it.copy(
                    result = SpeakingResult(
                        responseId = id,
                        audioPath = capture.audio?.absolutePath,
                        transcript = capture.transcript,
                        metrics = metrics,
                        diff = readText?.takeIf { capture.transcript.isNotBlank() }?.let { t -> SpeakingAnalyzer.readAloud(t, capture.transcript) },
                        remarks = SwCoach.reviewSpeaking(capture.transcript, capture.durationMs, task, SwTaskType.of(task.skill, task.taskNo)),
                        durationMs = capture.durationMs,
                    ),
                )
            }
            runner.markDone()
        }
    }

    fun skip() = runner.skip()

    /** Abandons the current run without saving. */
    fun cancel() {
        runJob?.cancel()
        runJob = null
        runner.reset()
    }

    fun again() {
        cancel()
        playback.stop()
        _state.update { it.copy(result = null, rubric = RubricState()) }
    }

    fun toggleCriterion(index: Int) = _state.update { s ->
        val checked = if (index in s.rubric.checked) s.rubric.checked - index else s.rubric.checked + index
        s.copy(rubric = s.rubric.copy(checked = checked))
    }

    fun setScore(score: Int) {
        val id = _state.value.result?.responseId ?: return
        _state.update { it.copy(rubric = it.rubric.copy(score = score)) }
        viewModelScope.launch { repository.setSelfScore(id, score) }
    }

    fun playSample() {
        val task = _state.value.task ?: return
        if (_state.value.playing == Playing.Sample) return playback.stop()
        playback.speak(task.sampleAnswer)
        _state.update { it.copy(ttsUnavailable = audio.ttsUnavailable) }
    }

    fun playAnswer(response: SwResponse) {
        if (_state.value.playing == Playing.Answer(response.id)) return playback.stop()
        playback.answer(response)
    }

    fun playLatest() {
        val result = _state.value.result ?: return
        _state.value.history.firstOrNull { it.id == result.responseId }?.let(::playAnswer)
    }

    override fun onCleared() {
        cancel()
        playback.stop()
    }
}

// ---------------------------------------------------------------- writing practice

data class WritingTaskUiState(
    val loading: Boolean = true,
    val notFound: Boolean = false,
    val task: SwTask? = null,
    val text: String = "",
    val totalSec: Int = 0,
    val remainingSec: Int = 0,
    val started: Boolean = false,
    val submitted: Boolean = false,
    val metrics: WritingMetrics? = null,
    /** Rule-based remarks, filled in after the spell check (weakness #5). */
    val remarks: List<Remark>? = null,
    val responseId: Long? = null,
    val rubric: RubricState = RubricState(),
    val playing: Playing? = null,
    val history: List<SwResponse> = emptyList(),
    val ttsUnavailable: Boolean = false,
) {
    val type: SwTaskType? get() = task?.let { SwTaskType.of(it.skill, it.taskNo) }
    val wordCount: Int get() = WritingAnalyzer.wordCount(text)
    val timeUp: Boolean get() = started && remainingSec <= 0

    /** Live checks for Writing Q1–5. */
    val check: SentenceCheck?
        get() = task?.takeIf { it.taskNo <= 5 && text.isNotBlank() }?.let { WritingAnalyzer.checkSentence(text, it.requiredWords) }
}

@HiltViewModel
class WritingTaskViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: SpeakWriteRepository,
    private val audio: SwAudio,
    private val spellChecker: DeviceSpellChecker,
) : ViewModel() {
    private val taskId = savedStateHandle.toRoute<WritingTaskRoute>().taskId
    private val _state = MutableStateFlow(WritingTaskUiState())
    val state: StateFlow<WritingTaskUiState> = _state.asStateFlow()

    private var timer: Job? = null
    private var startedAt = 0L
    private val playback = PlaybackHelper(this, audio) { p -> _state.update { it.copy(playing = p) } }

    init {
        viewModelScope.launch {
            val task = repository.getTask(taskId)
            val seconds = task?.let { SwTiming.practiceSeconds(it.skill, it.taskNo, it.responseSec) } ?: 0
            _state.update { it.copy(loading = false, notFound = task == null, task = task, totalSec = seconds, remainingSec = seconds) }
        }
        viewModelScope.launch {
            repository.observeHistory(taskId).collect { list -> _state.update { it.copy(history = list) } }
        }
    }

    fun setText(text: String) {
        if (_state.value.submitted) return
        _state.update { it.copy(text = text) }
        if (!_state.value.started && text.isNotBlank()) startTimer()
    }

    private fun startTimer() {
        startedAt = System.currentTimeMillis()
        _state.update { it.copy(started = true) }
        timer = viewModelScope.launch {
            val total = _state.value.totalSec
            while (true) {
                val left = total - ((System.currentTimeMillis() - startedAt) / 1000).toInt()
                _state.update { it.copy(remainingSec = left.coerceAtLeast(0)) }
                if (left <= 0) break
                delay(250)
            }
        }
    }

    fun submit() {
        val s = _state.value
        val task = s.task ?: return
        if (s.submitted || s.text.isBlank()) return
        timer?.cancel()
        val duration = if (startedAt == 0L) 0L else System.currentTimeMillis() - startedAt
        val metrics = WritingAnalyzer.metrics(s.text, task.requiredWords, isSentenceTask = task.taskNo <= 5)
        _state.update { it.copy(submitted = true, metrics = metrics, remarks = null) }
        viewModelScope.launch {
            val typos = runCatching { spellChecker.misspelled(s.text) }.getOrNull()
            val remarks = SwCoach.reviewWriting(s.text, task, SwTaskType.of(task.skill, task.taskNo), typos)
            _state.update { if (it.submitted) it.copy(remarks = remarks) else it }
        }
        viewModelScope.launch {
            val id = repository.saveWriting(task, null, s.text.trim(), duration, metrics)
            repository.addStudyTime(duration.coerceAtMost(s.totalSec * 1000L + MAX_EXTRA_MS))
            _state.update { it.copy(responseId = id) }
        }
    }

    fun again() {
        timer?.cancel()
        startedAt = 0L
        _state.update {
            it.copy(text = "", started = false, submitted = false, metrics = null, remarks = null, responseId = null, rubric = RubricState(), remainingSec = it.totalSec)
        }
    }

    fun toggleCriterion(index: Int) = _state.update { s ->
        val checked = if (index in s.rubric.checked) s.rubric.checked - index else s.rubric.checked + index
        s.copy(rubric = s.rubric.copy(checked = checked))
    }

    fun setScore(score: Int) {
        val id = _state.value.responseId ?: return
        _state.update { it.copy(rubric = it.rubric.copy(score = score)) }
        viewModelScope.launch { repository.setSelfScore(id, score) }
    }

    fun playSample() {
        val task = _state.value.task ?: return
        if (_state.value.playing == Playing.Sample) return playback.stop()
        playback.speak(task.sampleAnswer)
        _state.update { it.copy(ttsUnavailable = audio.ttsUnavailable) }
    }

    override fun onCleared() {
        playback.stop()
    }

    private companion object {
        const val MAX_EXTRA_MS = 5 * 60_000L
    }
}

// ---------------------------------------------------------------- full test

enum class SwTestStage { LOADING, NOT_FOUND, INTRO, RUNNING, FINISHED }

data class SwTestUiState(
    val stage: SwTestStage = SwTestStage.LOADING,
    val skill: SwSkill = SwSkill.SPEAKING,
    val title: String = "",
    val durationSec: Int = 0,
    val tasks: List<SwTask> = emptyList(),
    val resultId: Long? = null,
    /** Speaking: task being answered. Writing: task shown in the current section. */
    val index: Int = 0,
    val options: CaptureOptions = CaptureOptions(),
    val sttAvailable: Boolean = true,
    // Writing
    val sections: List<List<Int>> = emptyList(),
    val section: Int = 0,
    val texts: Map<String, String> = emptyMap(),
    val sectionRemainingSec: Int = 0,
) {
    val task: SwTask? get() = tasks.getOrNull(index)
    val sectionTasks: List<Int> get() = sections.getOrNull(section).orEmpty()
}

@HiltViewModel
class SwTestViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: SpeakWriteRepository,
    private val tests: TestRepository,
    private val recorder: Recorder,
    val runner: SpeakingRunner,
) : ViewModel() {
    private val testId = savedStateHandle.toRoute<SwTestRoute>().testId
    private val _state = MutableStateFlow(SwTestUiState(sttAvailable = runner.sttAvailable))
    val state: StateFlow<SwTestUiState> = _state.asStateFlow()

    private var job: Job? = null
    private var sectionSkip: kotlinx.coroutines.CompletableDeferred<Unit>? = null
    private val startedAt = System.currentTimeMillis()

    init {
        if (!runner.sttAvailable) _state.update { it.copy(options = CaptureOptions(record = true, transcribe = false)) }
        viewModelScope.launch {
            val test = tests.getTest(testId)
            val loaded = repository.getTestTasks(testId)
            if (test == null || loaded == null) {
                _state.update { it.copy(stage = SwTestStage.NOT_FOUND) }
                return@launch
            }
            val (skill, tasks) = loaded
            val sections = if (skill == SwSkill.WRITING) {
                SwTiming.writingSections(tasks.map { it.taskNo }).map { nos -> nos.map { no -> tasks.indexOfFirst { it.taskNo == no } } }
            } else {
                emptyList()
            }
            _state.update {
                it.copy(stage = SwTestStage.INTRO, skill = skill, title = test.title, durationSec = test.durationSec, tasks = tasks, sections = sections)
            }
        }
    }

    fun setRecord(on: Boolean) = _state.update { s ->
        s.copy(options = s.options.copy(record = on, transcribe = s.options.transcribe || !on))
    }

    fun setTranscribe(on: Boolean) = _state.update { s ->
        s.copy(options = s.options.copy(transcribe = on && s.sttAvailable, record = s.options.record || !on))
    }

    fun start() {
        val s = _state.value
        if (s.stage != SwTestStage.INTRO) return
        job = viewModelScope.launch {
            val resultId = repository.startTest(testId, s.skill)
            _state.update { it.copy(stage = SwTestStage.RUNNING, resultId = resultId, index = 0, section = 0) }
            if (s.skill == SwSkill.SPEAKING) runSpeaking(resultId) else runWriting(resultId)
            withContext(NonCancellable) {
                repository.finishTest(resultId)
                repository.addStudyTime(System.currentTimeMillis() - startedAt)
            }
            _state.update { it.copy(stage = SwTestStage.FINISHED) }
        }
    }

    private suspend fun runSpeaking(resultId: Long) {
        val tasks = _state.value.tasks
        for ((i, task) in tasks.withIndex()) {
            _state.update { it.copy(index = i) }
            val capture = runner.run(task, recorder.keptFileFor("test${resultId}_${task.id}"), _state.value.options)
            val metrics = SpeakingAnalyzer.metrics(capture.transcript, capture.durationMs, task.prompt.takeIf { task.taskNo <= 2 })
            withContext(NonCancellable) {
                repository.saveSpeaking(task, resultId, capture.audio, capture.transcript, capture.durationMs, metrics)
            }
            runner.markDone()
            delay(BETWEEN_TASKS_MS)
        }
    }

    private suspend fun runWriting(resultId: Long) {
        val s = _state.value
        for ((sectionIndex, members) in s.sections.withIndex()) {
            val seconds = s.tasks[members.first()].responseSec
            _state.update { it.copy(section = sectionIndex, index = members.first(), sectionRemainingSec = seconds) }
            val begin = System.currentTimeMillis()
            val skip = kotlinx.coroutines.CompletableDeferred<Unit>()
            sectionSkip = skip
            while (true) {
                val left = seconds - ((System.currentTimeMillis() - begin) / 1000).toInt()
                _state.update { it.copy(sectionRemainingSec = left.coerceAtLeast(0)) }
                if (left <= 0 || skip.isCompleted) break
                delay(250)
            }
            val duration = System.currentTimeMillis() - begin
            withContext(NonCancellable) {
                members.forEach { i ->
                    val task = s.tasks[i]
                    val text = _state.value.texts[task.id].orEmpty().trim()
                    val metrics = WritingAnalyzer.metrics(text, task.requiredWords, isSentenceTask = task.taskNo <= 5)
                    repository.saveWriting(task, resultId, text, duration / members.size, metrics)
                }
            }
        }
    }

    /** Speaking: ends the current countdown early. Writing: hands in the current section. */
    fun skip() {
        if (_state.value.skill == SwSkill.SPEAKING) runner.skip() else sectionSkip?.complete(Unit)
    }

    fun showTask(index: Int) = _state.update { if (index in it.sectionTasks) it.copy(index = index) else it }

    fun setText(taskId: String, text: String) = _state.update { it.copy(texts = it.texts + (taskId to text)) }

    /** Leaves mid-test: nothing of this sitting is kept. */
    fun abandon(onDone: () -> Unit) {
        job?.cancel()
        runner.reset()
        val id = _state.value.resultId
        viewModelScope.launch {
            if (id != null && _state.value.stage == SwTestStage.RUNNING) withContext(NonCancellable) { repository.discardTest(id) }
            onDone()
        }
    }

    override fun onCleared() {
        job?.cancel()
    }

    private companion object {
        const val BETWEEN_TASKS_MS = 1_500L
    }
}

// ---------------------------------------------------------------- review & self-scoring

data class SwReviewUiState(
    val loading: Boolean = true,
    val review: SwTestReview? = null,
    val rubrics: Map<String, Set<Int>> = emptyMap(),
    val playing: Playing? = null,
    val expanded: String? = null,
    val ttsUnavailable: Boolean = false,
)

@HiltViewModel
class SwReviewViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: SpeakWriteRepository,
    private val audio: SwAudio,
) : ViewModel() {
    private val resultId = savedStateHandle.toRoute<SwReviewRoute>().resultId
    private val _state = MutableStateFlow(SwReviewUiState())
    val state: StateFlow<SwReviewUiState> = _state.asStateFlow()

    private val playback = PlaybackHelper(this, audio) { p -> _state.update { it.copy(playing = p) } }

    init {
        viewModelScope.launch {
            repository.observeTestReview(resultId).collect { review ->
                _state.update { s ->
                    s.copy(
                        loading = false,
                        review = review,
                        // Open the first task still to score.
                        expanded = s.expanded ?: review?.items?.firstOrNull { it.second?.selfScore == null }?.first?.id,
                    )
                }
            }
        }
    }

    fun toggleExpanded(taskId: String) = _state.update { it.copy(expanded = if (it.expanded == taskId) "" else taskId) }

    fun toggleCriterion(taskId: String, index: Int) = _state.update { s ->
        val current = s.rubrics[taskId].orEmpty()
        s.copy(rubrics = s.rubrics + (taskId to if (index in current) current - index else current + index))
    }

    fun setScore(response: SwResponse, score: Int) {
        val items = _state.value.review?.items.orEmpty()
        val firstScore = response.selfScore == null
        if (firstScore) {
            // Move on to the next task still to score.
            val at = items.indexOfFirst { it.second?.id == response.id }
            val next = items.drop(at + 1).firstOrNull { it.second?.selfScore == null }?.first?.id
            if (next != null) _state.update { it.copy(expanded = next) }
        }
        viewModelScope.launch {
            repository.setSelfScore(response.id, score)
            // A re-score after the total was computed updates the total too.
            if (_state.value.review?.result?.scaledScore != null) repository.completeScoring(resultId)
        }
    }

    fun computeScore() {
        viewModelScope.launch { repository.completeScoring(resultId) }
    }

    fun playSample(task: SwTask) {
        if (_state.value.playing == Playing.Sample) return playback.stop()
        playback.speak(task.sampleAnswer)
        _state.update { it.copy(ttsUnavailable = audio.ttsUnavailable) }
    }

    fun playAnswer(response: SwResponse) {
        if (_state.value.playing == Playing.Answer(response.id)) return playback.stop()
        playback.answer(response)
    }

    override fun onCleared() {
        playback.stop()
    }
}
