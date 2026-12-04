package com.khang.toeic.feature.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.khang.toeic.R
import com.khang.toeic.core.data.TodayPlan
import com.khang.toeic.core.data.TodayTask
import com.khang.toeic.core.designsystem.component.partNameRes
import com.khang.toeic.core.model.PlanTaskType

@Composable
internal fun StreakRow(state: HomeUiState, onClick: () -> Unit) {
    val streak = state.streak
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.clickable(onClick = onClick).padding(vertical = 4.dp),
    ) {
        Icon(
            painterResource(R.drawable.ic_fire),
            contentDescription = null,
            tint = if (streak.activeToday) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline,
            modifier = Modifier.size(20.dp),
        )
        Text(stringResource(R.string.streak_days, streak.current), style = MaterialTheme.typography.titleSmall)
        if (!streak.activeToday) {
            Text(
                stringResource(R.string.streak_not_today),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
internal fun TodayCard(plan: TodayPlan, onOpen: (TodayTask) -> Unit, onDone: (TodayTask, Boolean) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(vertical = 12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Column(Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(stringResource(R.string.home_title), style = MaterialTheme.typography.titleMedium)
                val total = plan.tasks.size
                Text(
                    stringResource(R.string.today_summary, plan.doneCount, total, plan.tasks.sumOf { it.minutes }),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                LinearProgressIndicator(
                    progress = { if (total == 0) 0f else plan.doneCount.toFloat() / total },
                    drawStopIndicator = {},
                    modifier = Modifier.fillMaxWidth(),
                )
                plan.suggestedMinutes?.let {
                    Text(
                        stringResource(R.string.today_unrealistic, plan.targetScore, it),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error,
                    )
                }
            }
            plan.tasks.forEach { TaskRow(it, onOpen, onDone) }
        }
    }
}

@Composable
private fun TaskRow(task: TodayTask, onOpen: (TodayTask) -> Unit, onDone: (TodayTask, Boolean) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOpen(task) }
            .padding(end = 16.dp),
    ) {
        // Tasks completed by doing them stay ticked; others can be ticked by hand.
        Checkbox(
            checked = task.done,
            onCheckedChange = { onDone(task, it) },
            enabled = !task.progress.complete,
        )
        Column(Modifier.weight(1f)) {
            Text(
                taskLabel(task),
                style = MaterialTheme.typography.bodyLarge,
                textDecoration = if (task.done) TextDecoration.LineThrough else null,
            )
            val progress = if (task.type == PlanTaskType.MINI_TEST || task.type == PlanTaskType.FULL_TEST) {
                stringResource(R.string.today_minutes, task.minutes)
            } else {
                stringResource(R.string.today_progress, task.progress.done, task.progress.target, task.minutes)
            }
            Text(progress, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(painterResource(R.drawable.ic_chevron_right), contentDescription = stringResource(R.string.today_open))
    }
}

@Composable
private fun taskLabel(task: TodayTask): String {
    val count = task.progress.target
    val part = task.spec.part
    return when (task.type) {
        PlanTaskType.VOCAB -> stringResource(R.string.task_vocab, count)
        PlanTaskType.GRAMMAR -> stringResource(R.string.task_grammar, count)
        PlanTaskType.PRACTICE -> if (part != null) {
            stringResource(R.string.task_practice, count, part, stringResource(partNameRes(part)))
        } else {
            stringResource(R.string.task_generic)
        }
        PlanTaskType.MISTAKES -> stringResource(R.string.task_mistakes, count)
        PlanTaskType.DICTATION -> stringResource(R.string.task_dictation, count)
        PlanTaskType.SHADOWING -> stringResource(R.string.task_shadowing, count)
        PlanTaskType.SPEAKING -> stringResource(R.string.task_speaking, count)
        PlanTaskType.WRITING -> stringResource(R.string.task_writing, count)
        PlanTaskType.MINI_TEST -> stringResource(R.string.task_mini)
        PlanTaskType.FULL_TEST -> stringResource(R.string.task_full)
        else -> stringResource(R.string.task_generic)
    }
}
