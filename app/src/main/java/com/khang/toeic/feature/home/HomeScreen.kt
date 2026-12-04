package com.khang.toeic.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.material3.OutlinedButton
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.nameRes
import com.khang.toeic.core.scoring.ScoreLevel
import com.khang.toeic.feature.test.ResumeCard
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

@Composable
fun HomeScreen(
    onStartTest: (testId: String) -> Unit,
    onResume: (attemptId: Long) -> Unit,
    onOpenResult: (attemptId: Long) -> Unit,
    onOpenMistakes: () -> Unit,
    onReviewVocab: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    if (state.loading) return

    Column(
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            if (state.displayName.isBlank()) stringResource(R.string.home_greeting_anon)
            else stringResource(R.string.home_greeting, state.displayName),
            style = MaterialTheme.typography.headlineMedium,
        )

        state.inProgress?.let { ResumeCard(it, state.inProgressTitle, onResume) }

        val latest = state.latestScored
        val total = latest?.total
        if (latest != null && total != null) {
            val level = ScoreLevel.forTotal(total.score)
            Card(
                onClick = { onOpenResult(latest.id) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(stringResource(R.string.home_score_title), style = MaterialTheme.typography.labelLarge)
                    Text("≈ ${total.score}", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                    Text(stringResource(R.string.result_range, total.low, total.high), style = MaterialTheme.typography.bodyMedium)
                    Text(
                        stringResource(R.string.level_label, level.index, stringResource(level.nameRes)),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    TargetLines(state, total.score)
                }
            }
            state.placementTestId?.let { id ->
                TextButton(onClick = { onStartTest(id) }) { Text(stringResource(R.string.home_retake)) }
            }
        } else {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(stringResource(R.string.home_placement_title), style = MaterialTheme.typography.titleLarge)
                    Text(stringResource(R.string.home_placement_body), style = MaterialTheme.typography.bodyMedium)
                    TargetLines(state, null)
                    state.placementTestId?.let { id ->
                        Button(onClick = { onStartTest(id) }) { Text(stringResource(R.string.home_placement_start)) }
                    }
                }
            }
        }

        if (state.dueCards > 0) {
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(stringResource(R.string.home_vocab_title), style = MaterialTheme.typography.titleMedium)
                        Text(stringResource(R.string.home_vocab_body, state.dueCards), style = MaterialTheme.typography.bodyMedium)
                    }
                    Button(onClick = onReviewVocab) { Text(stringResource(R.string.home_vocab_action)) }
                }
            }
        }

        if (state.openMistakes > 0) {
            Card(Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(stringResource(R.string.home_mistakes_title), style = MaterialTheme.typography.titleMedium)
                        Text(stringResource(R.string.home_mistakes_body, state.openMistakes), style = MaterialTheme.typography.bodyMedium)
                    }
                    OutlinedButton(onClick = onOpenMistakes) { Text(stringResource(R.string.practice_mistakes)) }
                }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
            modifier = Modifier.fillMaxWidth(),
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(stringResource(R.string.home_title), style = MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.home_today_soon), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

private val DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

@Composable
private fun TargetLines(state: HomeUiState, current: Int?) {
    state.targetScore?.let { target ->
        Text(stringResource(R.string.home_target, target), style = MaterialTheme.typography.bodyMedium)
        if (current != null) {
            Text(
                if (current >= target) stringResource(R.string.home_target_reached)
                else stringResource(R.string.home_target_gap, target - current),
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
    state.examDate?.let { date ->
        val days = ChronoUnit.DAYS.between(LocalDate.now(), date)
        if (days >= 0) {
            Text(stringResource(R.string.home_exam_in, date.format(DATE), days), style = MaterialTheme.typography.bodyMedium)
        }
    }
}
