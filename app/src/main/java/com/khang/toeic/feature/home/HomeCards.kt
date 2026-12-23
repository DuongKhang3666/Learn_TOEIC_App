package com.khang.toeic.feature.home

import androidx.compose.animation.core.Animatable
import androidx.compose.runtime.LaunchedEffect
import com.khang.toeic.core.designsystem.component.MotionEasing
import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import java.time.format.TextStyle
import java.util.Locale
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.MotionMs
import com.khang.toeic.core.designsystem.component.pressScale
import com.khang.toeic.core.designsystem.component.rememberReducedMotion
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

/** Today at a glance: minutes vs. the daily goal, the last 7 days, and one button to keep going. */
@Composable
internal fun HeroCard(state: HomeUiState, onContinue: () -> Unit, onOpenStats: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                modifier = Modifier.clickable(onClick = onOpenStats),
            ) {
                val goal = state.dailyMinutes.coerceAtLeast(1)
                GoalRing(state.todayMinutes.toFloat() / goal) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("${state.todayMinutes}", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text(stringResource(R.string.home_ring_of, goal), style = MaterialTheme.typography.labelSmall)
                    }
                }
                Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        if (state.todayMinutes >= goal) stringResource(R.string.home_goal_done)
                        else stringResource(R.string.home_goal_left, goal - state.todayMinutes),
                        style = MaterialTheme.typography.titleMedium,
                    )
                    WeekStrip(state.week)
                }
            }
            val pressed = remember { MutableInteractionSource() }
            Button(
                onClick = onContinue,
                interactionSource = pressed,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .pressScale(pressed),
            ) {
                Text(stringResource(R.string.home_continue), style = MaterialTheme.typography.titleMedium)
            }
        }
    }
}

/** Circular progress toward the daily goal; fills in when the screen opens. */
@Composable
private fun GoalRing(fraction: Float, content: @Composable () -> Unit) {
    val reduced = rememberReducedMotion()
    val target = fraction.coerceIn(0f, 1f)
    val ring = remember { Animatable(if (reduced) target else 0f) }
    LaunchedEffect(target, reduced) {
        if (reduced) ring.snapTo(target) else ring.animateTo(target, tween(MotionMs.LONG * 3, easing = MotionEasing.EmphasizedDecelerate))
    }
    val shown = ring.value
    val track = MaterialTheme.colorScheme.surface.copy(alpha = 0.6f)
    val fill = MaterialTheme.colorScheme.primary
    Box(Modifier.size(96.dp), contentAlignment = Alignment.Center) {
        Canvas(Modifier.size(96.dp)) {
            val stroke = 10.dp.toPx()
            val inset = stroke / 2
            val arc = Size(size.width - stroke, size.height - stroke)
            drawArc(track, -90f, 360f, false, Offset(inset, inset), arc, style = Stroke(stroke))
            if (shown > 0f) {
                drawArc(fill, -90f, 360f * shown, false, Offset(inset, inset), arc, style = Stroke(stroke, cap = StrokeCap.Round))
            }
        }
        content()
    }
}

/** Seven dots, Monday-style initials underneath; filled = studied that day. */
@Composable
private fun WeekStrip(days: List<DayActivity>) {
    val vi = Locale.forLanguageTag("vi")
    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
        days.forEachIndexed { i, d ->
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                val today = i == days.lastIndex
                Box(
                    Modifier
                        .size(if (today) 18.dp else 14.dp)
                        .clip(CircleShape)
                        .background(
                            if (d.active) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                        ),
                )
                Text(
                    d.date.dayOfWeek.getDisplayName(TextStyle.NARROW, vi),
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = if (today) FontWeight.Bold else FontWeight.Normal,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

/** A big number and a label; tapping it opens that list. */
@Composable
internal fun ShortcutTile(count: Int, label: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val pressed = remember { MutableInteractionSource() }
    Card(
        onClick = onClick,
        interactionSource = pressed,
        modifier = modifier.pressScale(pressed),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text("$count", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.bodyMedium)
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
                AnimatedProgressBar(
                    progress = if (total == 0) 0f else plan.doneCount.toFloat() / total,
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
