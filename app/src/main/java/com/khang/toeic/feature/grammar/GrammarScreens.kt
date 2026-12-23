package com.khang.toeic.feature.grammar

import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.feature.test.session.correctColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BackBar(title: String, onBack: () -> Unit) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.back))
            }
        },
        title = { Text(title) },
    )
}

@Composable
fun GrammarListScreen(
    onBack: () -> Unit,
    onOpenTopic: (String) -> Unit,
    viewModel: GrammarListViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackBar(stringResource(R.string.grammar_title), onBack) }) { padding ->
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
                Text(
                    stringResource(R.string.grammar_intro),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            items(state.topics, key = { it.topic.id }) { item ->
                Card(onClick = { onOpenTopic(item.topic.id) }, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(item.topic.title, style = MaterialTheme.typography.titleMedium)
                        Text(
                            stringResource(R.string.grammar_topic_meta, item.topic.level, item.exercises),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        AccuracyLine(item)
                    }
                }
            }
        }
    }
}

@Composable
private fun AccuracyLine(item: GrammarTopicItem) {
    val acc = item.accuracy
    if (acc == null || acc.answered == 0) {
        Text(stringResource(R.string.grammar_not_practiced), style = MaterialTheme.typography.bodyMedium)
        return
    }
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        AnimatedProgressBar(
            progress = acc.correct.toFloat() / acc.answered,
            color = if (acc.percent >= GOOD_ACCURACY) correctColor() else MaterialTheme.colorScheme.error,
            modifier = Modifier.weight(1f),
        )
        Text(
            stringResource(R.string.grammar_accuracy, acc.percent, acc.correct, acc.answered),
            style = MaterialTheme.typography.labelLarge,
        )
    }
}

private const val GOOD_ACCURACY = 70

@Composable
fun GrammarLessonScreen(
    onBack: () -> Unit,
    onStarted: (attemptId: Long) -> Unit,
    viewModel: GrammarLessonViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val resources = LocalResources.current
    LaunchedEffect(state.startedAttemptId) {
        state.startedAttemptId?.let {
            viewModel.onNavigated()
            onStarted(it)
        }
    }
    LaunchedEffect(state.nothingToPractice) {
        if (state.nothingToPractice) {
            viewModel.messageShown()
            snackbar.showSnackbar(resources.getString(R.string.grammar_no_exercises))
        }
    }
    val item = state.item
    Scaffold(
        topBar = { BackBar(item?.topic?.title.orEmpty(), onBack) },
        snackbarHost = { SnackbarHost(snackbar) },
        bottomBar = {
            if (item != null && item.exercises > 0) {
                Button(
                    onClick = viewModel::practice,
                    enabled = !state.starting,
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp),
                ) { Text(stringResource(R.string.grammar_practice)) }
            }
        },
    ) { padding ->
        if (item == null) return@Scaffold
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(stringResource(R.string.grammar_your_result), style = MaterialTheme.typography.titleSmall)
                    AccuracyLine(item)
                }
            }
            MarkdownView(item.topic.contentMd)
        }
    }
}
