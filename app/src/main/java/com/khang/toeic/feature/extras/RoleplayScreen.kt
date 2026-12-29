package com.khang.toeic.feature.extras

import androidx.compose.animation.animateContentSize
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.R
import com.khang.toeic.core.audio.AudioScript
import com.khang.toeic.core.audio.AudioSegment
import com.khang.toeic.core.audio.ListeningPlayer
import com.khang.toeic.core.audio.VoiceSpec
import com.khang.toeic.core.data.QuestionRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.component.staggeredEnter
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.feature.vocab.topicName
import com.khang.toeic.navigation.RoleplayRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/** One line of a Part 3 conversation with its Vietnamese meaning. */
data class RoleLine(val speaker: String, val en: String, val vi: String, val voice: VoiceSpec)

object Roleplay {
    const val OTHER = "other"
    const val MIN_TOPIC = 5
    private val PREFIX = Regex("^\\s*[A-Za-z0-9]{1,3}\\s*:\\s*")

    /** Lines of a conversation, or null when its translation does not match the transcript line by line. */
    fun lines(group: QuestionGroup): List<RoleLine>? {
        val vi = group.translationVi?.lines()?.filter { it.isNotBlank() } ?: return null
        if (vi.size != group.transcript.size || group.transcript.isEmpty()) return null
        return group.transcript.mapIndexed { i, t ->
            RoleLine(t.speaker, t.text, vi[i].replace(PREFIX, ""), VoiceSpec.forSpeaker(t.speaker, t.accent))
        }
    }
}

// ------------------------------------------------------------------ List of conversations

data class RoleplayListUiState(
    val loading: Boolean = true,
    val topics: List<String> = emptyList(),
    val topic: String = "",
    val groups: List<Pair<QuestionGroup, Int>> = emptyList(),
)

@HiltViewModel
class RoleplayListViewModel @Inject constructor(questions: QuestionRepository) : ViewModel() {
    private val all = MutableStateFlow<List<Pair<QuestionGroup, Int>>?>(null)
    private val topic = MutableStateFlow<String?>(null)

    val state: StateFlow<RoleplayListUiState> = combine(all, topic) { list, t ->
        if (list == null) return@combine RoleplayListUiState()
        val counts = list.groupingBy { it.first.topic }.eachCount()
        // Topics with only a few conversations share one chip.
        fun bucket(g: QuestionGroup) = if ((counts[g.topic] ?: 0) < Roleplay.MIN_TOPIC) Roleplay.OTHER else g.topic
        val topics = list.map { bucket(it.first) }.distinct().sortedBy { it == Roleplay.OTHER }
        val chosen = t?.takeIf { it in topics } ?: topics.firstOrNull().orEmpty()
        RoleplayListUiState(false, topics, chosen, list.filter { bucket(it.first) == chosen })
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RoleplayListUiState())

    init {
        viewModelScope.launch {
            all.value = questions.getPracticeGroups(3).mapNotNull { g -> Roleplay.lines(g)?.let { g to it.size } }
        }
    }

    fun setTopic(value: String) {
        topic.value = value
    }
}

@Composable
fun RoleplayListScreen(onBack: () -> Unit, onOpen: (String) -> Unit, viewModel: RoleplayListViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.roleplay_title), onBack) }) { padding ->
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
                    Text(stringResource(R.string.roleplay_sub), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    ChipRow(state.topics.map { it to topicName(it) }, state.topic, viewModel::setTopic)
                }
            }
            itemsIndexed(state.groups, key = { _, g -> g.first.id }) { i, (g, count) ->
                SetRow(
                    icon = R.drawable.ic_forum,
                    title = g.transcript.firstOrNull()?.text.orEmpty(),
                    subtitle = stringResource(R.string.roleplay_lines, count),
                    score = null,
                    isNext = false,
                    onClick = { onOpen(g.id) },
                    modifier = Modifier.staggeredEnter(i),
                )
            }
        }
    }
}

// ------------------------------------------------------------------ One conversation

data class RoleplayUiState(
    val loading: Boolean = true,
    val lines: List<RoleLine> = emptyList(),
    val speakers: List<String> = emptyList(),
    /** The speaker the learner plays; null until chosen. */
    val me: String? = null,
    /** Lines shown so far (the last one is the current line). */
    val shown: Int = 0,
    /** The learner asked to see the English of their current line. */
    val revealed: Boolean = false,
    val playing: Boolean = false,
    /** Every line has been said. */
    val finished: Boolean = false,
) {
    val current: RoleLine? get() = lines.getOrNull(shown - 1)
    val myTurn: Boolean get() = current?.speaker == me && me != null && !finished
}

