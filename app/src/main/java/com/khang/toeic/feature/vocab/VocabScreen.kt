package com.khang.toeic.feature.vocab

import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.feature.vocab.study.StudyKind
import com.khang.toeic.feature.vocab.study.StudyMode

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VocabScreen(
    onStudy: (StudyKind, StudyMode) -> Unit,
    onOpenList: (topic: String?) -> Unit,
    onOpenLeeches: () -> Unit,
    onOpenMyWords: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: VocabViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    if (state.loading) return
    val s = state.summary

    LazyColumn(
        modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { Text(stringResource(R.string.vocab_title), style = MaterialTheme.typography.headlineMedium) }
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Stat(s.dueCount.toString(), stringResource(R.string.vocab_stat_due))
                        Stat(s.reviewedToday.toString(), stringResource(R.string.vocab_stat_today))
                        Stat(s.notebookCount.toString(), stringResource(R.string.vocab_stat_notebook))
                        Stat(s.knownCount.toString(), stringResource(R.string.vocab_stat_known))
                    }
                    Text(
                        stringResource(R.string.vocab_new_today, s.newStartedToday, state.newPerDay),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                    Button(
                        onClick = { onStudy(StudyKind.REVIEW, state.mode) },
                        enabled = s.dueCount > 0,
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text(stringResource(R.string.vocab_review_button, s.dueCount)) }
                    FilledTonalButton(
                        onClick = { onStudy(StudyKind.NEW, state.mode) },
                        enabled = s.newAvailable > 0,
                        modifier = Modifier.fillMaxWidth(),
                    ) { Text(stringResource(R.string.vocab_new_button, s.newAvailable)) }
                }
            }
        }
        item {
            Text(stringResource(R.string.vocab_mode_title), style = MaterialTheme.typography.titleMedium)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StudyMode.entries.forEach { mode ->
                    FilterChip(
                        selected = state.mode == mode,
                        onClick = { viewModel.setMode(mode) },
                        label = { Text(stringResource(mode.labelRes())) },
                    )
                }
            }
            Text(
                stringResource(R.string.vocab_mode_hint),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        item {
            Card(onClick = { onOpenList(null) }, modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.vocab_notebook), style = MaterialTheme.typography.titleMedium)
                        Text(
                            stringResource(R.string.vocab_notebook_body, s.notebookCount, s.totalWords),
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                    Icon(painterResource(R.drawable.ic_chevron_right), contentDescription = null)
                }
            }
        }
        item {
            Card(onClick = onOpenMyWords, modifier = Modifier.fillMaxWidth()) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_playlist_add), contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Column(Modifier.weight(1f).padding(start = 12.dp)) {
                        Text(stringResource(R.string.mywords_title), style = MaterialTheme.typography.titleMedium)
                        Text(stringResource(R.string.mywords_sub), style = MaterialTheme.typography.bodyMedium)
                    }
                    Icon(painterResource(R.drawable.ic_chevron_right), contentDescription = null)
                }
            }
        }
        if (state.leeches > 0) {
            item {
                Card(
                    onClick = onOpenLeeches,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(stringResource(R.string.vocab_leeches), style = MaterialTheme.typography.titleMedium)
                            Text(stringResource(R.string.vocab_leeches_body, state.leeches), style = MaterialTheme.typography.bodyMedium)
                        }
                        Icon(painterResource(R.drawable.ic_chevron_right), contentDescription = null)
                    }
                }
            }
        }
        item { Text(stringResource(R.string.vocab_topics), style = MaterialTheme.typography.titleMedium) }
        items(state.topics, key = { it.topic }) { t ->
            Card(onClick = { onOpenList(t.topic) }, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(topicName(t.topic), style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
                        Text(
                            stringResource(R.string.vocab_topic_progress, t.inNotebook, t.total),
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                    AnimatedProgressBar(
                        progress = if (t.total == 0) 0f else t.inNotebook.toFloat() / t.total,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
private fun Stat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}

private fun StudyMode.labelRes(): Int = when (this) {
    StudyMode.FLIP -> R.string.vocab_mode_flip
    StudyMode.MEANING -> R.string.vocab_mode_meaning
    StudyMode.LISTEN -> R.string.vocab_mode_listen
    StudyMode.FILL -> R.string.vocab_mode_fill
    StudyMode.TYPE -> R.string.vocab_mode_type
    StudyMode.MIXED -> R.string.vocab_mode_mixed
}
