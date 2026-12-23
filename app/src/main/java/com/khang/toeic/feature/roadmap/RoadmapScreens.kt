package com.khang.toeic.feature.roadmap

import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.component.focusRes
import com.khang.toeic.core.designsystem.component.nameRes
import com.khang.toeic.core.designsystem.component.partNameRes
import com.khang.toeic.core.model.UnitStatus
import com.khang.toeic.core.scoring.ScoreLevel
import com.khang.toeic.feature.roadmap.domain.LevelState
import com.khang.toeic.feature.roadmap.domain.RoadmapLogic
import com.khang.toeic.feature.roadmap.domain.UnitState
import com.khang.toeic.feature.test.session.correctColor
import com.khang.toeic.feature.vocab.topicName

@Composable
fun RoadmapScreen(
    onBack: () -> Unit,
    onOpenUnit: (String) -> Unit,
    viewModel: RoadmapViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.roadmap_title), onBack) }) { padding ->
        if (state.loading) return@Scaffold
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = padding.calculateTopPadding(),
                bottom = padding.calculateBottomPadding() + 16.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            state.next?.let { next ->
                item(key = "next") {
                    Card(
                        onClick = { onOpenUnit(next.unit.id) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(stringResource(R.string.roadmap_continue), style = MaterialTheme.typography.labelLarge)
                            Text(next.unit.title, style = MaterialTheme.typography.titleMedium)
                        }
                    }
                }
            }
            items(state.levels, key = { "level${it.level}" }) { level ->
                LevelCard(level, state.currentLevel, state.targetLevel, onOpenUnit)
            }
            item {
                Text(
                    stringResource(R.string.roadmap_rule, RoadmapLogic.PASS_PERCENT),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun LevelCard(level: LevelState, current: Int, target: Int?, onOpenUnit: (String) -> Unit) {
    val scoreLevel = ScoreLevel.entries[level.level]
    val isCurrent = level.level == current
    OutlinedCard(
        colors = if (isCurrent) {
            CardDefaults.outlinedCardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        } else {
            CardDefaults.outlinedCardColors()
        },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(
                        stringResource(R.string.level_label, scoreLevel.index, stringResource(scoreLevel.nameRes)),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    Text(
                        stringResource(R.string.roadmap_level_range, scoreLevel.min, scoreLevel.max),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                if (isCurrent) Badge(stringResource(R.string.roadmap_current))
                if (level.level == target) Badge(stringResource(R.string.roadmap_target))
            }
            Text(stringResource(scoreLevel.focusRes), style = MaterialTheme.typography.bodyMedium)
            if (level.units.isEmpty()) {
                Text(
                    stringResource(R.string.roadmap_no_units),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                return@Column
            }
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                AnimatedProgressBar(
                    progress = level.percent / 100f,
                    drawStopIndicator = {},
                    modifier = Modifier.weight(1f),
                )
                Text(
                    stringResource(R.string.roadmap_level_progress, level.done, level.units.size),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
            HorizontalDivider()
            level.units.forEach { UnitRow(it, onOpenUnit) }
        }
    }
}

@Composable
private fun Badge(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 8.dp),
    )
}

@Composable
private fun UnitRow(state: UnitState, onOpenUnit: (String) -> Unit) {
    TextButton(onClick = { onOpenUnit(state.unit.id) }, modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
            StatusIcon(state.status)
            Text(
                state.unit.title,
                style = MaterialTheme.typography.bodyLarge,
                color = if (state.status == UnitStatus.LOCKED) {
                    MaterialTheme.colorScheme.onSurfaceVariant
                } else {
                    MaterialTheme.colorScheme.onSurface
                },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp),
            )
            state.bestPercent?.let { Text("$it%", style = MaterialTheme.typography.labelLarge) }
        }
    }
}

@Composable
private fun StatusIcon(status: UnitStatus) {
    val (icon, tint) = when (status) {
        UnitStatus.DONE -> R.drawable.ic_check to correctColor()
        UnitStatus.OPEN -> R.drawable.ic_play to MaterialTheme.colorScheme.primary
        UnitStatus.LOCKED -> R.drawable.ic_lock to MaterialTheme.colorScheme.outline
    }
    Icon(painterResource(icon), contentDescription = statusLabel(status), tint = tint, modifier = Modifier.size(20.dp))
}

@Composable
private fun statusLabel(status: UnitStatus): String = stringResource(
    when (status) {
        UnitStatus.DONE -> R.string.unit_status_done
        UnitStatus.OPEN -> R.string.unit_status_open
        UnitStatus.LOCKED -> R.string.unit_status_locked
    },
)

@Composable
fun UnitScreen(
    onBack: () -> Unit,
    onOpenGrammar: (String) -> Unit,
    onOpenVocab: (String) -> Unit,
    onOpenAttempt: (Long) -> Unit,
    onOpenTest: (String) -> Unit,
    viewModel: UnitViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val event by viewModel.event.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val resources = LocalResources.current
    LaunchedEffect(event) {
        val e = event ?: return@LaunchedEffect
        viewModel.eventHandled()
        when (e) {
            is UnitEvent.OpenAttempt -> onOpenAttempt(e.attemptId)
            is UnitEvent.OpenTest -> onOpenTest(e.testId)
            UnitEvent.NothingToPractice -> snackbar.showSnackbar(resources.getString(R.string.unit_nothing))
        }
    }
    val unitState = state.unit
    Scaffold(
        topBar = { BackTopBar(unitState?.unit?.title ?: "", onBack) },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        if (unitState == null) return@Scaffold
        val unit = unitState.unit
        val locked = unitState.status == UnitStatus.LOCKED
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            val level = ScoreLevel.entries[unit.level]
            Text(
                stringResource(R.string.level_label, level.index, stringResource(level.nameRes)) + " · " + statusLabel(unitState.status),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(unit.description, style = MaterialTheme.typography.bodyLarge)

            if (locked) {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(stringResource(R.string.unit_locked_body, RoadmapLogic.PASS_PERCENT), style = MaterialTheme.typography.bodyMedium)
                        OutlinedButton(onClick = viewModel::unlock) { Text(stringResource(R.string.unit_unlock)) }
                    }
                }
            }

            Step(1, stringResource(R.string.unit_step_theory)) {
                if (state.grammar.isEmpty()) {
                    Text(stringResource(R.string.unit_no_theory), style = MaterialTheme.typography.bodyMedium)
                }
                state.grammar.forEach { topic ->
                    AssistChip(onClick = { onOpenGrammar(topic.id) }, label = { Text(topic.title) })
                }
            }
            unit.vocabTopic?.let { topic ->
                Step(2, stringResource(R.string.unit_step_vocab)) {
                    AssistChip(onClick = { onOpenVocab(topic) }, label = { Text(topicName(topic)) })
                }
            }
            Step(3, stringResource(R.string.unit_step_practice)) {
                unit.practice.forEachIndexed { i, spec ->
                    val unitWord = stringResource(if (spec.part in setOf(1, 2, 5)) R.string.unit_questions else R.string.unit_sets)
                    OutlinedButton(onClick = { viewModel.startPractice(i) }, enabled = !locked, modifier = Modifier.fillMaxWidth()) {
                        Text(
                            stringResource(R.string.part_title, spec.part, stringResource(partNameRes(spec.part))) +
                                " · ${spec.count} $unitWord",
                        )
                    }
                }
            }
            Step(4, stringResource(R.string.unit_step_test)) {
                Text(stringResource(R.string.unit_test_body, RoadmapLogic.PASS_PERCENT), style = MaterialTheme.typography.bodyMedium)
                unitState.bestPercent?.let { best ->
                    Text(
                        stringResource(R.string.unit_best, best),
                        style = MaterialTheme.typography.titleSmall,
                        color = if (best >= RoadmapLogic.PASS_PERCENT) correctColor() else MaterialTheme.colorScheme.error,
                    )
                }
                Button(onClick = viewModel::startTest, enabled = !locked) { Text(stringResource(R.string.unit_start_test)) }
            }
        }
    }
}

@Composable
private fun Step(number: Int, title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("$number. $title", style = MaterialTheme.typography.titleMedium, color = Color.Unspecified)
        content()
    }
}
