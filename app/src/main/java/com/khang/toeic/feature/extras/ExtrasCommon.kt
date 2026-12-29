package com.khang.toeic.feature.extras

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.khang.toeic.R
import com.khang.toeic.core.data.SetScore
import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import com.khang.toeic.core.designsystem.component.popWhen
import com.khang.toeic.core.designsystem.component.shakeWhen

/** Answer feedback colours used by every practice set (same as question options elsewhere). */
object AnswerColors {
    val Correct = Color(0xFF2E7D32)
    val Wrong = Color(0xFFC62828)
}

/** Sideways row of filter chips; [selected] is the chosen key. */
@Composable
fun <T> ChipRow(options: List<Pair<T, String>>, selected: T, onSelect: (T) -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        options.forEach { (key, label) ->
            FilterChip(selected = key == selected, onClick = { onSelect(key) }, label = { Text(label) })
        }
    }
}

/** One fixed practice set in a list: title, subtitle, best score and a "next" mark. */
@Composable
fun SetRow(
    icon: Int,
    title: String,
    subtitle: String?,
    score: SetScore?,
    isNext: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        border = if (isNext) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null,
    ) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(shape = RoundedCornerShape(12.dp), color = MaterialTheme.colorScheme.secondaryContainer) {
                Icon(painterResource(icon), null, Modifier.padding(8.dp).size(22.dp), tint = MaterialTheme.colorScheme.onSecondaryContainer)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleSmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
                if (!subtitle.isNullOrBlank()) {
                    Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                }
                if (isNext) {
                    Text(stringResource(R.string.set_next), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.width(8.dp))
            ScoreBadge(score)
        }
    }
}

@Composable
fun ScoreBadge(score: SetScore?) {
    val (bg, fg, text) = when {
        score == null -> Triple(MaterialTheme.colorScheme.surfaceContainerHighest, MaterialTheme.colorScheme.onSurfaceVariant, stringResource(R.string.set_not_done))
        score.passed -> Triple(AnswerColors.Correct.copy(alpha = 0.14f), AnswerColors.Correct, "${score.pct}%")
        else -> Triple(MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer, "${score.pct}%")
    }
    Surface(shape = RoundedCornerShape(50), color = bg) {
        Row(Modifier.padding(horizontal = 10.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            if (score?.passed == true) Icon(painterResource(R.drawable.ic_check), null, Modifier.size(14.dp), tint = fg)
            Text(text, style = MaterialTheme.typography.labelMedium, color = fg)
        }
    }
}

/** Progress through a set: "Câu 3/10" and a bar. */
@Composable
fun SetProgress(index: Int, total: Int) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(stringResource(R.string.set_question_of, index + 1, total), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
        AnimatedProgressBar(progress = if (total == 0) 0f else index.toFloat() / total, modifier = Modifier.fillMaxWidth())
    }
}

enum class OptionState { IDLE, CORRECT, WRONG, DIMMED }

/** A tappable answer; turns green / red after the learner picks. */
@Composable
fun OptionButton(text: String, state: OptionState, enabled: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val border by animateColorAsState(
        when (state) {
            OptionState.CORRECT -> AnswerColors.Correct
            OptionState.WRONG -> AnswerColors.Wrong
            else -> MaterialTheme.colorScheme.outlineVariant
        },
        label = "optionBorder",
    )
    val container = when (state) {
        OptionState.CORRECT -> AnswerColors.Correct.copy(alpha = 0.10f)
        OptionState.WRONG -> AnswerColors.Wrong.copy(alpha = 0.10f)
        else -> MaterialTheme.colorScheme.surface
    }
    Card(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .shakeWhen(state == OptionState.WRONG)
            .popWhen(state == OptionState.CORRECT, peak = 1.04f),
        colors = CardDefaults.cardColors(containerColor = container, disabledContainerColor = container),
        border = BorderStroke(if (state == OptionState.IDLE || state == OptionState.DIMMED) 1.dp else 2.dp, border),
    ) {
        Row(Modifier.padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                text,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f),
                color = if (state == OptionState.DIMMED) MaterialTheme.colorScheme.onSurfaceVariant else MaterialTheme.colorScheme.onSurface,
            )
            when (state) {
                OptionState.CORRECT -> Icon(painterResource(R.drawable.ic_check), stringResource(R.string.set_correct), tint = AnswerColors.Correct)
                OptionState.WRONG -> Icon(painterResource(R.drawable.ic_close), stringResource(R.string.set_wrong), tint = AnswerColors.Wrong)
                else -> Unit
            }
        }
    }
}

fun optionState(option: Int, picked: Int?, answer: Int): OptionState = when {
    picked == null -> OptionState.IDLE
    option == answer -> OptionState.CORRECT
    option == picked -> OptionState.WRONG
    else -> OptionState.DIMMED
}

/** Feedback under a question: "Đúng" / "Sai" plus an explanation. */
@Composable
fun FeedbackCard(correct: Boolean, lines: List<String>) {
    val color = if (correct) AnswerColors.Correct else AnswerColors.Wrong
    Card(colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Icon(painterResource(if (correct) R.drawable.ic_check else R.drawable.ic_close), null, tint = color, modifier = Modifier.size(18.dp))
                Text(stringResource(if (correct) R.string.set_correct else R.string.set_wrong), style = MaterialTheme.typography.titleSmall, color = color, fontWeight = FontWeight.SemiBold)
            }
            lines.filter { it.isNotBlank() }.forEach { Text(it, style = MaterialTheme.typography.bodyMedium) }
        }
    }
}

/** End of a set: score, best score, and what to do next. */
@Composable
fun SetResult(correct: Int, total: Int, best: SetScore?, onRetry: () -> Unit, onNext: (() -> Unit)?, onDone: () -> Unit) {
    val pct = if (total == 0) 0 else correct * 100 / total
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(stringResource(R.string.set_result_title), style = MaterialTheme.typography.titleMedium)
            Text("$pct%", style = MaterialTheme.typography.displaySmall, color = if (pct >= 70) AnswerColors.Correct else MaterialTheme.colorScheme.onSurface)
            Text(stringResource(R.string.set_result_score, correct, total), style = MaterialTheme.typography.bodyLarge)
            best?.let {
                Text(
                    stringResource(if (it.passed) R.string.set_result_pass else R.string.set_result_fail, it.best, it.total),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            if (onNext != null) Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.set_next_set)) }
            OutlinedButton(onClick = onRetry, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.set_retry)) }
            OutlinedButton(onClick = onDone, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.set_done)) }
        }
    }
}
