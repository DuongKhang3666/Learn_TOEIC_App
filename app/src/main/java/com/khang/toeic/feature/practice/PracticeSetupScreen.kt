package com.khang.toeic.feature.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.DifficultyFilter
import com.khang.toeic.core.data.PracticeSource
import com.khang.toeic.core.designsystem.component.partNameRes

private val COUNT_OPTIONS = listOf(5, 10, 20, null)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun PracticeSetupScreen(
    onBack: () -> Unit,
    onStarted: (attemptId: Long) -> Unit,
    viewModel: PracticeSetupViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.startedAttemptId) {
        state.startedAttemptId?.let {
            viewModel.onNavigated()
            onStarted(it)
        }
    }
    val filter = state.filter

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.back))
                    }
                },
                title = { Text(stringResource(R.string.part_title, state.part, stringResource(partNameRes(state.part)))) },
            )
        },
        bottomBar = {
            Column(
                Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    if (state.matchingQuestions == 0 && !state.loading) stringResource(R.string.practice_setup_none)
                    else stringResource(R.string.practice_setup_matching, state.matchingQuestions),
                    style = MaterialTheme.typography.bodyMedium,
                )
                Button(
                    onClick = viewModel::start,
                    enabled = !state.loading && !state.starting && state.matchingQuestions > 0,
                    modifier = Modifier.fillMaxWidth(),
                ) { Text(stringResource(R.string.practice_setup_start)) }
            }
        },
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                stringResource(R.string.practice_setup_hint),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Label(stringResource(R.string.practice_setup_count))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                COUNT_OPTIONS.forEach { count ->
                    FilterChip(
                        selected = filter.questionCount == count,
                        onClick = { viewModel.setCount(count) },
                        label = { Text(count?.toString() ?: stringResource(R.string.practice_setup_all)) },
                    )
                }
            }

            com.khang.toeic.core.data.ReadingPace.TARGET_SEC[state.part]?.let { sec ->
                androidx.compose.foundation.layout.Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.practice_setup_timed), style = MaterialTheme.typography.titleSmall)
                        Text(
                            stringResource(R.string.practice_setup_timed_hint, sec),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    androidx.compose.material3.Switch(checked = state.timed, onCheckedChange = viewModel::setTimed)
                }
            }

            Label(stringResource(R.string.practice_setup_source))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PracticeSource.entries.forEach { source ->
                    FilterChip(
                        selected = filter.source == source,
                        onClick = { viewModel.setSource(source) },
                        label = {
                            Text(
                                when (source) {
                                    PracticeSource.ALL -> stringResource(R.string.source_all)
                                    PracticeSource.UNSEEN -> stringResource(R.string.source_unseen)
                                    PracticeSource.MISTAKES ->
                                        stringResource(R.string.source_mistakes) + " (${state.openMistakesInPart})"
                                },
                            )
                        },
                    )
                }
            }

            Label(stringResource(R.string.practice_setup_difficulty))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                DifficultyFilter.entries.forEach { difficulty ->
                    FilterChip(
                        selected = filter.difficulty == difficulty,
                        onClick = { viewModel.setDifficulty(difficulty) },
                        label = {
                            Text(
                                stringResource(
                                    when (difficulty) {
                                        DifficultyFilter.ALL -> R.string.difficulty_all
                                        DifficultyFilter.EASY -> R.string.difficulty_easy
                                        DifficultyFilter.MEDIUM -> R.string.difficulty_medium
                                        DifficultyFilter.HARD -> R.string.difficulty_hard
                                    },
                                ),
                            )
                        },
                    )
                }
            }

            if (state.topics.size > 1) {
                Label(stringResource(R.string.practice_setup_topic))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = filter.topic == null,
                        onClick = { viewModel.setTopic(null) },
                        label = { Text(stringResource(R.string.practice_setup_all)) },
                    )
                    state.topics.forEach { topic ->
                        FilterChip(
                            selected = filter.topic == topic,
                            onClick = { viewModel.setTopic(topic) },
                            label = { Text(topic.replace('_', ' ')) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Label(text: String) {
    Text(text, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(top = 4.dp))
}
