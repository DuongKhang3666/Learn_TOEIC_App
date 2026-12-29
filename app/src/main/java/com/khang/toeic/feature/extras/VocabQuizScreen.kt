package com.khang.toeic.feature.extras

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.R
import com.khang.toeic.core.data.PracticeSets
import com.khang.toeic.core.data.SetScore
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.theme.IpaTextStyle
import com.khang.toeic.core.model.VocabItem
import com.khang.toeic.feature.vocab.WordSpeaker
import com.khang.toeic.navigation.VocabQuizRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class QuizType { MEANING, WORD, LISTEN }

data class VocabQuestion(val word: VocabItem, val type: QuizType, val options: List<VocabItem>) {
    val answer: Int get() = options.indexOfFirst { it.id == word.id }
}

data class VocabQuizUiState(
    val loading: Boolean = true,
    val questions: List<VocabQuestion> = emptyList(),
    val run: QuizRun = QuizRun(),
    val best: SetScore? = null,
    val hasNext: Boolean = false,
) {
    val current: VocabQuestion? get() = questions.getOrNull(run.index)
}

/** Builds the questions of one lesson; distractors come from the same topic when it has enough words. */
object VocabQuizBuilder {
    fun build(lesson: List<VocabItem>, pool: List<VocabItem>, mode: QuizMode, random: kotlin.random.Random = kotlin.random.Random): List<VocabQuestion> =
        lesson.shuffled(random).map { w ->
            val type = when (mode) {
                QuizMode.MEANING -> QuizType.MEANING
                QuizMode.WORD -> QuizType.WORD
                QuizMode.LISTEN -> QuizType.LISTEN
                QuizMode.MIXED -> QuizType.entries.random(random)
            }
            val others = pool.asSequence()
                .filter { it.id != w.id && it.word.lowercase() != w.word.lowercase() && it.meaningVi != w.meaningVi }
                .distinctBy { if (type == QuizType.MEANING) it.meaningVi else it.word.lowercase() }
                .toList()
                .shuffled(random)
                .take(3)
            VocabQuestion(w, type, (others + w).shuffled(random))
        }
}

@HiltViewModel
class VocabQuizViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val vocab: VocabStudyRepository,
    private val sets: PracticeSets,
    private val speaker: WordSpeaker,
) : ViewModel() {
    val route = savedStateHandle.toRoute<VocabQuizRoute>()
    private val mode = runCatching { QuizMode.valueOf(route.mode) }.getOrDefault(QuizMode.MIXED)
    private val _state = MutableStateFlow(VocabQuizUiState())
    val state: StateFlow<VocabQuizUiState> = _state
    private var speakJob: Job? = null
    private val setId = lessonSetId(LessonKind.QUIZ, route.topic, route.level, route.index)

    init {
        speaker.warmUp()
        viewModelScope.launch { start() }
    }

    private suspend fun start() {
        val all = vocab.getAllVocab()
        val lessons = LessonCatalog.lessons(all, LessonKind.QUIZ, route.topic, route.level)
        val lesson = lessons.getOrNull(route.index)?.words.orEmpty()
        val topicWords = LessonCatalog.words(all, LessonKind.QUIZ).filter { it.topic == route.topic }
        val pool = if (topicWords.size >= 8) topicWords else LessonCatalog.words(all, LessonKind.QUIZ)
        _state.value = VocabQuizUiState(
            loading = false,
            questions = VocabQuizBuilder.build(lesson, pool, mode),
            hasNext = route.index + 1 < lessons.size,
        )
        autoPlay()
    }

    private fun autoPlay() {
        val q = _state.value.current ?: return
        if (q.type != QuizType.WORD) speak(q.word.word)
    }

    fun retry() {
        viewModelScope.launch { start() }
    }

    fun speak(text: String) {
        speakJob?.cancel()
        speakJob = viewModelScope.launch { speaker.speak(text) }
    }

    fun pick(option: Int) {
        val s = _state.value
        val q = s.current ?: return
        if (s.run.picked != null) return
        _state.update { it.copy(run = it.run.copy(picked = option, correct = it.run.correct + if (option == q.answer) 1 else 0)) }
        if (q.type == QuizType.WORD) speak(q.word.word)
    }

    fun next() {
        val s = _state.value
        if (s.run.picked == null) return
        if (s.run.index + 1 < s.questions.size) {
            _state.update { it.copy(run = it.run.copy(index = it.run.index + 1, picked = null)) }
            autoPlay()
            return
        }
        _state.update { it.copy(run = it.run.copy(finished = true)) }
        viewModelScope.launch {
            val best = sets.record(setId, s.run.correct, s.questions.size)
            _state.update { it.copy(best = best) }
        }
    }

    override fun onCleared() = speaker.stop()
}

@Composable
fun VocabQuizScreen(
    onBack: () -> Unit,
    onNextLesson: () -> Unit,
    viewModel: VocabQuizViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.vocab_quiz_title) + " · " + stringResource(R.string.set_lesson, viewModel.route.index + 1), onBack) }) { padding ->
        if (state.loading) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        AnimatedContent(state.run.finished, label = "quiz") { finished ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (finished) {
                    SetResult(
                        correct = state.run.correct,
                        total = state.questions.size,
                        best = state.best,
                        onRetry = viewModel::retry,
                        onNext = if (state.hasNext) onNextLesson else null,
                        onDone = onBack,
                    )
                } else {
                    QuizQuestion(state, viewModel::pick, viewModel::next, viewModel::speak)
                }
            }
        }
    }
}

@Composable
private fun QuizQuestion(state: VocabQuizUiState, onPick: (Int) -> Unit, onNext: () -> Unit, onSpeak: (String) -> Unit) {
    val q = state.current ?: return
    val picked = state.run.picked
    SetProgress(state.run.index, state.questions.size)
    Text(
        stringResource(
            when (q.type) {
                QuizType.MEANING -> R.string.quiz_prompt_meaning
                QuizType.WORD -> R.string.quiz_prompt_word
                QuizType.LISTEN -> R.string.quiz_prompt_listen
            },
        ),
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
        Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
            when (q.type) {
                QuizType.MEANING -> {
                    Text(q.word.word, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)
                    q.word.ipaUs?.let { Text(it, style = IpaTextStyle, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    Text(q.word.pos, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                QuizType.WORD -> Text(q.word.meaningVi, style = MaterialTheme.typography.titleLarge)
                QuizType.LISTEN -> FilledTonalIconButton(onClick = { onSpeak(q.word.word) }, modifier = Modifier.size(64.dp)) {
                    Icon(painterResource(R.drawable.ic_volume), stringResource(R.string.listen), Modifier.size(32.dp))
                }
            }
        }
    }
    q.options.forEachIndexed { i, opt ->
        OptionButton(
            text = if (q.type == QuizType.MEANING) opt.meaningVi else opt.word,
            state = optionState(i, picked, q.answer),
            enabled = picked == null,
            onClick = { onPick(i) },
        )
    }
    if (picked != null) {
        val w = q.word
        FeedbackCard(
            picked == q.answer,
            listOf("${w.word} ${w.ipaUs.orEmpty()} (${w.pos}): ${w.meaningVi}", w.exampleEn.orEmpty(), w.exampleVi.orEmpty()),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { onSpeak(w.exampleEn ?: w.word) }) {
                Icon(painterResource(R.drawable.ic_volume), null, Modifier.size(18.dp))
                Text(" " + stringResource(R.string.listen))
            }
            Button(onClick = onNext, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.set_next_question)) }
        }
    }
}
