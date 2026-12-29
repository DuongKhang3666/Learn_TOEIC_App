package com.khang.toeic.feature.extras

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
import com.khang.toeic.feature.vocab.WordSpeaker
import com.khang.toeic.navigation.BuilderRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/** One sentence to rebuild: the English words in a shuffled order, plus its Vietnamese meaning. */
data class BuilderItem(val en: String, val vi: String, val tiles: List<String>) {
    companion object {
        private val SPACE = Regex("\\s+")

        fun words(en: String): List<String> = en.trim().split(SPACE)

        fun of(en: String, vi: String, random: kotlin.random.Random = kotlin.random.Random): BuilderItem {
            val words = words(en)
            var tiles = words.shuffled(random)
            var tries = 0
            while (tiles == words && words.distinct().size > 1 && tries++ < 10) tiles = words.shuffled(random)
            return BuilderItem(en.trim(), vi, tiles)
        }

        /** Same words in the same order (tiles with equal text are interchangeable). */
        fun matches(en: String, placed: List<String>): Boolean = words(en) == placed
    }
}

data class BuilderUiState(
    val loading: Boolean = true,
    val items: List<BuilderItem> = emptyList(),
    val index: Int = 0,
    /** Indexes into the current item's tiles, in the order the learner tapped them. */
    val placed: List<Int> = emptyList(),
    val checked: Boolean = false,
    val right: Boolean = false,
    val correct: Int = 0,
    val finished: Boolean = false,
    val best: SetScore? = null,
    val hasNext: Boolean = false,
) {
    val current: BuilderItem? get() = items.getOrNull(index)
}

@HiltViewModel
class BuilderViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val vocab: VocabStudyRepository,
    private val sets: PracticeSets,
    private val speaker: WordSpeaker,
) : ViewModel() {
    val route = savedStateHandle.toRoute<BuilderRoute>()
    private val setId = lessonSetId(LessonKind.BUILDER, route.topic, route.level, route.index)
    private val _state = MutableStateFlow(BuilderUiState())
    val state: StateFlow<BuilderUiState> = _state
    private var speakJob: Job? = null

    init {
        speaker.warmUp()
        viewModelScope.launch { start() }
    }

    private suspend fun start() {
        val lessons = LessonCatalog.lessons(vocab.getAllVocab(), LessonKind.BUILDER, route.topic, route.level)
        val words = lessons.getOrNull(route.index)?.words.orEmpty()
        _state.value = BuilderUiState(
            loading = false,
            items = words.shuffled().map { BuilderItem.of(it.exampleEn.orEmpty(), it.exampleVi.orEmpty()) },
            hasNext = route.index + 1 < lessons.size,
        )
    }

    fun retry() {
        viewModelScope.launch { start() }
    }

    fun place(tile: Int) {
        if (_state.value.checked || tile in _state.value.placed) return
        _state.update { it.copy(placed = it.placed + tile) }
    }

    fun unplace(tile: Int) {
        if (_state.value.checked) return
        _state.update { it.copy(placed = it.placed - tile) }
    }

    fun clear() {
        if (_state.value.checked) return
        _state.update { it.copy(placed = emptyList()) }
    }

    fun check() {
        val s = _state.value
        val item = s.current ?: return
        if (s.checked || s.placed.size != item.tiles.size) return
        val ok = BuilderItem.matches(item.en, s.placed.map { item.tiles[it] })
        _state.update { it.copy(checked = true, right = ok, correct = it.correct + if (ok) 1 else 0) }
        speak(item.en)
    }

    fun speak(text: String) {
        speakJob?.cancel()
        speakJob = viewModelScope.launch { speaker.speak(text) }
    }

    fun next() {
        val s = _state.value
        if (!s.checked) return
        if (s.index + 1 < s.items.size) {
            _state.update { it.copy(index = it.index + 1, placed = emptyList(), checked = false, right = false) }
            return
        }
        _state.update { it.copy(finished = true) }
        viewModelScope.launch {
            val best = sets.record(setId, s.correct, s.items.size)
            _state.update { it.copy(best = best) }
        }
    }

    override fun onCleared() = speaker.stop()
}

@Composable
fun BuilderScreen(onBack: () -> Unit, onNextLesson: () -> Unit, viewModel: BuilderViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.builder_title) + " · " + stringResource(R.string.set_lesson, viewModel.route.index + 1), onBack) }) { padding ->
        if (state.loading) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        AnimatedContent(state.finished, label = "builder") { finished ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                if (finished) {
                    SetResult(
                        correct = state.correct,
                        total = state.items.size,
                        best = state.best,
                        onRetry = viewModel::retry,
                        onNext = if (state.hasNext) onNextLesson else null,
                        onDone = onBack,
                    )
                } else {
                    BuilderQuestion(state, viewModel)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BuilderQuestion(state: BuilderUiState, viewModel: BuilderViewModel) {
    val item = state.current ?: return
    SetProgress(state.index, state.items.size)
    Text(stringResource(R.string.builder_prompt), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    Text(item.vi, style = MaterialTheme.typography.titleMedium)
    // Answer area: the tiles placed so far; tap one to send it back.
    val answerBorder = when {
        !state.checked -> MaterialTheme.colorScheme.outlineVariant
        state.right -> AnswerColors.Correct
        else -> AnswerColors.Wrong
    }
    Card(
        Modifier.fillMaxWidth().defaultMinSize(minHeight = 72.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        border = BorderStroke(if (state.checked) 2.dp else 1.dp, answerBorder),
    ) {
        FlowRow(Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            state.placed.forEach { i -> Tile(item.tiles[i], enabled = !state.checked) { viewModel.unplace(i) } }
        }
    }
    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item.tiles.forEachIndexed { i, t ->
            val used = i in state.placed
            Tile(t, enabled = !used && !state.checked, modifier = Modifier.alpha(if (used) 0.3f else 1f)) { viewModel.place(i) }
        }
    }
    if (!state.checked) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            TextButton(onClick = viewModel::clear, enabled = state.placed.isNotEmpty()) { Text(stringResource(R.string.builder_clear)) }
            Button(
                onClick = viewModel::check,
                enabled = state.placed.size == item.tiles.size,
                modifier = Modifier.weight(1f),
            ) { Text(stringResource(R.string.set_check)) }
        }
    } else {
        FeedbackCard(state.right, listOf(stringResource(R.string.builder_answer) + ": " + item.en))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { viewModel.speak(item.en) }) {
                Icon(painterResource(R.drawable.ic_volume), null, Modifier.size(18.dp))
                Text(" " + stringResource(R.string.listen))
            }
            Button(onClick = viewModel::next, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.set_next_question)) }
        }
    }
}

@Composable
private fun Tile(text: String, enabled: Boolean, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        modifier = modifier,
    ) {
        Text(text, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
    }
}
