package com.khang.toeic.feature.extras

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.R
import com.khang.toeic.core.data.ExtrasRepository
import com.khang.toeic.core.data.PracticeSets
import com.khang.toeic.core.data.SetScore
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.component.staggeredEnter
import com.khang.toeic.core.model.Confusable
import com.khang.toeic.core.model.ConfusableFill
import com.khang.toeic.feature.vocab.WordSpeaker
import com.khang.toeic.navigation.ConfusableRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

fun confusableSetId(id: String) = "cf:$id"

// ------------------------------------------------------------------ List

data class ConfusablesUiState(
    val loading: Boolean = true,
    val groups: List<Confusable> = emptyList(),
    val scores: Map<String, SetScore> = emptyMap(),
    val level: Int = 0,
) {
    val shown: List<Confusable> get() = if (level == 0) groups else groups.filter { it.level == level }
    val nextId: String? get() = shown.firstOrNull { scores[confusableSetId(it.id)]?.passed != true }?.id
    val passed: Int get() = shown.count { scores[confusableSetId(it.id)]?.passed == true }
}

@HiltViewModel
class ConfusablesViewModel @Inject constructor(
    extras: ExtrasRepository,
    sets: PracticeSets,
) : ViewModel() {
    private val groups = MutableStateFlow<List<Confusable>?>(null)
    private val level = MutableStateFlow(0)

    val state: StateFlow<ConfusablesUiState> = combine(groups, sets.observeScores(), level) { g, s, l ->
        ConfusablesUiState(loading = g == null, groups = g.orEmpty(), scores = s, level = l)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ConfusablesUiState())

    init {
        viewModelScope.launch { groups.value = extras.confusables() }
    }

    fun setLevel(value: Int) {
        level.value = value
    }
}

@Composable
fun ConfusablesScreen(onBack: () -> Unit, onOpen: (String) -> Unit, viewModel: ConfusablesViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.confusables_title), onBack) }) { padding ->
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
                        stringResource(R.string.confusables_sub, state.groups.size) + " · " +
                            stringResource(R.string.set_progress, state.passed, state.shown.size),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    LevelChips(state.groups.map { it.level }.distinct().sorted(), state.level, viewModel::setLevel)
                }
            }
            itemsIndexed(state.shown, key = { _, g -> g.id }) { i, g ->
                SetRow(
                    icon = R.drawable.ic_compare,
                    title = g.title,
                    subtitle = g.summary,
                    score = state.scores[confusableSetId(g.id)],
                    isNext = g.id == state.nextId,
                    onClick = { onOpen(g.id) },
                    modifier = Modifier.staggeredEnter(i),
                )
            }
        }
    }
}

@Composable
fun LevelChips(levels: List<Int>, selected: Int, onSelect: (Int) -> Unit) {
    ChipRow(
        options = listOf(0 to stringResource(R.string.filter_all)) + levels.map { it to stringResource(R.string.filter_level, it) },
        selected = selected,
        onSelect = onSelect,
    )
}

@Composable
fun Loading(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator()
    }
}

// ------------------------------------------------------------------ One group: notes, then practice

/** A fill-in turned into a 4-way (or fewer) choice between the group's words. */
data class FillQuestion(val fill: ConfusableFill, val options: List<String>) {
    val answer: Int get() = options.indexOf(fill.answer)
}

data class QuizRun(
    val index: Int = 0,
    val picked: Int? = null,
    val correct: Int = 0,
    val finished: Boolean = false,
)

data class ConfusableUiState(
    val loading: Boolean = true,
    val group: Confusable? = null,
    val nextGroupId: String? = null,
    val practicing: Boolean = false,
    val questions: List<FillQuestion> = emptyList(),
    val run: QuizRun = QuizRun(),
    val best: SetScore? = null,
)

@HiltViewModel
class ConfusableViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val extras: ExtrasRepository,
    private val sets: PracticeSets,
    private val speaker: WordSpeaker,
) : ViewModel() {
    private val id = savedStateHandle.toRoute<ConfusableRoute>().id
    private val _state = MutableStateFlow(ConfusableUiState())
    val state: StateFlow<ConfusableUiState> = _state
    private var speakJob: Job? = null

    init {
        speaker.warmUp()
        viewModelScope.launch {
            val all = extras.confusables()
            val i = all.indexOfFirst { it.id == id }
            _state.value = ConfusableUiState(
                loading = false,
                group = all.getOrNull(i),
                nextGroupId = all.getOrNull(i + 1)?.id,
            )
        }
    }

    fun speak(text: String) {
        speakJob?.cancel()
        speakJob = viewModelScope.launch { speaker.speak(text) }
    }

    fun startPractice() {
        val g = _state.value.group ?: return
        val questions = g.fills.shuffled().map { FillQuestion(it, g.words.shuffled()) }
        _state.update { it.copy(practicing = true, questions = questions, run = QuizRun()) }
    }

    fun showNotes() = _state.update { it.copy(practicing = false) }

    fun pick(option: Int) {
        val s = _state.value
        if (s.run.picked != null || s.run.finished) return
        val q = s.questions.getOrNull(s.run.index) ?: return
        val ok = option == q.answer
        _state.update { it.copy(run = it.run.copy(picked = option, correct = it.run.correct + if (ok) 1 else 0)) }
        speak(q.fill.sentence.replace(ConfusableFill.BLANK, q.fill.answer))
    }

    fun next() {
        val s = _state.value
        if (s.run.picked == null) return
        if (s.run.index + 1 < s.questions.size) {
            _state.update { it.copy(run = it.run.copy(index = it.run.index + 1, picked = null)) }
            return
        }
        val g = s.group ?: return
        _state.update { it.copy(run = it.run.copy(finished = true)) }
        viewModelScope.launch {
            val best = sets.record(confusableSetId(g.id), s.run.correct, s.questions.size)
            _state.update { it.copy(best = best) }
        }
    }

    override fun onCleared() = speaker.stop()
}