@HiltViewModel
class RoleplayViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val questions: QuestionRepository,
    private val player: ListeningPlayer,
    private val preferences: UserPreferencesRepository,
) : ViewModel() {
    private val groupId = savedStateHandle.toRoute<RoleplayRoute>().groupId
    private val _state = MutableStateFlow(RoleplayUiState())
    val state: StateFlow<RoleplayUiState> = _state
    private var job: Job? = null

    init {
        viewModelScope.launch {
            val lines = questions.getGroup(groupId)?.let { Roleplay.lines(it) }.orEmpty()
            _state.value = RoleplayUiState(loading = false, lines = lines, speakers = lines.map { it.speaker }.distinct())
        }
    }

    fun choose(speaker: String) {
        job?.cancel()
        _state.update { it.copy(me = speaker, shown = 0, revealed = false, playing = false, finished = false) }
        advance()
    }

    /** Shows the next line; partner lines are read aloud and then move on by themselves. */
    fun advance() {
        val s = _state.value
        if (s.playing || s.finished) return
        if (s.shown >= s.lines.size) {
            _state.update { it.copy(finished = true, revealed = true) }
            return
        }
        _state.update { it.copy(shown = it.shown + 1, revealed = false) }
        val line = _state.value.current ?: return
        if (line.speaker != s.me) {
            play(line) { advance() }
        }
    }

    fun reveal() {
        _state.update { it.copy(revealed = true) }
    }

    fun listen() {
        _state.value.current?.let { line -> play(line) { } }
    }

    fun again(line: RoleLine) = play(line) { }

    private fun play(line: RoleLine, then: () -> Unit) {
        job?.cancel()
        _state.update { it.copy(playing = true) }
        job = viewModelScope.launch {
            val rate = preferences.userPreferences.first().ttsRate
            player.play(AudioScript(listOf(AudioSegment.Speech(line.en, line.voice))), baseRate = rate)
            _state.update { it.copy(playing = false) }
            then()
        }
    }

    fun stop() {
        job?.cancel()
        _state.update { it.copy(playing = false) }
    }

    override fun onCleared() {
        job?.cancel()
    }
}

@Composable
fun RoleplayScreen(onBack: () -> Unit, viewModel: RoleplayViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.roleplay_title), onBack) }) { padding ->
        if (state.loading) {
            Loading(Modifier.padding(padding))
            return@Scaffold
        }
        if (state.me == null) {
            Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(stringResource(R.string.roleplay_pick), style = MaterialTheme.typography.titleMedium)
                state.speakers.forEach { sp ->
                    Button(onClick = { viewModel.choose(sp) }, modifier = Modifier.fillMaxWidth()) { Text(speakerName(sp)) }
                }
            }
            return@Scaffold
        }
        val listState = rememberLazyListState()
        LaunchedEffect(state.shown, state.revealed) {
            if (state.shown > 0) listState.animateScrollToItem(state.shown - 1)
        }
        Column(Modifier.fillMaxSize().padding(padding)) {
            LazyColumn(
                Modifier.weight(1f).fillMaxWidth(),
                state = listState,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                itemsIndexed(state.lines.take(state.shown)) { i, line ->
                    val mine = line.speaker == state.me
                    val hidden = mine && i == state.shown - 1 && !state.revealed && !state.finished
                    LineBubble(line, mine, hidden, onPlay = { viewModel.again(line) })
                }
            }
            Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                when {
                    state.finished -> {
                        Text(stringResource(R.string.roleplay_done), style = MaterialTheme.typography.bodyMedium)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { viewModel.choose(state.me!!) }, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.roleplay_again)) }
                            Button(
                                onClick = { viewModel.choose(state.speakers.firstOrNull { it != state.me } ?: state.me!!) },
                                modifier = Modifier.weight(1f),
                            ) { Text(stringResource(R.string.roleplay_change)) }
                        }
                    }
                    state.myTurn -> {
                        Text(stringResource(R.string.roleplay_your_turn), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (!state.revealed) {
                                OutlinedButton(onClick = viewModel::reveal, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.roleplay_show)) }
                            } else {
                                OutlinedButton(onClick = viewModel::listen, modifier = Modifier.weight(1f), enabled = !state.playing) {
                                    Text(stringResource(R.string.roleplay_listen))
                                }
                            }
                            Button(onClick = viewModel::advance, modifier = Modifier.weight(1f), enabled = !state.playing) {
                                Text(stringResource(R.string.roleplay_next))
                            }
                        }
                    }
                    else -> Unit
                }
            }
        }
    }
}

@Composable
private fun speakerName(sp: String): String = when (sp.firstOrNull()?.uppercaseChar()) {
    'W' -> stringResource(R.string.roleplay_speaker_w) + if (sp.length > 1) " ${sp.drop(1)}" else ""
    'M' -> stringResource(R.string.roleplay_speaker_m) + if (sp.length > 1) " ${sp.drop(1)}" else ""
    else -> stringResource(R.string.roleplay_speaker_n, sp)
}

@Composable
private fun LineBubble(line: RoleLine, mine: Boolean, hidden: Boolean, onPlay: () -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start) {
        Card(
            modifier = Modifier.fillMaxWidth(0.88f).animateContentSize(),
            colors = CardDefaults.cardColors(
                containerColor = if (mine) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
            ),
        ) {
            Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(speakerName(line.speaker), style = MaterialTheme.typography.labelMedium, modifier = Modifier.weight(1f))
                    if (!hidden) {
                        androidx.compose.material3.IconButton(onClick = onPlay, modifier = Modifier.size(32.dp)) {
                            Icon(painterResource(R.drawable.ic_volume), stringResource(R.string.listen), Modifier.size(18.dp))
                        }
                    }
                }
                if (!hidden) Text(line.en, style = MaterialTheme.typography.bodyLarge)
                Text(line.vi, style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
