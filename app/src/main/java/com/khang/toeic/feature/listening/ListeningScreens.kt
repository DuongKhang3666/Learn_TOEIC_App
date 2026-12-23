package com.khang.toeic.feature.listening

import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.DrillGroup
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.component.partNameRes
import com.khang.toeic.core.designsystem.theme.SkillColors
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.feature.listening.domain.DrillSentences

// ---------------------------------------------------------------- list

@Composable
fun DrillListScreen(
    onBack: () -> Unit,
    onOpen: (groupId: String, mode: DrillMode) -> Unit,
    viewModel: DrillListViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val dictation = state.mode == DrillMode.DICTATION
    Scaffold(
        topBar = {
            BackTopBar(
                stringResource(if (dictation) R.string.drill_dictation_title else R.string.drill_shadowing_title),
                onBack,
            )
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                Text(
                    stringResource(if (dictation) R.string.drill_list_intro_dictation else R.string.drill_list_intro_shadowing),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            item {
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = state.part == null, onClick = { viewModel.setPart(null) }, label = { Text(stringResource(R.string.drill_all_parts)) })
                    (1..4).forEach { p ->
                        FilterChip(selected = state.part == p, onClick = { viewModel.setPart(p) }, label = { Text("Part $p") })
                    }
                }
            }
            if (!state.loading && state.visible.isEmpty()) {
                item { Text(stringResource(R.string.drill_list_empty), style = MaterialTheme.typography.bodyMedium) }
            }
            items(state.visible, key = { it.group.id }) { group ->
                DrillGroupCard(group, state.mode) { onOpen(group.group.id, state.mode) }
            }
        }
    }
}

@Composable
private fun DrillGroupCard(item: DrillGroup, mode: DrillMode, onClick: () -> Unit) {
    val accuracy = if (mode == DrillMode.DICTATION) item.dictationAccuracy else item.shadowingAccuracy
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(R.string.part_title, item.group.part, stringResource(partNameRes(item.group.part))),
                    style = MaterialTheme.typography.labelLarge,
                    color = SkillColors.Listening,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    if (accuracy == null) stringResource(R.string.drill_not_done) else stringResource(R.string.drill_accuracy, percent(accuracy)),
                    style = MaterialTheme.typography.labelLarge,
                    color = accuracy?.let { accuracyColor(it) } ?: MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Text(item.preview, style = MaterialTheme.typography.bodyLarge, maxLines = 2)
            Text(
                "${item.group.topic} · ${stringResource(R.string.drill_sentences, item.sentenceCount)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (accuracy != null) {
                AnimatedProgressBar(
                    progress = accuracy,
                    color = accuracyColor(accuracy),
                    drawStopIndicator = {},
                    modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                )
            }
        }
    }
}

// ---------------------------------------------------------------- dictation

@Composable
fun DictationScreen(onBack: () -> Unit, viewModel: DictationViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.drill_dictation_title), onBack) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when {
                state.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                state.notFound -> Text(stringResource(R.string.drill_not_found), Modifier.padding(16.dp))
                state.finished -> DrillSummary(
                    percent = state.averagePercent,
                    done = state.scores.size,
                    total = state.sentences.size,
                    onAgain = viewModel::restart,
                    onDone = onBack,
                )
                else -> DictationContent(state, viewModel)
            }
        }
    }
}

