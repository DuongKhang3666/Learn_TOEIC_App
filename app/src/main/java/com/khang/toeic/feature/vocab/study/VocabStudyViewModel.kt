package com.khang.toeic.feature.vocab.study

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.StudyWord
import com.khang.toeic.core.data.UndoToken
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.CardState
import com.khang.toeic.core.model.VocabItem
import com.khang.toeic.core.srs.Rating
import com.khang.toeic.feature.vocab.WordSpeaker
import com.khang.toeic.navigation.VocabStudyRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.Clock
import javax.inject.Inject
import kotlin.random.Random

data class StudyCard(
    val word: StudyWord,
    val exercise: Exercise,
    /** MEANING: Vietnamese meanings; FILL: words. The right one is at [answerIndex]. */
    val options: List<String> = emptyList(),
    val answerIndex: Int = -1,
    val cloze: String? = null,
) {
    val isNew: Boolean get() = word.card == null || word.card.state == CardState.NEW
}

data class VocabStudyUiState(
    val loading: Boolean = true,
    val kind: StudyKind = StudyKind.REVIEW,
    val current: StudyCard? = null,
    /** Flip card turned over, or quiz answered. */
    val revealed: Boolean = false,
    val chosenIndex: Int? = null,
    val typed: String = "",
    val correct: Boolean? = null,
    /** Time until due for each rating (flip cards). */
    val intervals: Map<Rating, Long> = emptyMap(),
    val doneCount: Int = 0,
    val correctCount: Int = 0,
    val remaining: Int = 0,
    val finished: Boolean = false,
    val empty: Boolean = false,
    val elapsedMs: Long = 0,
    /** The last rating can be taken back (wrong button, misread card). */
    val canUndo: Boolean = false,
)

