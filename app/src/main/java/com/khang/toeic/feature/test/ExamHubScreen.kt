package com.khang.toeic.feature.test

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.Attempt
import com.khang.toeic.core.designsystem.component.labelRes
import com.khang.toeic.core.model.SessionMode
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.TestType
import com.khang.toeic.feature.test.session.formatClock
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@Composable
fun ExamHubScreen(
    onStartTest: (testId: String, practice: Boolean) -> Unit,
    onStartSwTest: (testId: String) -> Unit,
    onResume: (attemptId: Long) -> Unit,
    onOpenResult: (attemptId: Long) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ExamHubViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { Text(stringResource(R.string.exam_title), style = MaterialTheme.typography.headlineMedium) }

        state.inProgress?.let { attempt ->
            item(key = "resume") {
                ResumeCard(attempt, state.titles[attempt.testId], onResume)
            }
        }

        item { Text(stringResource(R.string.exam_tests), style = MaterialTheme.typography.titleMedium) }
        items(state.tests, key = { it.id }) { test -> TestCard(test, test.id in state.doneTestIds, onStartTest, onStartSwTest) }

        item {
            Text(
                stringResource(R.string.exam_history),
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
        if (state.history.isEmpty() && !state.loading) {
            item { Text(stringResource(R.string.exam_history_empty), style = MaterialTheme.typography.bodyMedium) }
        }
        items(state.history, key = { it.id }) { attempt ->
            HistoryRow(attempt, state.titles[attempt.testId]) { onOpenResult(attempt.id) }
        }
    }
}

@Composable
fun ResumeCard(attempt: Attempt, title: String?, onResume: (Long) -> Unit, modifier: Modifier = Modifier) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
        modifier = modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(stringResource(R.string.exam_resume_title), style = MaterialTheme.typography.labelLarge)
                Text(title ?: stringResource(attempt.kind.labelRes), style = MaterialTheme.typography.titleMedium)
                Text(
                    stringResource(
                        R.string.exam_resume_progress,
                        stringResource(if (attempt.mode == SessionMode.EXAM) R.string.mode_exam else R.string.mode_practice),
                        formatClock(attempt.elapsedMs),
                    ),
                    style = MaterialTheme.typography.bodySmall,
                )
            }
            Button(onClick = { onResume(attempt.id) }) { Text(stringResource(R.string.exam_resume)) }
        }
    }
}

@Composable
private fun TestCard(test: TestDefinition, done: Boolean, onStart: (String, Boolean) -> Unit, onStartSw: (String) -> Unit) {
    val lr = test.type != TestType.SPEAKING && test.type != TestType.WRITING
    var confirmRetake by androidx.compose.runtime.saveable.rememberSaveable { androidx.compose.runtime.mutableStateOf(false) }
    if (confirmRetake) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { confirmRetake = false },
            title = { Text(stringResource(R.string.exam_retake_title)) },
            text = { Text(stringResource(R.string.exam_retake_body)) },
            confirmButton = {
                androidx.compose.material3.TextButton(onClick = { confirmRetake = false; onStart(test.id, false) }) {
                    Text(stringResource(R.string.exam_retake_confirm))
                }
            },
            dismissButton = {
                androidx.compose.material3.TextButton(onClick = { confirmRetake = false }) { Text(stringResource(android.R.string.cancel)) }
            },
        )
    }
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(onClick = {}, label = { Text(stringResource(test.type.labelRes)) })
                Text(stringResource(R.string.exam_duration, test.durationSec / 60), style = MaterialTheme.typography.bodySmall)
            }
            Text(test.title, style = MaterialTheme.typography.titleMedium)
            if (lr && done) {
                Text(stringResource(R.string.exam_done_note), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            if (lr) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = { if (done) confirmRetake = true else onStart(test.id, false) }) { Text(stringResource(R.string.exam_take)) }
                    OutlinedButton(onClick = { onStart(test.id, true) }) { Text(stringResource(R.string.exam_practice)) }
                }
            } else {
                Button(onClick = { onStartSw(test.id) }) { Text(stringResource(R.string.exam_sw_start)) }
            }
        }
    }
}

private val DATE_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

@Composable
private fun HistoryRow(attempt: Attempt, title: String?, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(title ?: stringResource(attempt.kind.labelRes), style = MaterialTheme.typography.titleSmall)
                val date = Instant.ofEpochMilli(attempt.finishedAt ?: attempt.startedAt)
                    .atZone(ZoneId.systemDefault()).format(DATE_FORMAT)
                Text(
                    "${stringResource(attempt.kind.labelRes)} · $date",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            val total = attempt.total
            Text(
                if (total != null) "≈ ${total.score}" else "${(attempt.listeningRaw ?: 0) + (attempt.readingRaw ?: 0)}/${attempt.questionIds.size}",
                style = MaterialTheme.typography.titleMedium,
            )
        }
    }
}
