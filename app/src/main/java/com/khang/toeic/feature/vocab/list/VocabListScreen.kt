package com.khang.toeic.feature.vocab.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.StudyWord
import com.khang.toeic.feature.vocab.StatusBadge
import com.khang.toeic.feature.vocab.topicName

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabListScreen(
    onBack: () -> Unit,
    onOpenWord: (String) -> Unit,
    viewModel: VocabListViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val resources = LocalResources.current
    LaunchedEffect(state.addedMessage) {
        state.addedMessage?.let {
            viewModel.messageShown()
            snackbar.showSnackbar(resources.getString(R.string.vocab_topic_added, it))
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.back))
                    }
                },
                title = { Text(state.topic?.let { topicName(it) } ?: stringResource(R.string.vocab_notebook)) },
            )
        },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = padding.calculateTopPadding(),
                bottom = padding.calculateBottomPadding() + 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            item {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = viewModel::setQuery,
                    singleLine = true,
                    label = { Text(stringResource(R.string.vocab_search)) },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            item {
                val filters = if (state.topic == null) {
                    listOf(ListFilter.IN_NOTEBOOK, ListFilter.NEW, ListFilter.LEARNING, ListFilter.KNOWN, ListFilter.LEECH, ListFilter.UNSTARTED, ListFilter.ALL)
                } else {
                    listOf(ListFilter.ALL, ListFilter.UNSTARTED, ListFilter.NEW, ListFilter.LEARNING, ListFilter.KNOWN)
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(filters) { f ->
                        FilterChip(selected = state.filter == f, onClick = { viewModel.setFilter(f) }, label = { Text(stringResource(f.labelRes())) })
                    }
                }
            }
            if (state.topicUnstarted > 0) {
                item {
                    FilledTonalButton(onClick = viewModel::addTopic, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(R.string.vocab_add_topic, state.topicUnstarted))
                    }
                }
            }
            if (!state.loading && state.words.isEmpty()) {
                item {
                    Text(
                        stringResource(R.string.vocab_list_empty),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 24.dp),
                    )
                }
            }
            items(state.words, key = { it.vocab.id }) { word ->
                WordRow(word, onClick = { onOpenWord(word.vocab.id) }, onAdd = { viewModel.add(word) })
            }
        }
    }
}

@Composable
private fun WordRow(word: StudyWord, onClick: () -> Unit, onAdd: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(word.vocab.word, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(word.vocab.pos, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    StatusBadge(word.status)
                }
                Text(word.vocab.meaningVi, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }
            // Removing (and losing the review history) is only offered on the word screen, with a confirmation.
            IconButton(onClick = onAdd, enabled = word.card == null) {
                Icon(
                    painterResource(if (word.card == null) R.drawable.ic_add else R.drawable.ic_check),
                    contentDescription = stringResource(if (word.card == null) R.string.vocab_add_word else R.string.vocab_remove_word),
                )
            }
        }
    }
}

private fun ListFilter.labelRes(): Int = when (this) {
    ListFilter.ALL -> R.string.vocab_filter_all
    ListFilter.IN_NOTEBOOK -> R.string.vocab_filter_notebook
    ListFilter.NEW -> R.string.word_status_new
    ListFilter.LEARNING -> R.string.word_status_learning
    ListFilter.KNOWN -> R.string.word_status_known
    ListFilter.UNSTARTED -> R.string.word_status_unstarted
    ListFilter.LEECH -> R.string.vocab_filter_leech
}
