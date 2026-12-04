package com.khang.toeic.feature.speakwrite

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.key
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.SwResponse
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.feature.speakwrite.domain.SpeakingAnalyzer
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import com.khang.toeic.feature.speakwrite.domain.WritingAnalyzer

// ---------------------------------------------------------------- full test

@Composable
fun SwTestScreen(
    onBack: () -> Unit,
    onFinished: (resultId: Long) -> Unit,
    viewModel: SwTestViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var confirmExit by rememberSaveable { mutableStateOf(false) }
    val running = state.stage == SwTestStage.RUNNING
    BackHandler(enabled = running) { confirmExit = true }
    KeepScreenOn(running)
    LaunchedEffect(state.stage) {
        if (state.stage == SwTestStage.FINISHED) state.resultId?.let(onFinished)
    }
    if (confirmExit) {
        AlertDialog(
            onDismissRequest = { confirmExit = false },
            title = { Text(stringResource(R.string.sw_exit_title)) },
            text = { Text(stringResource(R.string.sw_exit_body)) },
            confirmButton = {
                TextButton(onClick = {
                    confirmExit = false
                    viewModel.abandon(onBack)
                }) { Text(stringResource(R.string.sw_exit_confirm)) }
            },
            dismissButton = { TextButton(onClick = { confirmExit = false }) { Text(stringResource(R.string.sw_exit_stay)) } },
        )
    }
    Scaffold(topBar = { BackTopBar(state.title, onBack = { if (running) confirmExit = true else onBack() }) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding).imePadding()) {
            when (state.stage) {
                SwTestStage.LOADING, SwTestStage.FINISHED -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                SwTestStage.NOT_FOUND -> Text(stringResource(R.string.sw_not_found), Modifier.padding(16.dp))
                SwTestStage.INTRO -> TestIntro(state, viewModel)
                SwTestStage.RUNNING -> if (state.skill == SwSkill.SPEAKING) SpeakingTestRun(state, viewModel) else WritingTestRun(state, viewModel)
            }
        }
    }
}

@Composable
private fun TestIntro(state: SwTestUiState, vm: SwTestViewModel) {
    val mic = rememberMicGate()
    val speaking = state.skill == SwSkill.SPEAKING
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            stringResource(R.string.sw_test_meta, state.tasks.size, state.durationSec / 60),
            style = MaterialTheme.typography.titleMedium,
        )
        Text(
            stringResource(if (speaking) R.string.sw_test_intro_speaking else R.string.sw_test_intro_writing),
            style = MaterialTheme.typography.bodyMedium,
        )
        if (speaking) {
            CaptureOptionsRow(state.options, state.sttAvailable, enabled = true, vm::setRecord, vm::setTranscribe)
        }
        Button(
            onClick = { if (speaking) mic.request(vm::start) else vm.start() },
            modifier = Modifier.fillMaxWidth(),
        ) { Text(stringResource(R.string.sw_start_test)) }
        if (mic.denied) MicDeniedRow()
    }
}

@Composable
private fun SpeakingTestRun(state: SwTestUiState, vm: SwTestViewModel) {
    val run by vm.runner.state.collectAsStateWithLifecycle()
    val partial by vm.runner.partial.collectAsStateWithLifecycle()
    val level by vm.runner.level.collectAsStateWithLifecycle()
    val task = state.task ?: return
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(
            stringResource(R.string.sw_progress, state.index + 1, state.tasks.size),
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
            Box(Modifier.padding(16.dp)) { CountdownPanel(run, partial, level, skillColor(SwSkill.SPEAKING)) }
        }
        if (run.running) {
            OutlinedButton(onClick = vm::skip) {
                Text(stringResource(if (run.phase == SpeakPhase.PREP) R.string.sw_skip_prep else R.string.sw_finish_early))
            }
        }
        TaskPrompt(task)
    }
}

@Composable
private fun WritingTestRun(state: SwTestUiState, vm: SwTestViewModel) {
    val task = state.task ?: return
    val text = state.texts[task.id].orEmpty()
    val type = SwTaskType.of(task.skill, task.taskNo)
    val lastSection = state.section == state.sections.lastIndex
    Column(Modifier.fillMaxSize()) {
        // A new task or section starts at the top.
        val scroll = key(state.index) { rememberScrollState() }
        Column(
            Modifier.weight(1f).verticalScroll(scroll).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                stringResource(R.string.sw_section_progress, state.section + 1, state.sections.size),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (state.sectionTasks.size > 1) {
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    state.sectionTasks.forEach { i ->
                        val t = state.tasks[i]
                        val done = state.texts[t.id].orEmpty().isNotBlank()
                        FilterChip(
                            selected = i == state.index,
                            onClick = { vm.showTask(i) },
                            label = { Text(stringResource(R.string.sw_question_no, t.taskNo)) },
                            leadingIcon = if (done) {
                                { Icon(painterResource(R.drawable.ic_check), contentDescription = null, modifier = Modifier.size(16.dp)) }
                            } else {
                                null
                            },
                        )
                    }
                }
            }
            TaskPrompt(task)
            Text(stringResource(targetHint(type)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            WritingEditor(
                text = text,
                onText = { vm.setText(task.id, it) },
                readOnly = false,
                minLines = if (type == SwTaskType.WRITE_SENTENCE) 3 else 10,
                remainingSec = state.sectionRemainingSec,
                timeUp = false,
                wordCount = WritingAnalyzer.wordCount(text),
                showTimer = false,
            )
            if (type == SwTaskType.WRITE_SENTENCE && text.isNotBlank()) {
                WritingFeedback(null, WritingAnalyzer.checkSentence(text, task.requiredWords), task.requiredWords)
            }
        }
        // Timer and hand-in stay visible however long the prompt and answer are.
        Surface(tonalElevation = 3.dp) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.ic_timer), contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(4.dp))
                Text(
                    formatClock(state.sectionRemainingSec * 1000L),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = if (state.sectionRemainingSec <= 60) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f),
                )
                Button(onClick = vm::skip) {
                    Text(stringResource(if (lastSection) R.string.sw_submit_test else R.string.sw_submit_section))
                }
            }
        }
    }
}

