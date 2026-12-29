package com.khang.toeic.feature.vocab.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.StudyWord
import com.khang.toeic.core.model.CardState
import com.khang.toeic.feature.vocab.StatusBadge
import com.khang.toeic.feature.vocab.WordBody
import com.khang.toeic.feature.vocab.SpeakButton
import com.khang.toeic.feature.vocab.WordHeader
import com.khang.toeic.feature.vocab.topicName
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordDetailScreen(
    onBack: () -> Unit,
    onOpenConfusable: (String) -> Unit = {},
    viewModel: WordDetailViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var confirmRemove by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.back))
                    }
                },
                title = { Text(state.word?.vocab?.word.orEmpty()) },
            )
        },
    ) { padding ->
        val word = state.word ?: return@Scaffold
        val item = word.vocab
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            WordHeader(item, onSpeak = { viewModel.speak(item.word) }, big = true)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                StatusBadge(word.status)
                Text(topicName(item.topic), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            WordBody(item, onSpeakExample = viewModel::speak)
            if (state.appExamples.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(stringResource(R.string.vocab_app_examples), style = MaterialTheme.typography.titleSmall)
                    state.appExamples.forEach { ex ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("• $ex", style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                            SpeakButton { viewModel.speak(ex) }
                        }
                    }
                }
            }
            if (state.confusables.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(stringResource(R.string.confusable_with), style = MaterialTheme.typography.titleSmall)
                    state.confusables.forEach { g ->
                        androidx.compose.material3.OutlinedCard(onClick = { onOpenConfusable(g.id) }, modifier = Modifier.fillMaxWidth()) {
                            Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(painterResource(R.drawable.ic_compare), null, tint = MaterialTheme.colorScheme.tertiary)
                                Column(Modifier.weight(1f).padding(start = 10.dp)) {
                                    Text(g.title, style = MaterialTheme.typography.titleSmall)
                                    Text(g.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Icon(painterResource(R.drawable.ic_chevron_right), null)
                            }
                        }
                    }
                }
            }
            CardInfo(word)
            if (word.card == null) {
                Button(onClick = viewModel::add, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.vocab_add_word)) }
            } else {
                OutlinedButton(onClick = { confirmRemove = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.vocab_remove_word))
                }
            }
        }
    }

    if (confirmRemove) {
        AlertDialog(
            onDismissRequest = { confirmRemove = false },
            title = { Text(stringResource(R.string.vocab_remove_title)) },
            text = { Text(stringResource(R.string.vocab_remove_body)) },
            confirmButton = {
                TextButton(onClick = {
                    confirmRemove = false
                    viewModel.remove()
                }) { Text(stringResource(R.string.vocab_remove_word)) }
            },
            dismissButton = { TextButton(onClick = { confirmRemove = false }) { Text(stringResource(R.string.cancel)) } },
        )
    }
}

private val DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

@Composable
private fun CardInfo(word: StudyWord) {
    val card = word.card ?: return
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(stringResource(R.string.vocab_card_title), style = MaterialTheme.typography.titleSmall)
            if (card.state != CardState.NEW) {
                val due = Instant.ofEpochMilli(card.dueAt).atZone(ZoneId.systemDefault()).format(DATE)
                Text(stringResource(R.string.vocab_card_due, due), style = MaterialTheme.typography.bodyMedium)
                Text(
                    stringResource(
                        R.string.vocab_card_stats,
                        if (card.state == CardState.LEARNING) "–" else "%.1f".format(card.intervalDays),
                        card.reps, card.lapses, "%.2f".format(card.ease)),
                    style = MaterialTheme.typography.bodyMedium,
                )
            } else {
                Text(stringResource(R.string.vocab_card_not_started), style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
