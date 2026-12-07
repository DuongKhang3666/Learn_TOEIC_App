package com.khang.toeic.feature.test.session

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.audio.AudioScript
import com.khang.toeic.core.audio.AudioScriptBuilder
import com.khang.toeic.core.audio.AudioSegment
import com.khang.toeic.core.audio.ListeningPlayer
import com.khang.toeic.core.audio.TtsEngine
import com.khang.toeic.core.data.AttemptAnswer
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.data.QuestionRepository
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.AttemptStatus
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SessionMode
import com.khang.toeic.core.model.toAttemptKind
import com.khang.toeic.core.scoring.AttemptScorer
import com.khang.toeic.core.scoring.ScoringMethod
import com.khang.toeic.navigation.TestSessionRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import javax.inject.Inject
import kotlin.time.TimeSource

/** One screen of the session: a question group and the printed number of its first question. */
data class SessionPage(val group: QuestionGroup, val firstNumber: Int) {
    val isListening: Boolean get() = group.part <= 4
    val lastNumber: Int get() = firstNumber + group.questions.size - 1
}

data class AudioUi(
    val available: Boolean = false,
    val playing: Boolean = false,
    /** Transcript line being read, for highlighting in practice mode. */
    val activeLine: Int? = null,
    val speed: Float = 1f,
)

data class TestSessionUiState(
    val loading: Boolean = true,
    val error: String? = null,
    /** The test's title; blank for practice built from Parts/mistakes (the screen names it). */
    val title: String = "",
    val kind: AttemptKind = AttemptKind.PRACTICE,
    val partFilter: Int? = null,
    val mode: SessionMode = SessionMode.EXAM,
    val pages: List<SessionPage> = emptyList(),
    val currentPage: Int = 0,
    /** questionId → chosen option. */
    val answers: Map<String, Int> = emptyMap(),
    val flagged: Set<String> = emptySet(),
    val elapsedMs: Long = 0,
    val timeLimitMs: Long? = null,
    val audio: AudioUi = AudioUi(),
    /** Exam: index of the last listening page whose audio has finished (those are locked). */
    val listeningDoneUpTo: Int = -1,
    val listeningSkipped: Boolean = false,
    /** TTS has no usable English voice: ask the user to install voices or skip listening. */
    val ttsProblem: Boolean = false,
    /** Practice: groups whose transcript is shown. */
    val transcriptShown: Set<String> = emptySet(),
    val showTimeWarning: Boolean = false,
    val showInterruptedNotice: Boolean = false,
    /** Exam paused because a call or another app took the audio; resumes from the group start. */
    val audioPaused: Boolean = false,
    val showSubmitConfirm: Boolean = false,
    val submitting: Boolean = false,
    /** Set once the attempt is finished: the screen navigates to the result. */
    val finishedAttemptId: Long? = null,
) {
    val page: SessionPage? get() = pages.getOrNull(currentPage)
    val totalQuestions: Int get() = pages.sumOf { it.group.questions.size }
    val unansweredCount: Int get() = totalQuestions - answers.size
    val remainingMs: Long? get() = timeLimitMs?.let { (it - elapsedMs).coerceAtLeast(0) }
    val isExam: Boolean get() = mode == SessionMode.EXAM

    /** Exam rules: while listening plays, the audio drives the pages. */
    val inListeningSection: Boolean
        get() = isExam && !listeningSkipped && page?.isListening == true && currentPage > listeningDoneUpTo

    fun canNavigateTo(index: Int): Boolean {
        val target = pages.getOrNull(index) ?: return false
        if (!isExam) return true
        if (inListeningSection) return false
        return !target.isListening
    }

    fun canAnswer(pageIndex: Int, questionId: String): Boolean {
        val target = pages.getOrNull(pageIndex) ?: return false
        if (submitting || finishedAttemptId != null) return false
        if (!isExam) return questionId !in answers // practice: first choice is final
        if (!target.isListening) return true
        return !listeningSkipped && pageIndex == currentPage && pageIndex > listeningDoneUpTo
    }

    /** Practice: feedback (correct answer + explanation) is shown once answered. */
    fun isRevealed(questionId: String): Boolean = !isExam && questionId in answers
}

