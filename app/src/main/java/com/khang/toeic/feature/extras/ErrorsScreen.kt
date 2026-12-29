package com.khang.toeic.feature.extras

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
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
import com.khang.toeic.core.designsystem.component.shakeWhen
import com.khang.toeic.core.designsystem.component.staggeredEnter
import com.khang.toeic.core.model.ErrorSentence
import com.khang.toeic.feature.vocab.WordSpeaker
import com.khang.toeic.navigation.ErrorSetRoute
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

fun errorSetId(topic: String) = "er:$topic"

data class ErrorTopic(val id: String, val name: String, val grammarId: String, val count: Int)

// ------------------------------------------------------------------ Topics

data class ErrorsUiState(
    val loading: Boolean = true,
    val topics: List<ErrorTopic> = emptyList(),
    val total: Int = 0,
    val scores: Map<String, SetScore> = emptyMap(),
) {
    val nextId: String? get() = topics.firstOrNull { scores[errorSetId(it.id)]?.passed != true }?.id
    val passed: Int get() = topics.count { scores[errorSetId(it.id)]?.passed == true }
}

@HiltViewModel
class ErrorsViewModel @Inject constructor(extras: ExtrasRepository, sets: PracticeSets) : ViewModel() {
    private val items = MutableStateFlow<List<ErrorSentence>?>(null)

    val state: StateFlow<ErrorsUiState> = combine(items, sets.observeScores()) { list, scores ->
        val topics = list.orEmpty().groupBy { it.topic }.map { (id, l) -> ErrorTopic(id, l.first().topicName, l.first().grammarId, l.size) }
        ErrorsUiState(loading = list == null, topics = topics, total = list?.size ?: 0, scores = scores)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ErrorsUiState())

    init {
        viewModelScope.launch { items.value = extras.errors() }
    }
}

@Composable
fun ErrorsScreen(onBack: () -> Unit, onOpen: (String) -> Unit, viewModel: ErrorsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.errors_title), onBack) }) { padding ->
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
                Text(
                    stringResource(R.string.errors_sub, state.total) + " · " + stringResource(R.string.set_progress, state.passed, state.topics.size),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            itemsIndexed(state.topics, key = { _, t -> t.id }) { i, t ->
                SetRow(
                    icon = R.drawable.ic_spellcheck,
                    title = t.name,
                    subtitle = stringResource(R.string.errors_topic_count, t.count),
                    score = state.scores[errorSetId(t.id)],
                    isNext = t.id == state.nextId,
                    onClick = { onOpen(t.id) },
                    modifier = Modifier.staggeredEnter(i),
                )
            }
        }
    }
}

// ------------------------------------------------------------------ One topic

data class ErrorSetUiState(
    val loading: Boolean = true,
    val topic: ErrorTopic? = null,
    val nextTopic: String? = null,
    val items: List<ErrorSentence> = emptyList(),
    val index: Int = 0,
    /** Token the learner tapped; null until they answer. */
    val tapped: Int? = null,
    val correct: Int = 0,
    val finished: Boolean = false,
    val best: SetScore? = null,
) {
    val current: ErrorSentence? get() = items.getOrNull(index)
    val answeredRight: Boolean get() = tapped != null && current?.wrong?.contains(tapped) == true
}

@HiltViewModel
class ErrorSetViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val extras: ExtrasRepository,
    private val sets: PracticeSets,
    private val speaker: WordSpeaker,
) : ViewModel() {
    private val topicId = savedStateHandle.toRoute<ErrorSetRoute>().topic
    private val _state = MutableStateFlow(ErrorSetUiState())
    val state: StateFlow<ErrorSetUiState> = _state
    private var speakJob: Job? = null

    init {
        speaker.warmUp()
        viewModelScope.launch { start() }
    }

    private suspend fun start() {
        val all = extras.errors()
        val order = all.map { it.topic }.distinct()
        val items = all.filter { it.topic == topicId }
        val first = items.firstOrNull()
        _state.value = ErrorSetUiState(
            loading = false,
            topic = first?.let { ErrorTopic(topicId, it.topicName, it.grammarId, items.size) },
            nextTopic = order.getOrNull(order.indexOf(topicId) + 1),
            items = items.shuffled(),
        )
    }

    fun retry() {
        viewModelScope.launch { start() }
    }

    fun tap(token: Int) {
        val s = _state.value
        if (s.tapped != null || s.finished) return
        val item = s.current ?: return
        val ok = token in item.wrong
        _state.update { it.copy(tapped = token, correct = it.correct + if (ok) 1 else 0) }
        speak(item.correct)
    }

    fun speak(text: String) {
        speakJob?.cancel()
        speakJob = viewModelScope.launch { speaker.speak(text) }
    }

    fun next() {
        val s = _state.value
        if (s.tapped == null) return
        if (s.index + 1 < s.items.size) {
            _state.update { it.copy(index = it.index + 1, tapped = null) }
            return
        }
        _state.update { it.copy(finished = true) }
        viewModelScope.launch {
            val best = sets.record(errorSetId(topicId), s.correct, s.items.size)
            _state.update { it.copy(best = best) }
        }
    }

    override fun onCleared() = speaker.stop()
}

@Composable
fun ErrorSetScreen(
    onBack: () -> Unit,
    onOpenTopic: (String) -> Unit,
    onOpenGrammar: (String) -> Unit,
    viewModel: ErrorSetViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(state.topic?.name ?: stringResource(R.string.errors_title), onBack) }) { padding ->
        if (state.loading) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        AnimatedContent(state.finished, label = "errors") { finished ->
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
                        onNext = state.nextTopic?.let { next -> { onOpenTopic(next) } },
                        onDone = onBack,
                    )
                    state.topic?.let { t ->
                        TextButton(onClick = { onOpenGrammar(t.grammarId) }, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.confusable_grammar))
                        }
                    }
                } else {
                    ErrorQuestion(state, viewModel::tap, viewModel::next, viewModel::speak)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ErrorQuestion(state: ErrorSetUiState, onTap: (Int) -> Unit, onNext: () -> Unit, onSpeak: (String) -> Unit) {
    val item = state.current ?: return
    val tapped = state.tapped
    SetProgress(state.index, state.items.size)
    Text(stringResource(R.string.errors_hint), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item.tokens.forEachIndexed { i, token ->
            val isWrongToken = i in item.wrong
            val revealWrong = tapped != null && isWrongToken
            val missed = tapped == i && !isWrongToken
            val color = when {
                revealWrong -> AnswerColors.Wrong
                missed -> MaterialTheme.colorScheme.outline
                else -> MaterialTheme.colorScheme.outlineVariant
            }
            Surface(
                onClick = { onTap(i) },
                enabled = tapped == null,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(if (revealWrong || missed) 2.dp else 1.dp, color),
                color = if (revealWrong) AnswerColors.Wrong.copy(alpha = 0.10f) else MaterialTheme.colorScheme.surface,
                modifier = Modifier.shakeWhen(missed),
            ) {
                Text(
                    token,
                    style = MaterialTheme.typography.titleMedium,
                    textDecoration = if (revealWrong) TextDecoration.LineThrough else null,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                )
            }
        }
    }
    if (tapped != null) {
        FeedbackCard(
            state.answeredRight,
            listOf(stringResource(R.string.errors_right) + ": " + item.correct, item.vi, item.reason),
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { onSpeak(item.correct) }) {
                Icon(painterResource(R.drawable.ic_volume), null, Modifier.size(18.dp))
                Text(" " + stringResource(R.string.listen))
            }
            Button(onClick = onNext, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.set_next_question)) }
        }
    }
}