@Composable
private fun DictationContent(state: DictationUiState, vm: DictationViewModel) {
    val sentence = state.sentence ?: return
    Column(
        Modifier
            .fillMaxSize()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            "Part ${state.part} · ${state.topic} · " + stringResource(R.string.drill_sentence_of, state.index + 1, state.sentences.size),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        AnimatedProgressBar(
            progress = (state.index + 1f) / state.sentences.size,
            drawStopIndicator = {},
            modifier = Modifier.fillMaxWidth(),
        )
        if (state.ttsUnavailable) TtsWarning()

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            FilledTonalButton(onClick = if (state.playing) vm::stop else vm::play) {
                Icon(painterResource(if (state.playing) R.drawable.ic_stop else R.drawable.ic_replay), contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(if (state.playing) R.string.drill_stop else R.string.drill_play))
            }
            OutlinedButton(onClick = vm::toggleHint) {
                Icon(painterResource(R.drawable.ic_lightbulb), contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text(stringResource(R.string.drill_hint))
            }
        }
        SpeedRow(state.speed, vm::setSpeed)

        if (state.hint && state.result == null) {
            Text(
                DrillSentences.firstLetterHint(sentence.text),
                style = MaterialTheme.typography.titleMedium.copy(fontFamily = FontFamily.Monospace),
                color = MaterialTheme.colorScheme.primary,
            )
        }

        OutlinedTextField(
            value = state.input,
            onValueChange = vm::setInput,
            label = { Text(stringResource(R.string.drill_input_label)) },
            enabled = state.result == null,
            minLines = 2,
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences, imeAction = ImeAction.Done, autoCorrectEnabled = false),
            keyboardActions = KeyboardActions(onDone = { vm.check() }),
            modifier = Modifier.fillMaxWidth(),
        )

        val result = state.result
        if (result == null) {
            Button(onClick = vm::check, enabled = state.input.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.drill_check))
            }
        } else {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
                Column(Modifier.padding(16.dp).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        stringResource(R.string.drill_result_percent, result.percent),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = accuracyColor(result.accuracy),
                    )
                    Text(diffText(result), style = MaterialTheme.typography.titleMedium)
                    DiffDetails(result)
                    Text(stringResource(R.string.drill_answer, sentence.text), style = MaterialTheme.typography.bodyMedium)
                    Text(
                        stringResource(R.string.drill_legend),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            if (state.history.size > 1) {
                Text(
                    stringResource(R.string.drill_history, state.history.joinToString(" · ") { "${percent(it)}%" }),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = vm::retry, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.drill_retry)) }
                Button(onClick = vm::next, modifier = Modifier.weight(1f)) {
                    Text(stringResource(if (state.isLast) R.string.drill_finish else R.string.drill_next))
                }
            }
        }
        if (state.index > 0) {
            TextButton(onClick = vm::previous) { Text(stringResource(R.string.drill_prev)) }
        }
    }
}

@Composable
private fun TtsWarning() {
    Text(
        stringResource(R.string.drill_tts_unavailable),
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.error,
    )
}

@Composable
private fun DrillSummary(percent: Int, done: Int, total: Int, onAgain: () -> Unit, onDone: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(stringResource(R.string.drill_summary_title), style = MaterialTheme.typography.headlineSmall)
        Text("$percent%", style = MaterialTheme.typography.displayMedium, color = accuracyColor(percent / 100f))
        Text(stringResource(R.string.drill_summary_body, percent, done, total), style = MaterialTheme.typography.bodyLarge)
        Button(onClick = onDone, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.drill_summary_done)) }
        OutlinedButton(onClick = onAgain, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.drill_summary_again)) }
    }
}

// ---------------------------------------------------------------- shadowing

@Composable
fun ShadowingScreen(onBack: () -> Unit, viewModel: ShadowingViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.drill_shadowing_title), onBack) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            when {
                state.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                state.notFound -> Text(stringResource(R.string.drill_not_found), Modifier.padding(16.dp))
                else -> ShadowingContent(state, viewModel)
            }
        }
    }
}