// ---------------------------------------------------------------- review & self-scoring

@Composable
fun SwReviewScreen(onBack: () -> Unit, viewModel: SwReviewViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()
    LaunchedEffect(state.expanded) {
        // Bring the opened task to the top (the score header is item 0).
        val index = state.review?.items?.indexOfFirst { it.first.id == state.expanded } ?: -1
        if (index >= 0) listState.animateScrollToItem(index + 1)
    }
    Scaffold(topBar = { BackTopBar(stringResource(R.string.sw_review_title), onBack) }) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) {
            val review = state.review
            when {
                state.loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                review == null -> Text(stringResource(R.string.sw_not_found), Modifier.padding(16.dp))
                else -> LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    item { ScoreHeader(review, viewModel::computeScore) }
                    items(review.items, key = { it.first.id }) { (task, response) ->
                        ReviewItem(
                            task = task,
                            response = response,
                            expanded = state.expanded == task.id,
                            checked = state.rubrics[task.id].orEmpty(),
                            playing = state.playing,
                            ttsUnavailable = state.ttsUnavailable,
                            vm = viewModel,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ScoreHeader(review: com.khang.toeic.core.data.SwTestReview, onCompute: () -> Unit) {
    val result = review.result
    val scoredCount = review.items.count { it.second?.selfScore != null }
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            val scaled = result.scaledScore
            if (scaled != null) {
                Text(stringResource(R.string.sw_scaled_full, scaled), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(stringResource(R.string.sw_raw, review.raw, result.rawMax), style = MaterialTheme.typography.bodyMedium)
                Text(stringResource(R.string.sw_estimate_note), style = MaterialTheme.typography.bodySmall)
            } else {
                Text(stringResource(R.string.sw_scored_count, scoredCount, review.items.size), style = MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.sw_review_intro), style = MaterialTheme.typography.bodySmall)
                Button(onClick = onCompute, enabled = review.scored) { Text(stringResource(R.string.sw_compute)) }
            }
        }
    }
}

@Composable
private fun ReviewItem(
    task: SwTask,
    response: SwResponse?,
    expanded: Boolean,
    checked: Set<Int>,
    playing: Playing?,
    ttsUnavailable: Boolean,
    vm: SwReviewViewModel,
) {
    val type = SwTaskType.of(task.skill, task.taskNo)
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(Modifier.fillMaxWidth().clickable { vm.toggleExpanded(task.id) }, verticalAlignment = Alignment.CenterVertically) {
                Text(
                    stringResource(R.string.sw_task_header, task.taskNo, taskTypeName(type)),
                    style = MaterialTheme.typography.titleSmall,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    response?.selfScore?.let { stringResource(R.string.sw_score_of, it, type.maxScore) } ?: stringResource(R.string.sw_unscored),
                    style = MaterialTheme.typography.labelLarge,
                    color = if (response?.selfScore == null) MaterialTheme.colorScheme.error else skillColor(task.skill),
                )
            }
            if (!expanded) return@Column
            TaskPrompt(task, showHeader = false)
            InfoCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.sw_your_answer), style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
                    if (response?.audioPath != null) {
                        OutlinedButton(onClick = { vm.playAnswer(response) }) {
                            val on = playing == Playing.Answer(response.id)
                            Icon(painterResource(if (on) R.drawable.ic_stop else R.drawable.ic_play), contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text(stringResource(R.string.sw_play_mine))
                        }
                    }
                }
                when {
                    response == null -> Text(stringResource(R.string.sw_no_answer), style = MaterialTheme.typography.bodySmall)
                    task.skill == SwSkill.SPEAKING -> {
                        val transcript = response.transcript
                        val diff = transcript?.takeIf { task.taskNo <= 2 && it.isNotBlank() }?.let { SpeakingAnalyzer.readAloud(task.prompt, it) }
                        SpeakingFeedback(transcript, response.speaking, diff)
                    }
                    else -> {
                        Text(response.text?.takeIf { it.isNotBlank() } ?: stringResource(R.string.sw_no_answer), style = MaterialTheme.typography.bodyMedium)
                        WritingFeedback(response.writing, response.writing?.sentenceCheck, task.requiredWords)
                    }
                }
            }
            if (response != null) {
                RubricCard(type, checked, response.selfScore, { vm.toggleCriterion(task.id, it) }, { vm.setScore(response, it) })
            }
            SampleSection(task, playing == Playing.Sample, ttsUnavailable) { vm.playSample(task) }
        }
    }
}
