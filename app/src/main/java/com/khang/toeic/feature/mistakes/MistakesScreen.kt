package com.khang.toeic.feature.mistakes

import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.MistakeItem
import com.khang.toeic.core.designsystem.component.partNameRes
import com.khang.toeic.core.designsystem.component.skillTagRes
import com.khang.toeic.core.designsystem.component.trapTagRes
import com.khang.toeic.core.model.MistakeStatus
import com.khang.toeic.feature.test.session.correctColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MistakesScreen(
    onBack: () -> Unit,
    onOpenQuestion: (String) -> Unit,
    onStarted: (attemptId: Long) -> Unit,
    viewModel: MistakesViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.startedAttemptId) {
        state.startedAttemptId?.let {
            viewModel.onNavigated()
            onStarted(it)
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
                title = { Text(stringResource(R.string.mistakes_title)) },
            )
        },
        bottomBar = {
            if (state.openCount > 0) {
                Button(
                    onClick = viewModel::redo,
                    enabled = !state.starting,
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(16.dp),
                ) { Text(stringResource(R.string.mistakes_redo, state.openCount)) }
            }
        },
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
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.mistakes_group_by), style = MaterialTheme.typography.labelLarge)
                    MistakeGrouping.entries.forEach { g ->
                        FilterChip(
                            selected = state.grouping == g,
                            onClick = { viewModel.setGrouping(g) },
                            label = {
                                Text(
                                    stringResource(
                                        when (g) {
                                            MistakeGrouping.PART -> R.string.mistakes_by_part
                                            MistakeGrouping.SKILL -> R.string.mistakes_by_skill
                                            MistakeGrouping.TRAP -> R.string.mistakes_by_trap
                                        },
                                    ),
                                )
                            },
                        )
                    }
                }
            }
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(stringResource(R.string.mistakes_show_fixed), modifier = Modifier.weight(1f))
                    Switch(checked = state.includeFixed, onCheckedChange = viewModel::setIncludeFixed)
                }
            }
            item {
                Text(
                    stringResource(R.string.mistakes_rule),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (!state.loading && state.items.isEmpty()) {
                item {
                    Text(
                        stringResource(R.string.mistakes_empty),
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(top = 24.dp),
                    )
                }
            }
            state.sections.forEach { (key, items) ->
                item(key = "h-${state.grouping}-$key") {
                    Text(
                        "${sectionLabel(state.grouping, key)} (${items.size})",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                }
                items(items, key = { "${state.grouping}-$key-${it.questionId}" }) { item ->
                    MistakeRow(item) { onOpenQuestion(item.questionId) }
                }
            }
        }
    }
}

@Composable
private fun sectionLabel(grouping: MistakeGrouping, key: String): String = when (grouping) {
    MistakeGrouping.PART -> stringResource(R.string.part_title, key.toInt(), stringResource(partNameRes(key.toInt())))
    MistakeGrouping.SKILL -> skillTagRes(key.ifEmpty { null })?.let { stringResource(it) } ?: key
    MistakeGrouping.TRAP -> trapTagRes(key.ifEmpty { null })?.let { stringResource(it) } ?: key.replace('_', ' ')
}

@Composable
private fun MistakeRow(item: MistakeItem, onClick: () -> Unit) {
    Card(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(item.preview, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Part ${item.part}", style = MaterialTheme.typography.labelMedium)
                Text(
                    stringResource(R.string.mistakes_wrong_times, item.wrongCount),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.error,
                )
                if (item.status == MistakeStatus.FIXED) {
                    Text(stringResource(R.string.mistakes_fixed), style = MaterialTheme.typography.labelMedium, color = correctColor())
                } else if (item.correctStreak > 0) {
                    Text(stringResource(R.string.mistakes_streak, item.correctStreak), style = MaterialTheme.typography.labelMedium)
                }
                if (item.status == MistakeStatus.OPEN) {
                    val now = System.currentTimeMillis()
                    Text(
                        if (item.nextReviewAt <= now) stringResource(R.string.mistakes_due_now)
                        else stringResource(
                            R.string.mistakes_next_review,
                            java.time.Instant.ofEpochMilli(item.nextReviewAt).atZone(java.time.ZoneId.systemDefault())
                                .toLocalDate().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM")),
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
    }
}
