package com.khang.toeic.feature.extras

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.R
import com.khang.toeic.core.data.MyWordsRepository
import com.khang.toeic.core.data.PracticeSets
import com.khang.toeic.core.data.SetScore
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.component.staggeredEnter
import com.khang.toeic.core.model.VocabItem
import com.khang.toeic.feature.vocab.topicName
import com.khang.toeic.navigation.LessonsRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/** Fixed lessons built from the bundled vocabulary: vocab quiz ("vq") or sentence builder ("sb"). */
enum class LessonKind(val key: String) {
    QUIZ("vq"),
    BUILDER("sb");

    companion object {
        fun of(key: String) = entries.firstOrNull { it.key == key } ?: QUIZ
    }
}

enum class QuizMode { MIXED, MEANING, WORD, LISTEN }

data class Lesson(val kind: LessonKind, val topic: String, val level: Int, val index: Int, val words: List<VocabItem>) {
    val setId: String get() = lessonSetId(kind, topic, level, index)
}

fun lessonSetId(kind: LessonKind, topic: String, level: Int, index: Int) = "${kind.key}:$topic:$level:${index + 1}"

/** Same words in the same order every time, so a lesson's best score keeps meaning. */
object LessonCatalog {
    private val SPACE = Regex("\\s+")

    fun usableForBuilder(v: VocabItem): Boolean {
        val en = v.exampleEn ?: return false
        if (v.exampleVi.isNullOrBlank()) return false
        return en.trim().split(SPACE).size in 5..14
    }

    fun words(all: List<VocabItem>, kind: LessonKind): List<VocabItem> = all
        .filter { it.topic != MyWordsRepository.TOPIC }
        .filter { kind != LessonKind.BUILDER || usableForBuilder(it) }
        .sortedWith(compareBy<VocabItem>({ it.level }, { it.word.lowercase() }, { it.id }))

    fun lessons(all: List<VocabItem>, kind: LessonKind, topic: String, level: Int): List<Lesson> =
        PracticeSets.chunk(words(all, kind).filter { it.topic == topic && it.level == level })
            .mapIndexed { i, w -> Lesson(kind, topic, level, i, w) }

    /** Topics with their words, biggest first. */
    fun topics(all: List<VocabItem>, kind: LessonKind): List<Pair<String, Int>> =
        words(all, kind).groupingBy { it.topic }.eachCount().toList().sortedByDescending { it.second }

    fun levels(all: List<VocabItem>, kind: LessonKind, topic: String): List<Int> =
        words(all, kind).filter { it.topic == topic }.map { it.level }.distinct().sorted()
}

data class LessonsUiState(
    val loading: Boolean = true,
    val kind: LessonKind = LessonKind.QUIZ,
    val topics: List<Pair<String, Int>> = emptyList(),
    val topic: String = "",
    val levels: List<Int> = emptyList(),
    val level: Int = 0,
    val lessons: List<Lesson> = emptyList(),
    val scores: Map<String, SetScore> = emptyMap(),
    val mode: QuizMode = QuizMode.MIXED,
) {
    val nextIndex: Int? get() = PracticeSets.nextIndex(lessons.map { it.setId }, scores)
    val passed: Int get() = lessons.count { scores[it.setId]?.passed == true }
}

private data class Pick(val topic: String? = null, val level: Int? = null, val mode: QuizMode = QuizMode.MIXED)

@HiltViewModel
class LessonsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    vocab: VocabStudyRepository,
    sets: PracticeSets,
) : ViewModel() {
    private val kind = LessonKind.of(savedStateHandle.toRoute<LessonsRoute>().kind)
    private val all = MutableStateFlow<List<VocabItem>?>(null)
    private val pick = MutableStateFlow(Pick())

    val state: StateFlow<LessonsUiState> = combine(all, pick, sets.observeScores()) { words, p, scores ->
        if (words == null) return@combine LessonsUiState(kind = kind)
        val topics = LessonCatalog.topics(words, kind)
        val topic = p.topic?.takeIf { t -> topics.any { it.first == t } } ?: topics.firstOrNull()?.first.orEmpty()
        val levels = LessonCatalog.levels(words, kind, topic)
        val level = p.level?.takeIf { it in levels } ?: levels.firstOrNull() ?: 0
        LessonsUiState(
            loading = false,
            kind = kind,
            topics = topics,
            topic = topic,
            levels = levels,
            level = level,
            lessons = LessonCatalog.lessons(words, kind, topic, level),
            scores = scores,
            mode = p.mode,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), LessonsUiState(kind = kind))

    init {
        viewModelScope.launch { all.value = vocab.getAllVocab() }
    }

    fun setTopic(topic: String) {
        pick.value = pick.value.copy(topic = topic, level = null)
    }

    fun setLevel(level: Int) {
        pick.value = pick.value.copy(level = level)
    }

    fun setMode(mode: QuizMode) {
        pick.value = pick.value.copy(mode = mode)
    }
}

@Composable
fun LessonsScreen(
    onBack: () -> Unit,
    onOpenQuiz: (topic: String, level: Int, index: Int, mode: QuizMode) -> Unit,
    onOpenBuilder: (topic: String, level: Int, index: Int) -> Unit,
    viewModel: LessonsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val quiz = state.kind == LessonKind.QUIZ
    Scaffold(topBar = { BackTopBar(stringResource(if (quiz) R.string.vocab_quiz_title else R.string.builder_title), onBack) }) { padding ->
        if (state.loading) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        LazyColumn(
            Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        stringResource(if (quiz) R.string.vocab_quiz_sub else R.string.builder_sub) + " · " + stringResource(R.string.set_pass_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    ChipRow(state.topics.map { it.first to topicName(it.first) }, state.topic, viewModel::setTopic)
                    if (state.levels.size > 1) {
                        ChipRow(state.levels.map { it to stringResource(R.string.filter_level, it) }, state.level, viewModel::setLevel)
                    }
                    if (quiz) {
                        ChipRow(
                            listOf(
                                QuizMode.MIXED to stringResource(R.string.quiz_mode_mixed),
                                QuizMode.MEANING to stringResource(R.string.quiz_mode_meaning),
                                QuizMode.WORD to stringResource(R.string.quiz_mode_word),
                                QuizMode.LISTEN to stringResource(R.string.quiz_mode_listen),
                            ),
                            state.mode,
                            viewModel::setMode,
                        )
                    }
                    Text(
                        stringResource(R.string.set_progress, state.passed, state.lessons.size),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
            itemsIndexed(state.lessons, key = { _, l -> l.setId }) { i, lesson ->
                SetRow(
                    icon = if (quiz) R.drawable.ic_quiz else R.drawable.ic_puzzle,
                    title = stringResource(R.string.set_lesson, i + 1),
                    subtitle = stringResource(R.string.quiz_words_range, lesson.words.first().word, lesson.words.last().word),
                    score = state.scores[lesson.setId],
                    isNext = i == state.nextIndex,
                    onClick = {
                        if (quiz) onOpenQuiz(lesson.topic, lesson.level, i, state.mode) else onOpenBuilder(lesson.topic, lesson.level, i)
                    },
                    modifier = Modifier.staggeredEnter(i),
                )
            }
        }
    }
}
