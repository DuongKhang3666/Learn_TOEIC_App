package com.khang.toeic.feature.listening

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.theme.SkillColors
import com.khang.toeic.feature.listening.domain.DiffKind
import com.khang.toeic.feature.listening.domain.WordDiffResult
import com.khang.toeic.feature.test.session.correctColor

internal val DRILL_SPEEDS = listOf(0.75f, 1f, 1.25f)

@Composable
internal fun SpeedRow(speed: Float, onSpeed: (Float) -> Unit, modifier: Modifier = Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier.horizontalScroll(rememberScrollState()),
    ) {
        Text(stringResource(R.string.drill_speed), style = MaterialTheme.typography.labelLarge)
        DRILL_SPEEDS.forEach { s ->
            FilterChip(
                selected = speed == s,
                onClick = { onSpeed(s) },
                label = { Text("${s}x".replace(".0x", "x")) },
            )
        }
    }
}

/** Colour for an accuracy: green when good, orange in between, red when low. */
@Composable
internal fun accuracyColor(accuracy: Float): Color = when {
    accuracy >= GOOD -> correctColor()
    accuracy >= FAIR -> SkillColors.Speaking
    else -> MaterialTheme.colorScheme.error
}

private const val GOOD = 0.85f
private const val FAIR = 0.6f

/**
 * Word-by-word diff (spec 6.6): correct words green, wrong ones red followed by what was
 * typed, missing words orange, extra words grey and struck through.
 */
@Composable
internal fun diffText(result: WordDiffResult): AnnotatedString {
    val ok = correctColor()
    val wrong = MaterialTheme.colorScheme.error
    val missing = SkillColors.Speaking
    val extra = MaterialTheme.colorScheme.outline
    return buildAnnotatedString {
        result.tokens.forEachIndexed { i, t ->
            if (i > 0) append(' ')
            when (t.kind) {
                DiffKind.CORRECT -> withStyle(SpanStyle(color = ok)) { append(t.expected) }
                DiffKind.WRONG -> {
                    withStyle(SpanStyle(color = wrong, fontWeight = FontWeight.Bold)) { append(t.expected) }
                    withStyle(SpanStyle(color = wrong, textDecoration = TextDecoration.LineThrough)) { append(" (${t.typed})") }
                }
                DiffKind.MISSING -> withStyle(SpanStyle(color = missing, fontWeight = FontWeight.Bold, textDecoration = TextDecoration.Underline)) {
                    append(t.expected)
                }
                DiffKind.EXTRA -> withStyle(SpanStyle(color = extra, textDecoration = TextDecoration.LineThrough)) { append(t.typed) }
            }
        }
    }
}

@Composable
internal fun DiffDetails(result: WordDiffResult, modifier: Modifier = Modifier) {
    val style = MaterialTheme.typography.bodySmall
    val color = MaterialTheme.colorScheme.onSurfaceVariant
    androidx.compose.foundation.layout.Column(modifier.fillMaxWidth()) {
        if (result.wrong.isNotEmpty()) {
            Text(stringResource(R.string.drill_wrong, result.wrong.joinToString { "${it.second} → ${it.first}" }), style = style, color = color)
        }
        if (result.missing.isNotEmpty()) Text(stringResource(R.string.drill_missing, result.missing.joinToString()), style = style, color = color)
        if (result.extra.isNotEmpty()) Text(stringResource(R.string.drill_extra, result.extra.joinToString()), style = style, color = color)
    }
}

internal fun percent(accuracy: Float): Int = (accuracy * 100).toInt()