@HiltViewModel
class TestSessionViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val tests: TestRepository,
    private val questions: QuestionRepository,
    private val attempts: AttemptRepository,
    private val preferences: UserPreferencesRepository,
    private val tts: TtsEngine,
    private val player: ListeningPlayer,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<TestSessionRoute>()

    private val _state = MutableStateFlow(TestSessionUiState())
    val state: StateFlow<TestSessionUiState> = _state.asStateFlow()

    private var attemptId = -1L
    private var kind = AttemptKind.PRACTICE
    private var narratorAccent = Accent.US
    private var baseRate = 1f
    private var ttsAvailable = false
    private var sessionStarted = false
    private var stoppedByLifecycle = false

    private val scripts = mutableMapOf<Int, AudioScript>()
    private var audioJob: Job? = null
    private var resumeSegment = 0

    // Session clock: elapsed time survives pauses, app restarts (saved) and resumes.
    private var elapsedBase = 0L
    private var runningSince: TimeSource.Monotonic.ValueTimeMark? = null
    private var tickerJob: Job? = null
    private var warned = false
    private var lastSavedAt = 0L
    private var pageEnteredAt = 0L

    init {
        viewModelScope.launch {
            runCatching { load() }.onFailure { e ->
                _state.update { it.copy(loading = false, error = e.message ?: e.toString()) }
            }
        }
    }

    private suspend fun load() {
        val prefs = preferences.userPreferences.first()
        narratorAccent = prefs.preferredAccent
        baseRate = prefs.ttsRate

        val groups: List<QuestionGroup>
        val mode: SessionMode
        var title: String
        var timeLimitMs: Long?
        var currentIndex = 0
        var partFilter: Int? = null
        var answers = emptyMap<String, Int>()
        var flagged = emptySet<String>()
        var interrupted = false

        if (route.attemptId > 0) {
            val attempt = checkNotNull(attempts.getAttempt(route.attemptId)) { "Không tìm thấy bài làm" }
            if (attempt.status != AttemptStatus.IN_PROGRESS) {
                _state.update { it.copy(loading = false, finishedAttemptId = attempt.id) }
                return
            }
            attemptId = attempt.id
            kind = attempt.kind
            mode = attempt.mode
            groups = questions.getGroupsForQuestions(attempt.questionIds)
            val test = attempt.testId?.let { tests.getTest(it) }
            title = test?.title.orEmpty()
            partFilter = attempt.partFilter
            timeLimitMs = test?.durationSec?.takeIf { mode == SessionMode.EXAM }?.times(1000L) ?: attempt.timeLimitMs
            currentIndex = attempt.currentIndex.coerceIn(0, (groups.size - 1).coerceAtLeast(0))
            elapsedBase = attempt.elapsedMs
            interrupted = attempt.interrupted
            val saved = attempts.getAnswers(attempt.id)
            answers = saved.mapNotNull { a -> a.selectedIndex?.let { a.questionId to it } }.toMap()
            flagged = saved.filter { it.flagged }.map { it.questionId }.toSet()
        } else {
            val test = checkNotNull(route.testId?.let { tests.getTest(it) }) { "Không tìm thấy đề ${route.testId}" }
            val testKind = checkNotNull(test.type.toAttemptKind()) { "Đề ${test.id} không phải đề Listening/Reading" }
            mode = if (route.practice) SessionMode.PRACTICE else SessionMode.EXAM
            // Practising a test never counts as a placement/mock result.
            kind = if (mode == SessionMode.PRACTICE) AttemptKind.PRACTICE else testKind
            groups = questions.getGroups(test.items)
            check(groups.isNotEmpty()) { "Đề ${test.id} chưa có câu hỏi" }
            title = test.title
            timeLimitMs = test.durationSec.takeIf { mode == SessionMode.EXAM }?.times(1000L)
            attemptId = attempts.start(test.id, kind, mode, groups)
        }

        var number = 1
        val pages = groups.map { g -> SessionPage(g, number).also { number += g.questions.size } }
        val listeningDoneUpTo = if (mode == SessionMode.EXAM) currentIndex - 1 else -1
        _state.update {
            it.copy(
                loading = false,
                title = title,
                kind = kind,
                partFilter = partFilter,
                mode = mode,
                pages = pages,
                currentPage = currentIndex,
                answers = answers,
                flagged = flagged,
                elapsedMs = elapsedBase,
                timeLimitMs = timeLimitMs,
                listeningDoneUpTo = listeningDoneUpTo,
                showInterruptedNotice = interrupted,
            )
        }

        val needsTts = pages.any { it.isListening && it.group.audioRef == null }
        ttsAvailable = !needsTts || (withTimeoutOrNull(TTS_TIMEOUT_MS) { tts.awaitReady() } ?: false)
        if (!ttsAvailable) {
            _state.update { it.copy(ttsProblem = true) }
        } else {
            startSession()
        }
    }

    private fun startSession() {
        if (sessionStarted) return
        sessionStarted = true
        startClock()
        enterPage(_state.value.currentPage, autoplay = true)
    }

    // ------------------------------------------------------------------ TTS problem dialog

    /** Called when the screen returns from the TTS settings. */
    fun recheckTts() {
        if (!_state.value.ttsProblem) return
        viewModelScope.launch {
            tts.restart()
            ttsAvailable = withTimeoutOrNull(TTS_TIMEOUT_MS) { tts.awaitReady() } ?: false
            if (ttsAvailable) {
                _state.update { it.copy(ttsProblem = false) }
                startSession()
            }
        }
    }

    /** Continue without speech: exam skips the listening section, practice shows transcripts. */
    fun continueWithoutAudio() {
        val s = _state.value
        _state.update { it.copy(ttsProblem = false, listeningSkipped = it.isExam) }
        if (s.isExam && s.page?.isListening == true) {
            val firstReading = s.pages.indexOfFirst { !it.isListening }
            if (firstReading >= 0) _state.update { it.copy(currentPage = firstReading) }
        }
        startSession()
    }

    // ------------------------------------------------------------------ Navigation

    fun goTo(index: Int) {
        if (!_state.value.canNavigateTo(index) || index == _state.value.currentPage) return
        enterPage(index, autoplay = true)
        saveProgressAsync()
    }

    fun next() = goTo(_state.value.currentPage + 1)
    fun previous() = goTo(_state.value.currentPage - 1)

    private fun enterPage(index: Int, autoplay: Boolean) {
        stopAudio()
        resumeSegment = 0
        pageEnteredAt = elapsedNow()
        val script = scriptFor(index)
        _state.update {
            it.copy(currentPage = index, audio = it.audio.copy(available = !script.isEmpty, playing = false, activeLine = null))
        }
        if (autoplay && shouldAutoplay(index)) play(0)
    }

    private fun shouldAutoplay(index: Int): Boolean {
        val s = _state.value
        val page = s.pages.getOrNull(index) ?: return false
        if (!page.isListening || scriptFor(index).isEmpty) return false
        if (!ttsAvailable && page.group.audioRef == null) return false
        return if (s.isExam) !s.listeningSkipped && index > s.listeningDoneUpTo else true
    }

    // ------------------------------------------------------------------ Answers

    fun select(questionId: String, option: Int) {
        val s = _state.value
        if (!s.canAnswer(s.currentPage, questionId)) return
        val question = s.page?.group?.questions?.firstOrNull { it.id == questionId } ?: return
        _state.update { state ->
            val answers = state.answers + (questionId to option)
            // Practice: show the transcript once the whole group is answered.
            val group = state.page?.group
            val allAnswered = group != null && group.questions.all { it.id in answers }
            state.copy(
                answers = answers,
                transcriptShown = if (!state.isExam && allAnswered && group != null) {
                    state.transcriptShown + group.id
                } else {
                    state.transcriptShown
                },
            )
        }
        val timeMs = (elapsedNow() - pageEnteredAt).coerceAtLeast(0)
        viewModelScope.launch {
            attempts.saveAnswer(
                attemptId,
                AttemptAnswer(questionId, option, option == question.answer, timeMs, questionId in s.flagged),
            )
        }
    }

    fun toggleFlag(questionId: String) {
        val s = _state.value
        val flagged = if (questionId in s.flagged) s.flagged - questionId else s.flagged + questionId
        _state.update { it.copy(flagged = flagged) }
        val question = s.pages.flatMap { it.group.questions }.firstOrNull { it.id == questionId } ?: return
        val selected = s.answers[questionId]
        viewModelScope.launch {
            attempts.saveAnswer(
                attemptId,
                AttemptAnswer(questionId, selected, selected == question.answer, 0, questionId in flagged),
            )
        }
    }

    fun toggleTranscript(groupId: String) {
        _state.update {
            it.copy(transcriptShown = if (groupId in it.transcriptShown) it.transcriptShown - groupId else it.transcriptShown + groupId)
        }
    }

    // ------------------------------------------------------------------ Audio

    private fun scriptFor(index: Int): AudioScript {
        val s = _state.value
        val page = s.pages.getOrNull(index) ?: return AudioScript.EMPTY
        return scripts.getOrPut(index) {
            AudioScriptBuilder.build(page.group, s.mode, page.firstNumber, narratorAccent)
        }
    }

    /** Practice controls. Exam mode ignores them (audio plays once). */
    fun togglePlay() {
        if (_state.value.isExam) return
        if (_state.value.audio.playing) stopAudio() else play(resumeSegment)
    }

    fun replay() {
        if (_state.value.isExam) return
        play(0)
    }

    /** Practice: hear one transcript line again (TTS audio only). */
    fun playLine(lineIndex: Int) {
        if (_state.value.isExam) return
        val line = AudioScript(
            scriptFor(_state.value.currentPage).segments.filter { it is AudioSegment.Speech && it.lineIndex == lineIndex },
        )
        if (line.isEmpty) return
        audioJob?.cancel()
        _state.update { it.copy(audio = it.audio.copy(playing = true, activeLine = lineIndex)) }
        audioJob = viewModelScope.launch {
            player.play(line, 0, _state.value.audio.speed, baseRate, onSegment = { _, _ -> }, onFocusLost = {})
            _state.update { it.copy(audio = it.audio.copy(playing = false, activeLine = null)) }
        }
    }

    fun setSpeed(speed: Float) {
        if (_state.value.isExam) return
        _state.update { it.copy(audio = it.audio.copy(speed = speed)) }
        if (_state.value.audio.playing) play(resumeSegment)
    }

    private fun play(fromSegment: Int) {
        val index = _state.value.currentPage
        val script = scriptFor(index)
        if (script.isEmpty) return
        audioJob?.cancel()
        _state.update { it.copy(audio = it.audio.copy(playing = true)) }
        audioJob = viewModelScope.launch {
            var focusLost = false
            player.play(
                script,
                fromSegment,
                _state.value.audio.speed,
                baseRate,
                onSegment = { i, segment ->
                    resumeSegment = i
                    if (segment is AudioSegment.Speech && segment.lineIndex != null) {
                        _state.update { it.copy(audio = it.audio.copy(activeLine = segment.lineIndex)) }
                    }
                },
                onFocusLost = { focusLost = true },
            )
            if (focusLost) {
                onAudioFocusLost()
                return@launch
            }
            resumeSegment = 0
            _state.update { it.copy(audio = it.audio.copy(playing = false, activeLine = null)) }
            onAudioCompleted(index)
        }
    }

    private fun stopAudio() {
        audioJob?.cancel()
        audioJob = null
        if (_state.value.audio.playing) {
            _state.update { it.copy(audio = it.audio.copy(playing = false)) }
        }
    }

    /** A call, another app or unplugged headphones cut the audio. */
    private fun onAudioFocusLost() {
        _state.update { it.copy(audio = it.audio.copy(playing = false)) }
        val s = _state.value
        if (!s.isExam || s.finishedAttemptId != null || s.submitting) return
        // Exam: pause the clock like leaving the app; the group replays from its start.
        stopClock()
        _state.update { it.copy(audioPaused = true) }
        viewModelScope.launch {
            withContext(NonCancellable) { attempts.saveProgress(attemptId, s.currentPage, elapsedBase, s.inListeningSection) }
        }
        lastSavedAt = elapsedBase
    }

    fun resumeAfterAudioPause() {
        if (!_state.value.audioPaused) return
        _state.update { it.copy(audioPaused = false) }
        startClock()
        if (_state.value.inListeningSection) play(0)
    }

    /** Exam: when a listening group finishes, lock it and move on like the real test. */
    private fun onAudioCompleted(index: Int) {
        val s = _state.value
        if (!s.isExam || s.listeningSkipped || s.pages.getOrNull(index)?.isListening != true) return
        _state.update { it.copy(listeningDoneUpTo = maxOf(it.listeningDoneUpTo, index)) }
        if (index + 1 < s.pages.size) enterPage(index + 1, autoplay = true)
        saveProgressAsync()
    }

    // ------------------------------------------------------------------ Clock

    private fun elapsedNow(): Long = elapsedBase + (runningSince?.elapsedNow()?.inWholeMilliseconds ?: 0)

    private fun startClock() {
        if (runningSince != null) return
        runningSince = TimeSource.Monotonic.markNow()
        tickerJob?.cancel()
        tickerJob = viewModelScope.launch {
            while (isActive) {
                delay(TICK_MS)
                tick()
            }
        }
    }

    private fun stopClock() {
        elapsedBase = elapsedNow()
        runningSince = null
        tickerJob?.cancel()
        tickerJob = null
    }

    private fun tick() {
        val elapsed = elapsedNow()
        _state.update { it.copy(elapsedMs = elapsed) }
        val s = _state.value
        val remaining = s.remainingMs
        if (remaining != null) {
            if (remaining <= WARNING_MS && !warned) {
                warned = true
                _state.update { it.copy(showTimeWarning = true) }
            }
            if (remaining <= 0L) {
                submit()
                return
            }
        }
        if (elapsed - lastSavedAt >= SAVE_EVERY_MS) saveProgressAsync()
    }

    fun onTimeWarningShown() = _state.update { it.copy(showTimeWarning = false) }
    fun onInterruptedNoticeShown() = _state.update { it.copy(showInterruptedNotice = false) }

    // ------------------------------------------------------------------ Lifecycle

    /** App went to background: stop audio and the clock, save (spec 5.5: exam marks an interruption). */
    fun onStop() {
        if (!sessionStarted || _state.value.finishedAttemptId != null || _state.value.submitting) return
        stoppedByLifecycle = true
        val interrupted = _state.value.inListeningSection
        stopAudio()
        stopClock()
        val s = _state.value
        viewModelScope.launch {
            withContext(NonCancellable) {
                attempts.saveProgress(attemptId, s.currentPage, elapsedBase, interrupted)
            }
        }
        lastSavedAt = elapsedBase
    }

    fun onStart() {
        if (_state.value.ttsProblem) {
            recheckTts()
            return
        }
        if (!stoppedByLifecycle) return
        stoppedByLifecycle = false
        // Paused by a call: wait for the learner to tap Continue.
        if (_state.value.audioPaused) return
        startClock()
        val s = _state.value
        // Exam: the interrupted listening group is replayed from its start.
        if (s.inListeningSection) {
            _state.update { it.copy(showInterruptedNotice = true) }
            play(0)
        }
    }

    private fun saveProgressAsync() {
        if (attemptId <= 0) return
        val s = _state.value
        val elapsed = elapsedNow()
        lastSavedAt = elapsed
        viewModelScope.launch { attempts.saveProgress(attemptId, s.currentPage, elapsed, false) }
    }

    // ------------------------------------------------------------------ Submit

    fun requestSubmit() = _state.update { it.copy(showSubmitConfirm = true) }
    fun dismissSubmit() = _state.update { it.copy(showSubmitConfirm = false) }

    fun submit() {
        val s = _state.value
        if (s.submitting || s.finishedAttemptId != null || attemptId <= 0) return
        _state.update { it.copy(submitting = true, showSubmitConfirm = false) }
        stopAudio()
        stopClock()
        viewModelScope.launch {
            val scored = s.pages.filter { !(s.listeningSkipped && it.isListening) }.map { it.group }
            val method = if (kind == AttemptKind.PLACEMENT) ScoringMethod.IRT else ScoringMethod.TABLE
            val score = AttemptScorer.score(scored, _state.value.answers, method)
                .takeIf { it.listening != null || it.reading != null }
            // A scaled score only means something for real tests, not a handful of practice questions
            // or a short unit check (scored as a percentage instead); those keep the raw counts.
            attempts.finish(attemptId, elapsedBase, score, scaled = s.isExam && kind != AttemptKind.UNIT)
            _state.update { it.copy(finishedAttemptId = attemptId) }
        }
    }

    override fun onCleared() {
        audioJob?.cancel()
        tts.stop()
    }

    private companion object {
        const val TICK_MS = 1_000L
        const val SAVE_EVERY_MS = 10_000L
        const val WARNING_MS = 5 * 60_000L
        const val TTS_TIMEOUT_MS = 8_000L
    }
}