@HiltViewModel
class VocabStudyViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: VocabStudyRepository,
    private val preferences: UserPreferencesRepository,
    private val speaker: WordSpeaker,
    private val clock: Clock,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<VocabStudyRoute>()
    private val random = Random.Default
    private val queue = ArrayDeque<StudyWord>()
    private var pool: List<VocabItem> = emptyList()
    private var shown = 0
    private var startedAt = 0L
    private var lastMark = 0L
    private var speakJob: Job? = null

    /** The last rated card, to put it back on Undo. */
    private class LastRating(val word: StudyWord, val token: UndoToken, val requeued: Boolean, val counted: Boolean)
    private var last: LastRating? = null

    private val _state = MutableStateFlow(VocabStudyUiState(kind = route.kind))
    val state: StateFlow<VocabStudyUiState> = _state.asStateFlow()

    init {
        speaker.warmUp()
        viewModelScope.launch {
            val prefs = preferences.userPreferences.first()
            val words = when (route.kind) {
                StudyKind.REVIEW -> repository.getDue((prefs.maxReviewsPerDay - repository.reviewsToday()).coerceAtLeast(0))
                StudyKind.NEW -> repository.getNew(repository.observeSummary(prefs.newCardsPerDay).first().newAvailable)
            }
            pool = repository.getAllVocab()
            queue.addAll(words)
            startedAt = clock.millis()
            lastMark = startedAt
            if (words.isEmpty()) _state.update { it.copy(loading = false, empty = true) } else showNext()
        }
    }

    private fun showNext() {
        val next = queue.removeFirstOrNull()
        if (next == null) {
            finish()
            return
        }
        val isNew = next.card == null || next.card.state == CardState.NEW
        val exercise = StudyExercises.exerciseFor(route.mode, isNew, shown++, speaker.isAvailable, next.vocab)
        val card = buildCard(next, exercise)
        _state.update {
            it.copy(
                loading = false,
                current = card,
                revealed = false,
                chosenIndex = null,
                typed = "",
                correct = null,
                intervals = if (exercise == Exercise.FLIP) intervalsFor(next) else emptyMap(),
                remaining = queue.size + 1,
            )
        }
        if (exercise == Exercise.LISTEN) speak(next.vocab.word)
    }

    private fun buildCard(word: StudyWord, exercise: Exercise): StudyCard = when (exercise) {
        Exercise.MEANING -> options(word, exercise) { it.meaningVi }
        Exercise.FILL -> options(word, exercise) { it.word }.copy(cloze = StudyExercises.cloze(word.vocab))
        else -> StudyCard(word, exercise)
    }

    private fun options(word: StudyWord, exercise: Exercise, key: (VocabItem) -> String): StudyCard {
        val all = (StudyExercises.distractors(word.vocab, pool, random, key) + word.vocab).shuffled(random)
        return StudyCard(word, exercise, all.map(key), all.indexOfFirst { it.id == word.vocab.id })
    }

    private fun intervalsFor(word: StudyWord): Map<Rating, Long> = repository.preview(word.card)

    fun reveal() {
        _state.update { it.copy(revealed = true) }
        _state.value.current?.let { if (it.exercise == Exercise.FLIP) speak(it.word.vocab.word) }
    }

    /** Flip card: the user's own rating. */
    fun rate(rating: Rating) {
        val card = _state.value.current ?: return
        viewModelScope.launch {
            record(card.word, rating)
            showNext()
        }
    }

    fun choose(index: Int) {
        val s = _state.value
        val card = s.current ?: return
        if (s.revealed) return
        answer(card, index == card.answerIndex) { it.copy(chosenIndex = index) }
    }

    fun onTyped(text: String) = _state.update { if (it.revealed) it else it.copy(typed = text) }

    fun checkTyped() {
        val s = _state.value
        val card = s.current ?: return
        if (s.revealed || s.typed.isBlank()) return
        answer(card, StudyExercises.matches(s.typed, card.word.vocab.word)) { it }
    }

    /** Quiz exercises: right = Good, wrong = Again (spec 5.5). */
    private fun answer(card: StudyCard, right: Boolean, extra: (VocabStudyUiState) -> VocabStudyUiState) {
        _state.update { extra(it).copy(revealed = true, correct = right) }
        if (card.exercise != Exercise.LISTEN) speak(card.word.vocab.word)
        viewModelScope.launch { record(card.word, if (right) Rating.GOOD else Rating.AGAIN) }
    }

    fun next() {
        if (_state.value.revealed) showNext()
    }

    private suspend fun record(word: StudyWord, rating: Rating) {
        val result = repository.rate(word.vocab.id, rating)
        val updated = result.card
        saveStudyTime()
        // Cards still in a short learning step come back later in this session.
        var requeued = false
        if (updated.state == CardState.LEARNING || updated.state == CardState.RELEARNING) {
            if (updated.dueAt - clock.millis() <= REQUEUE_WINDOW_MS) {
                queue.addLast(word.copy(card = updated))
                requeued = true
            }
        }
        val right = rating != Rating.AGAIN
        last = LastRating(word, result.undo, requeued, right)
        _state.update {
            it.copy(
                doneCount = it.doneCount + 1,
                correctCount = it.correctCount + if (right) 1 else 0,
                canUndo = true,
            )
        }
    }

    /** Takes back the last rating and shows that card again. */
    fun undo() {
        val l = last ?: return
        last = null
        viewModelScope.launch {
            repository.undo(l.token)
            if (l.requeued) queue.removeLastOrNull()
            // The card on screen (if any) goes back to the front of the queue.
            _state.value.current?.takeIf { it.word.vocab.id != l.word.vocab.id }?.let { queue.addFirst(it.word) }
            queue.addFirst(l.word)
            shown = (shown - 1).coerceAtLeast(0)
            _state.update {
                it.copy(
                    finished = false,
                    doneCount = (it.doneCount - 1).coerceAtLeast(0),
                    correctCount = (it.correctCount - if (l.counted) 1 else 0).coerceAtLeast(0),
                    canUndo = false,
                )
            }
            showNext()
        }
    }

    fun speak(text: String, slow: Boolean = false) {
        speakJob?.cancel()
        speakJob = viewModelScope.launch { speaker.speak(text, slow) }
    }

    private fun finish() {
        _state.update { it.copy(finished = true, current = null, remaining = 0, elapsedMs = clock.millis() - startedAt) }
    }

    /** Study time is saved card by card (capped, so a phone left open does not count). */
    private suspend fun saveStudyTime() {
        val now = clock.millis()
        val delta = (now - lastMark).coerceIn(0, MAX_CARD_TIME_MS)
        lastMark = now
        repository.addStudyTime(delta)
    }

    override fun onCleared() = speaker.stop()

    private companion object {
        const val REQUEUE_WINDOW_MS = 30 * 60_000L
        const val MAX_CARD_TIME_MS = 3 * 60_000L
    }
}
