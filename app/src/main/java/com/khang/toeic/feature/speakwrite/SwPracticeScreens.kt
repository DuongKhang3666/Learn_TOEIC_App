package com.khang.toeic.feature.speakwrite

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.SwTaskItem
import com.khang.toeic.core.data.SwTestResult
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import java.text.DateFormat
import java.util.Date

// ---------------------------------------------------------------- hub

@Composable
fun SwHubScreen(
    onBack: () -> Unit,
    onOpenTask: (skill: SwSkill, taskId: String) -> Unit,
    onStartTest: (testId: String) -> Unit,
    onOpenResult: (resultId: Long) -> Unit,
    viewModel: SwHubViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val speaking = state.skill == SwSkill.SPEAKING
    Scaffold(topBar = { BackTopBar(stringResource(if (speaking) R.string.sw_speaking else R.string.sw_writing), onBack) }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            item {
                Text(
                    stringResource(if (speaking) R.string.sw_hub_intro_speaking else R.string.sw_hub_intro_writing),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (state.tests.isNotEmpty()) {
                item { SectionTitle(stringResource(R.string.sw_full_tests)) }
                items(state.tests, key = { "t_" + it.id }) { test -> TestRow(test, state.skill) { onStartTest(test.id) } }
            }
            if (state.results.isNotEmpty()) {
                item { SectionTitle(stringResource(R.string.sw_results)) }
                // Newest first: compare each scored sitting with the previous scored one.
                val scored = state.results.filter { it.scaledScore != null }
                items(state.results, key = { "r_" + it.id }) { r ->
                    val previous = scored.getOrNull(scored.indexOf(r) + 1)?.scaledScore
                    val delta = if (r.scaledScore != null && previous != null) r.scaledScore - previous else null
                    ResultRow(r, delta) { onOpenResult(r.id) }
                }
            }
            item { SectionTitle(stringResource(R.string.sw_by_type)) }
            if (!state.loading && state.tasks.isEmpty()) {
                item { Text(stringResource(R.string.sw_no_tasks), style = MaterialTheme.typography.bodyMedium) }
            }
            state.tasks.groupBy { it.type }.forEach { (type, list) ->
                item(key = "h_" + type.name) {
                    Text(
                        stringResource(R.string.sw_type_header, taskTypeName(type), type.maxScore),
                        style = MaterialTheme.typography.labelLarge,
                        color = skillColor(state.skill),
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
                items(list, key = { it.task.id }) { item -> TaskRow(item) { onOpenTask(item.task.skill, item.task.id) } }
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 8.dp))
}

@Composable
private fun TestRow(test: TestDefinition, skill: SwSkill, onStart: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(test.title, style = MaterialTheme.typography.titleSmall)
                Text(
                    // List queries do not load item ids; a full test always has 11 / 8 tasks.
                    stringResource(R.string.sw_test_meta, test.items.size.takeIf { it > 0 } ?: if (skill == SwSkill.SPEAKING) 11 else 8, test.durationSec / 60),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Button(onClick = onStart) { Text(stringResource(R.string.sw_start_test)) }
        }
    }
}

@Composable
private fun ResultRow(result: SwTestResult, delta: Int?, onClick: () -> Unit) {
    val format = DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT)
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(format.format(Date(result.startedAt)), style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
            if (delta != null) {
                Text(
                    stringResource(R.string.sw_delta, if (delta > 0) "+$delta" else delta.toString()),
                    style = MaterialTheme.typography.labelMedium,
                    color = if (delta >= 0) com.khang.toeic.feature.test.session.correctColor() else MaterialTheme.colorScheme.error,
                )
                Spacer(Modifier.width(8.dp))
            }
            Text(
                result.scaledScore?.let { stringResource(R.string.sw_scaled_short, it) } ?: stringResource(R.string.sw_needs_scoring),
                style = MaterialTheme.typography.titleSmall,
                color = if (result.scaledScore == null) MaterialTheme.colorScheme.error else skillColor(result.skill),
            )
        }
    }
}

@Composable
private fun TaskRow(item: SwTaskItem, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(stringResource(R.string.sw_question_no, item.task.taskNo), style = MaterialTheme.typography.titleSmall)
                Text(item.task.prompt, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            Spacer(Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End) {
                item.lastScore?.let {
                    Text(stringResource(R.string.sw_score_of, it, item.type.maxScore), style = MaterialTheme.typography.labelLarge)
                }
                if (item.attempts > 0) {
                    Text(stringResource(R.string.sw_attempts, item.attempts), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

/** Keeps the screen on while a timed task runs. */
@Composable
fun KeepScreenOn(on: Boolean) {
    val view = LocalView.current
    DisposableEffect(on) {
        view.keepScreenOn = on
        onDispose { view.keepScreenOn = false }
    }
}

// ---------------------------------------------------------------- speaking practice

@Composable
fun SpeakingTaskScreen(onBack: () -> Unit, viewModel: SpeakingTaskViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val run by viewModel.runner.state.collectAsStateWithLifecycle()
    val partial by viewModel.runner.partial.collectAsStateWithLifecycle()
    val level by viewModel.runner.level.collectAsStateWithLifecycle()
    val mic = rememberMicGate()
    val leave = {
        viewModel.cancel()
        onBack()
    }
    BackHandler(enabled = run.running) { viewModel.cancel() }
    KeepScreenOn(run.running)
    val title = state.task?.let { stringResource(R.string.sw_speaking_task_title, it.taskNo) } ?: stringResource(R.string.sw_speaking)
    Scaffold(topBar = { BackTopBar(title, leave) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            val task = state.task
            when {
                state.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                state.notFound || task == null -> Text(stringResource(R.string.sw_not_found), Modifier.padding(16.dp))
                else -> Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    TaskPrompt(task)
                    val type = SwTaskType.of(task.skill, task.taskNo)
                    val result = state.result
                    when {
                        run.running || run.phase == SpeakPhase.SAVING -> {
                            CountdownPanel(run, partial, level, skillColor(task.skill))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = viewModel::cancel) { Text(stringResource(R.string.cancel)) }
                                if (run.running) {
                                    Button(onClick = viewModel::skip) {
                                        Text(stringResource(if (run.phase == SpeakPhase.PREP) R.string.sw_skip_prep else R.string.sw_finish_early))
                                    }
                                }
                            }
                        }
                        result == null -> {
                            CaptureOptionsRow(state.options, state.sttAvailable, enabled = true, viewModel::setRecord, viewModel::setTranscribe)
                            Button(onClick = { mic.request(viewModel::start) }, modifier = Modifier.fillMaxWidth()) {
                                Icon(painterResource(R.drawable.ic_mic), contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(8.dp))
                                Text(stringResource(R.string.sw_start_timed, task.prepSec, task.responseSec))
                            }
                            if (mic.denied) MicDeniedRow()
                        }
                        else -> {
                            InfoCard {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(stringResource(R.string.sw_your_answer), style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                    if (result.audioPath != null) {
                                        OutlinedButton(onClick = viewModel::playLatest) {
                                            val playing = state.playing == Playing.Answer(result.responseId)
                                            Icon(painterResource(if (playing) R.drawable.ic_stop else R.drawable.ic_play), contentDescription = null, modifier = Modifier.size(18.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text(stringResource(R.string.sw_play_mine))
                                        }
                                    }
                                }
                                SpeakingFeedback(result.transcript, result.metrics, result.diff)
                            }
                            if (result.transcript.isNotBlank()) InfoCard { CoachCard(result.remarks) }
                            RubricCard(type, state.rubric.checked, state.rubric.score, viewModel::toggleCriterion, viewModel::setScore)
                            val res = LocalContext.current.resources
                            SendToTeacherButton { teacherReport(res, task, result.transcript, result.remarks, state.rubric.score) }
                            OutlinedButton(onClick = viewModel::again) {
                                Icon(painterResource(R.drawable.ic_replay), contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(stringResource(R.string.sw_again))
                            }
                        }
                    }
                    SampleSection(task, state.playing == Playing.Sample, state.ttsUnavailable, viewModel::playSample)
                    HistorySection(state.history, type, state.playing, viewModel::playAnswer, skipId = result?.responseId)
                }
            }
        }
    }
}

// ---------------------------------------------------------------- writing practice

@Composable
fun WritingTaskScreen(onBack: () -> Unit, viewModel: WritingTaskViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val title = state.task?.let { stringResource(R.string.sw_writing_task_title, it.taskNo) } ?: stringResource(R.string.sw_writing)
    Scaffold(topBar = { BackTopBar(title, onBack) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).imePadding()) {
            val task = state.task
            when {
                state.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                state.notFound || task == null -> Text(stringResource(R.string.sw_not_found), Modifier.padding(16.dp))
                else -> Column(
                    Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    val type = SwTaskType.of(task.skill, task.taskNo)
                    TaskPrompt(task)
                    Text(stringResource(targetHint(type)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    WritingEditor(
                        text = state.text,
                        onText = viewModel::setText,
                        readOnly = state.submitted,
                        minLines = if (type == SwTaskType.WRITE_SENTENCE) 3 else 10,
                        remainingSec = state.remainingSec,
                        timeUp = state.timeUp,
                        wordCount = state.wordCount,
                    )
                    if (!state.submitted) {
                        state.check?.let { WritingFeedback(null, it, task.requiredWords) }
                        Button(onClick = viewModel::submit, enabled = state.text.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.sw_submit))
                        }
                    } else {
                        InfoCard {
                            Text(stringResource(R.string.sw_checks), style = MaterialTheme.typography.titleSmall)
                            WritingFeedback(state.metrics, state.metrics?.sentenceCheck, task.requiredWords)
                        }
                        InfoCard { CoachCard(state.remarks) }
                        RubricCard(type, state.rubric.checked, state.rubric.score, viewModel::toggleCriterion, viewModel::setScore)
                        val res = LocalContext.current.resources
                        SendToTeacherButton { teacherReport(res, task, state.text, state.remarks.orEmpty(), state.rubric.score) }
                        OutlinedButton(onClick = viewModel::again) {
                            Icon(painterResource(R.drawable.ic_replay), contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(stringResource(R.string.sw_again))
                        }
                    }
                    SampleSection(task, state.playing == Playing.Sample, state.ttsUnavailable, viewModel::playSample)
                    HistorySection(state.history, type, null, {}, skipId = state.responseId)
                }
            }
        }
    }
}

fun targetHint(type: SwTaskType): Int = when (type) {
    SwTaskType.WRITE_SENTENCE -> R.string.sw_target_sentence
    SwTaskType.RESPOND_EMAIL -> R.string.sw_target_email
    else -> R.string.sw_target_essay
}

/** Answer box with timer and word count; autocorrect is off (spec 5.9). */
@Composable
fun WritingEditor(
    text: String,
    onText: (String) -> Unit,
    readOnly: Boolean,
    minLines: Int,
    remainingSec: Int,
    timeUp: Boolean,
    wordCount: Int,
    showTimer: Boolean = true,
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            if (showTimer) {
                Icon(painterResource(R.drawable.ic_timer), contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(
                    if (timeUp) stringResource(R.string.sw_time_up) else formatClock(remainingSec * 1000L),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (timeUp || remainingSec in 1..60) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
                )
            }
            Spacer(Modifier.weight(1f))
            Text(stringResource(R.string.sw_word_count, wordCount), style = MaterialTheme.typography.labelLarge)
        }
        OutlinedTextField(
            value = text,
            onValueChange = onText,
            readOnly = readOnly,
            minLines = minLines,
            placeholder = { Text(stringResource(R.string.sw_type_here)) },
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.None,
                autoCorrectEnabled = false,
                keyboardType = KeyboardType.Text,
            ),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