@Composable
private fun ShadowingContent(state: ShadowingUiState, vm: ShadowingViewModel) {
    val context = LocalContext.current
    var pendingMicAction by remember { mutableStateOf<(() -> Unit)?>(null) }
    var showRationale by remember { mutableStateOf(false) }
    var micDenied by rememberSaveable { mutableStateOf(false) }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        micDenied = !granted
        if (granted) pendingMicAction?.invoke()
        pendingMicAction = null
    }

    /** Runs [action] once RECORD_AUDIO is granted, explaining why first. */
    fun withMic(action: () -> Unit) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
            action()
        } else {
            pendingMicAction = action
            showRationale = true
        }
    }

    if (showRationale) {
        AlertDialog(
            onDismissRequest = { showRationale = false; pendingMicAction = null },
            icon = { Icon(painterResource(R.drawable.ic_mic), contentDescription = null) },
            title = { Text(stringResource(R.string.shadow_mic_title)) },
            text = { Text(stringResource(R.string.shadow_mic_body)) },
            confirmButton = {
                TextButton(onClick = {
                    showRationale = false
                    permission.launch(Manifest.permission.RECORD_AUDIO)
                }) { Text(stringResource(R.string.shadow_mic_allow)) }
            },
            dismissButton = {
                TextButton(onClick = { showRationale = false; pendingMicAction = null }) { Text(stringResource(R.string.cancel)) }
            },
        )
    }

    val listState = rememberLazyListState()
    LaunchedEffect(state.playingIndex) {
        // Keep the line being read in view (header items come first).
        state.playingIndex?.let { listState.animateScrollToItem(it + HEADER_ITEMS) }
    }

    Column(Modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            item {
                Text(
                    "Part ${state.part} · ${state.topic}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            item {
                Text(stringResource(R.string.shadow_steps), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            item { SpeedRow(state.speed, vm::setSpeed) }
            if (state.ttsUnavailable) item { TtsWarning() }
            itemsIndexed(state.sentences) { i, sentence ->
                val selected = i == state.index
                val reading = i == state.playingIndex
                val inLoop = state.loopA != null && i >= state.loopA && i <= (state.loopB ?: state.loopA)
                val result = state.results[i]
                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            when {
                                reading -> MaterialTheme.colorScheme.primaryContainer
                                selected -> MaterialTheme.colorScheme.surfaceContainerHighest
                                inLoop -> MaterialTheme.colorScheme.surfaceContainer
                                else -> MaterialTheme.colorScheme.surface
                            },
                            RoundedCornerShape(8.dp),
                        )
                        .clickable { vm.select(i) }
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                ) {
                    Text(
                        "${i + 1}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.width(28.dp),
                    )
                    Column(Modifier.weight(1f)) {
                        if (result != null && selected) {
                            Text(diffText(result.diff), style = MaterialTheme.typography.bodyLarge)
                        } else {
                            Text(
                                sentence.text,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = if (reading || selected) FontWeight.SemiBold else FontWeight.Normal,
                            )
                        }
                        sentence.speaker?.let {
                            Text(it, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    if (result != null) {
                        Text(
                            "${result.diff.percent}%",
                            style = MaterialTheme.typography.labelLarge,
                            color = accuracyColor(result.diff.accuracy),
                            modifier = Modifier.padding(start = 8.dp),
                        )
                    }
                }
            }
        }
        ShadowControls(state, vm, micDenied, ::withMic, onOpenSettings = {
            context.startActivity(
                Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null)),
            )
        })
    }
}

private const val HEADER_ITEMS = 3