@Composable
fun ConfusableScreen(
    onBack: () -> Unit,
    onOpenGroup: (String) -> Unit,
    onOpenGrammar: (String) -> Unit,
    viewModel: ConfusableViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val group = state.group
    Scaffold(topBar = { BackTopBar(group?.title ?: stringResource(R.string.confusables_title), onBack) }) { padding ->
        if (state.loading || group == null) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        AnimatedContent(state.practicing to state.run.finished, label = "confusable") { (practicing, finished) ->
            Column(
                Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                when {
                    !practicing -> ConfusableNotes(group, viewModel::speak, viewModel::startPractice, onOpenGrammar)
                    finished -> SetResult(
                        correct = state.run.correct,
                        total = state.questions.size,
                        best = state.best,
                        onRetry = viewModel::startPractice,
                        onNext = state.nextGroupId?.let { next -> { onOpenGroup(next) } },
                        onDone = onBack,
                    )
                    else -> FillPractice(state, viewModel::pick, viewModel::next, viewModel::speak)
                }
            }
        }
    }
}

@Composable
private fun ConfusableNotes(group: Confusable, onSpeak: (String) -> Unit, onPractice: () -> Unit, onOpenGrammar: (String) -> Unit) {
    Text(group.summary, style = MaterialTheme.typography.bodyLarge)
    group.notes.forEach { note ->
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(note.word, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                    IconButton(onClick = { onSpeak(note.word) }) {
                        Icon(painterResource(R.drawable.ic_volume), stringResource(R.string.listen))
                    }
                }
                Text(note.usage, style = MaterialTheme.typography.bodyMedium)
                note.examples.forEach { ex ->
                    Row(verticalAlignment = Alignment.Top) {
                        Column(Modifier.weight(1f)) {
                            Text(highlight(ex.en, note.word), style = MaterialTheme.typography.bodyMedium)
                            Text(ex.vi, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, fontStyle = FontStyle.Italic)
                        }
                        IconButton(onClick = { onSpeak(ex.en) }) {
                            Icon(painterResource(R.drawable.ic_volume), stringResource(R.string.listen), Modifier.size(20.dp))
                        }
                    }
                }
            }
        }
    }
    Button(onClick = onPractice, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.confusable_practice) + " (${group.fills.size})")
    }
    group.grammarId?.let { gid ->
        TextButton(onClick = { onOpenGrammar(gid) }, modifier = Modifier.fillMaxWidth()) {
            Text(stringResource(R.string.confusable_grammar))
        }
    }
}

/** Bold every occurrence of [word] (any case) inside [text]. */
fun highlight(text: String, word: String) = buildAnnotatedString {
    val lower = text.lowercase()
    val w = word.lowercase()
    var i = 0
    while (i < text.length) {
        val at = if (w.isEmpty()) -1 else lower.indexOf(w, i)
        if (at < 0) {
            append(text.substring(i))
            break
        }
        append(text.substring(i, at))
        withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = androidx.compose.ui.graphics.Color.Unspecified)) {
            append(text.substring(at, at + w.length))
        }
        i = at + w.length
    }
}

@Composable
private fun FillPractice(state: ConfusableUiState, onPick: (Int) -> Unit, onNext: () -> Unit, onSpeak: (String) -> Unit) {
    val q = state.questions.getOrNull(state.run.index) ?: return
    val picked = state.run.picked
    SetProgress(state.run.index, state.questions.size)
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
        Text(
            buildAnnotatedString {
                append(q.fill.before)
                withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)) {
                    append(if (picked == null) " ____ " else q.fill.answer)
                }
                append(q.fill.after)
            },
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(16.dp),
        )
    }
    q.options.forEachIndexed { i, opt ->
        OptionButton(opt, optionState(i, picked, q.answer), enabled = picked == null, onClick = { onPick(i) })
    }
    if (picked != null) {
        FeedbackCard(picked == q.answer, listOf(q.fill.sentence.replace(ConfusableFill.BLANK, q.fill.answer), q.fill.vi))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { onSpeak(q.fill.sentence.replace(ConfusableFill.BLANK, q.fill.answer)) }) {
                Icon(painterResource(R.drawable.ic_volume), null, Modifier.size(18.dp))
                Text(" " + stringResource(R.string.listen))
            }
            Button(onClick = onNext, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.set_next_question)) }
        }
    }
}