/** Bottom panel acting on the selected sentence: listen → record → compare → score. */
@Composable
private fun ShadowControls(
    state: ShadowingUiState,
    vm: ShadowingViewModel,
    micDenied: Boolean,
    withMic: (() -> Unit) -> Unit,
    onOpenSettings: () -> Unit,
) {
    val partial by vm.partial.collectAsStateWithLifecycle()
    val level by vm.level.collectAsStateWithLifecycle()
    Card(
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = vm::previous, enabled = state.index > 0) { Text(stringResource(R.string.drill_prev)) }
                Text(
                    stringResource(R.string.drill_sentence_of, state.index + 1, state.sentences.size),
                    style = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.weight(1f),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                )
                TextButton(onClick = vm::next, enabled = state.index < state.sentences.lastIndex) { Text(stringResource(R.string.drill_next)) }
            }

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val playingAll = state.phase == ShadowPhase.PLAYING && state.playingIndex != null
                FilledTonalButton(onClick = if (playingAll) vm::stop else vm::playAll) {
                    Icon(painterResource(if (playingAll) R.drawable.ic_stop else R.drawable.ic_play), contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(if (playingAll) R.string.drill_stop else R.string.shadow_play_all))
                }
                FilterChip(
                    selected = state.loopA != null,
                    onClick = vm::cycleLoop,
                    leadingIcon = { Icon(painterResource(R.drawable.ic_repeat), contentDescription = null, modifier = Modifier.size(18.dp)) },
                    label = {
                        Text(
                            when {
                                state.loopA == null -> stringResource(R.string.shadow_loop)
                                state.loopB == null -> stringResource(R.string.shadow_loop_a, state.loopA + 1)
                                else -> stringResource(R.string.shadow_loop_ab, state.loopA + 1, state.loopB + 1)
                            },
                        )
                    },
                )
            }
            when (state.phase) {
                ShadowPhase.RECORDING -> Text(stringResource(R.string.shadow_recording), color = MaterialTheme.colorScheme.error)
                ShadowPhase.LISTENING -> {
                    Text(stringResource(R.string.shadow_listening), color = MaterialTheme.colorScheme.primary)
                    LinearProgressIndicator(progress = { level }, drawStopIndicator = {}, modifier = Modifier.fillMaxWidth().height(4.dp))
                    if (partial.isNotBlank()) Text("“$partial”", style = MaterialTheme.typography.bodyMedium)
                }
                else -> Unit
            }
            state.results[state.index]?.let { r ->
                if (state.phase != ShadowPhase.LISTENING) {
                    Text(stringResource(R.string.shadow_heard, r.heard), style = MaterialTheme.typography.bodyMedium)
                    DiffDetails(r.diff)
                }
            }
            val message = when (state.message) {
                ShadowMessage.NO_MATCH -> stringResource(R.string.shadow_no_match)
                ShadowMessage.STT_FAILED -> stringResource(R.string.shadow_stt_failed, state.errorCode)
                ShadowMessage.RECORD_FAILED -> stringResource(R.string.shadow_record_failed)
                null -> null
            }
            message?.let { Text(it, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error) }
            if (!state.sttAvailable) {
                Text(stringResource(R.string.shadow_stt_unavailable), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (micDenied) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        stringResource(R.string.shadow_mic_denied),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.weight(1f),
                    )
                    TextButton(onClick = onOpenSettings) { Text(stringResource(R.string.shadow_open_settings)) }
                }
            }

            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val playingOne = state.phase == ShadowPhase.PLAYING && state.playingIndex == null
                OutlinedButton(onClick = if (playingOne) vm::stop else vm::playSentence) {
                    Icon(painterResource(if (playingOne) R.drawable.ic_stop else R.drawable.ic_volume), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.drill_play))
                }
                val recording = state.phase == ShadowPhase.RECORDING
                Button(
                    onClick = { if (recording) vm.toggleRecording() else withMic(vm::toggleRecording) },
                    colors = if (recording) {
                        androidx.compose.material3.ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                    } else {
                        androidx.compose.material3.ButtonDefaults.buttonColors()
                    },
                ) {
                    Icon(painterResource(if (recording) R.drawable.ic_stop else R.drawable.ic_mic), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(if (recording) R.string.shadow_stop_record else R.string.shadow_record))
                }
                val hasRecording = state.index in state.recorded
                OutlinedButton(onClick = vm::playMine, enabled = hasRecording && !state.busy) {
                    Text(stringResource(R.string.shadow_play_mine))
                }
                OutlinedButton(onClick = vm::compare, enabled = hasRecording && !state.busy) {
                    Text(stringResource(R.string.shadow_compare))
                }
                val listening = state.phase == ShadowPhase.LISTENING
                FilledTonalButton(
                    onClick = { if (listening) vm.stop() else withMic(vm::score) },
                    enabled = state.sttAvailable,
                ) {
                    Icon(painterResource(if (listening) R.drawable.ic_stop else R.drawable.ic_mic), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.shadow_score))
                }
            }
        }
    }
}
