package com.khang.toeic.feature.test.session

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.LaunchedEffect
import com.khang.toeic.core.designsystem.component.MotionMs
import com.khang.toeic.core.designsystem.component.SlideUpPanel
import com.khang.toeic.core.designsystem.component.popWhen
import com.khang.toeic.core.designsystem.component.pressScale
import com.khang.toeic.core.designsystem.component.shakeWhen
import com.khang.toeic.core.designsystem.component.rememberHaptics
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import com.khang.toeic.core.content.ContentFiles
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.theme.PassageTextStyle
import com.khang.toeic.core.model.Graphic
import com.khang.toeic.core.model.Passage
import com.khang.toeic.core.model.Question
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.TranscriptLine
import com.khang.toeic.feature.questiontools.LookupText

/* Building blocks for showing a question group, shared by the session and review screens. */

val OPTION_LETTERS = listOf("A", "B", "C", "D")

private const val PART5_BLANK = "-------"
private val PART6_MARKER = Regex("""\[\[(\d+)]]""")

@Composable
fun correctColor(): Color =
    if (MaterialTheme.colorScheme.surface.luminance() < 0.5f) Color(0xFF81C995) else Color(0xFF1E7B34)

/**
 * Photo (Part 1), graphic and reading passages of a group.
 * @param onLookup tap-to-lookup on passage words; null in exam mode.
 */
@Composable
fun GroupMaterial(
    group: QuestionGroup,
    firstNumber: Int,
    modifier: Modifier = Modifier,
    onLookup: ((String) -> Unit)? = null,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (group.imageRef != null || group.imageDescription != null) {
            PhotoCard(group.imageRef, group.imageDescription)
        }
        group.graphic?.let { GraphicTable(it) }
        group.passages.forEach { passage ->
            PassageCard(passage, if (group.part == 6) firstNumber else null, onLookup)
        }
    }
}

@Composable
private fun PhotoCard(imageRef: String?, description: String?) {
    val context = LocalContext.current
    // Real photos come from an imported photo pack; without it the written description is shown.
    val available = imageRef != null && remember(imageRef) { ContentFiles.imageAvailable(context, imageRef) }
    if (imageRef != null && (available || description == null)) {
        AsyncImage(
            model = ContentFiles.imageModel(context, imageRef),
            contentDescription = description,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 3f)
                .clip(RoundedCornerShape(12.dp)),
        )
        return
    }
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Icon(painterResource(R.drawable.ic_image), contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(stringResource(R.string.session_photo), style = MaterialTheme.typography.labelLarge)
                Text(description.orEmpty(), style = PassageTextStyle)
            }
        }
    }
}

/** Tables, schedules, price lists for "graphic" questions. Scrolls sideways if wide. */
@Composable
fun GraphicTable(graphic: Graphic, modifier: Modifier = Modifier) {
    OutlinedCard(modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            graphic.title?.let {
                Text(it, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(bottom = 8.dp))
            }
            val border = MaterialTheme.colorScheme.outlineVariant
            Column(
                Modifier
                    .horizontalScroll(rememberScrollState())
                    .border(1.dp, border),
            ) {
                // Same width for every cell of a column, sized by its longest text.
                val widths = graphic.columns.indices.map { c ->
                    val longest = (listOf(graphic.columns[c]) + graphic.rows.map { it.getOrElse(c) { "" } })
                        .maxOf { it.length }
                    (longest * 9 + 24).coerceIn(72, 220).dp
                }
                TableRow(graphic.columns, widths, header = true)
                graphic.rows.forEach { TableRow(it, widths, header = false) }
            }
        }
    }
}

@Composable
private fun TableRow(cells: List<String>, widths: List<androidx.compose.ui.unit.Dp>, header: Boolean) {
    val border = MaterialTheme.colorScheme.outlineVariant
    Row(
        Modifier.background(if (header) MaterialTheme.colorScheme.surfaceContainerHighest else Color.Transparent),
    ) {
        cells.forEachIndexed { i, cell ->
            Box(
                Modifier
                    .width(widths.getOrElse(i) { 96.dp })
                    .border(0.5.dp, border)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
            ) {
                Text(
                    cell,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = if (header) FontWeight.SemiBold else FontWeight.Normal,
                )
            }
        }
    }
}

@Composable
private fun PassageCard(passage: Passage, part6FirstNumber: Int?, onLookup: ((String) -> Unit)?) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                passage.title ?: passage.type.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
            val text = if (part6FirstNumber != null) {
                part6Text(passage.text, part6FirstNumber, MaterialTheme.colorScheme.primary)
            } else {
                AnnotatedString(passage.text)
            }
            LookupText(text, PassageTextStyle, onLookup)
        }
    }
}

/** Part 6 markers [[k]] become a numbered blank: "____(131)____". */
private fun part6Text(text: String, firstNumber: Int, color: Color): AnnotatedString = buildAnnotatedString {
    var last = 0
    PART6_MARKER.findAll(text).forEach { match ->
        append(text.substring(last, match.range.first))
        val k = match.groupValues[1].toInt()
        withStyle(SpanStyle(color = color, fontWeight = FontWeight.Bold)) {
            append(" ___(${firstNumber + k - 1})___ ")
        }
        last = match.range.last + 1
    }
    append(text.substring(last))
}

/** Transcript with the line being read highlighted, plus the Vietnamese translation. */
@Composable
fun TranscriptCard(
    lines: List<TranscriptLine>,
    translationVi: String?,
    activeLine: Int?,
    modifier: Modifier = Modifier,
    onLookup: ((String) -> Unit)? = null,
    onPlayLine: ((Int) -> Unit)? = null,
) {
    if (lines.isEmpty() && translationVi == null) return
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
        modifier = modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            if (lines.isNotEmpty()) {
                Text(stringResource(R.string.session_transcript), style = MaterialTheme.typography.labelLarge)
                lines.forEachIndexed { i, line ->
                    val active = i == activeLine
                    Row(verticalAlignment = Alignment.CenterVertically) {
                    LookupText(
                        buildAnnotatedString {
                            withStyle(SpanStyle(fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)) {
                                append("${line.speaker} (${line.accent}): ")
                            }
                            append(line.text)
                        },
                        style = PassageTextStyle,
                        onLookup = onLookup,
                        modifier = Modifier
                            .background(
                                if (active) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent,
                                RoundedCornerShape(6.dp),
                            )
                            .padding(horizontal = 4.dp, vertical = 2.dp)
                            .weight(1f),
                    )
                    if (onPlayLine != null) {
                        IconButton(onClick = { onPlayLine(i) }, modifier = Modifier.size(36.dp)) {
                            Icon(painterResource(R.drawable.ic_play), contentDescription = stringResource(R.string.session_play_line), modifier = Modifier.size(18.dp))
                        }
                    }
                    }
                }
            }
            translationVi?.let {
                Spacer(Modifier.size(4.dp))
                Text(stringResource(R.string.session_translation), style = MaterialTheme.typography.labelLarge)
                Text(it, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

/**
 * One question with its options.
 * @param hideOptionText Part 1/2: options are only heard, so just the letters are shown.
 * @param revealed show right/wrong colours and the explanation.
 * @param showVerdict with [revealed]: say whether [selected] was right (off when nothing was chosen).
 * @param onBookmark opens the bookmark/note dialog; null hides the icon.
 * @param onLookup tap-to-lookup on the stem and key words once revealed; null in exam mode.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuestionBlock(
    number: Int,
    question: Question,
    part: Int,
    selected: Int?,
    enabled: Boolean,
    revealed: Boolean,
    hideOptionText: Boolean,
    flagged: Boolean,
    onSelect: (Int) -> Unit,
    onToggleFlag: (() -> Unit)?,
    modifier: Modifier = Modifier,
    showVerdict: Boolean = true,
    bookmarked: Boolean = false,
    onBookmark: (() -> Unit)? = null,
    onLookup: ((String) -> Unit)? = null,
) {
    Column(modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(verticalAlignment = Alignment.Top) {
            Text(
                "$number.",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.width(40.dp).padding(top = 2.dp),
            )
            val stem = question.stem?.replace(PART5_BLANK, "_______")
            LookupText(
                AnnotatedString(stem ?: if (hideOptionText) stringResource(R.string.session_option_hidden) else ""),
                style = if (part >= 5) PassageTextStyle else MaterialTheme.typography.bodyLarge,
                onLookup = onLookup.takeIf { revealed && stem != null },
                modifier = Modifier.weight(1f).padding(top = 2.dp),
            )
            if (onBookmark != null) {
                IconButton(onClick = onBookmark, modifier = Modifier.size(36.dp)) {
                    Icon(
                        painterResource(if (bookmarked) R.drawable.ic_bookmark else R.drawable.ic_bookmark_outline),
                        contentDescription = stringResource(if (bookmarked) R.string.bookmark_note else R.string.bookmark_add),
                        tint = if (bookmarked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
            if (onToggleFlag != null) {
                IconButton(onClick = onToggleFlag, modifier = Modifier.size(36.dp)) {
                    Icon(
                        painterResource(if (flagged) R.drawable.ic_flag else R.drawable.ic_flag_outline),
                        contentDescription = stringResource(if (flagged) R.string.session_unflag else R.string.session_flag),
                        tint = if (flagged) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        }

        if (hideOptionText && !revealed) {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.padding(start = 40.dp)) {
                question.options.indices.forEach { i ->
                    LetterButton(OPTION_LETTERS[i], optionState(i, selected, question.answer, revealed), enabled) { onSelect(i) }
                }
            }
        } else {
            question.options.forEachIndexed { i, text ->
                OptionRow(OPTION_LETTERS[i], text, optionState(i, selected, question.answer, revealed), enabled) { onSelect(i) }
            }
        }

        // Vibrate only when the answer is revealed now, not for questions shown already answered (review).
        val revealedAtStart = remember(question.id) { revealed }
        val haptics = rememberHaptics()
        LaunchedEffect(revealed) {
            if (revealed && !revealedAtStart && showVerdict && selected != null) {
                if (selected == question.answer) haptics.correct() else haptics.wrong()
            }
        }
        Column {
            SlideUpPanel(revealed) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (showVerdict) {
                        val correct = selected == question.answer
                        Text(
                            if (correct) stringResource(R.string.session_correct)
                            else stringResource(R.string.session_wrong, OPTION_LETTERS[question.answer]),
                            color = if (correct) correctColor() else MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.titleSmall,
                        )
                    }
                    Card(
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(stringResource(R.string.session_explanation), style = MaterialTheme.typography.labelLarge)
                            Text(question.explanationVi, style = MaterialTheme.typography.bodyMedium)
                            if (question.keyVocab.isNotEmpty() && onLookup == null) {
                                Text(
                                    stringResource(R.string.session_key_vocab, question.keyVocab.joinToString(", ")),
                                    style = MaterialTheme.typography.bodySmall,
                                )
                            }
                        }
                    }
                    if (question.keyVocab.isNotEmpty() && onLookup != null) {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(start = 40.dp)) {
                            question.keyVocab.forEach { word ->
                                AssistChip(onClick = { onLookup(word) }, label = { Text(word) })
                            }
                        }
                    }
                }
            }
        }
    }
}

enum class OptionState { NORMAL, SELECTED, CORRECT, WRONG }

private fun optionState(index: Int, selected: Int?, answer: Int, revealed: Boolean): OptionState = when {
    revealed && index == answer -> OptionState.CORRECT
    revealed && index == selected -> OptionState.WRONG
    index == selected -> OptionState.SELECTED
    else -> OptionState.NORMAL
}

/** Container and border colours; they cross-fade when an option is chosen or revealed. */
@Composable
private fun optionColors(state: OptionState): Pair<Color, Color> {
    val scheme = MaterialTheme.colorScheme
    val (container, border) = when (state) {
        OptionState.NORMAL -> scheme.surface to scheme.outlineVariant
        OptionState.SELECTED -> scheme.primaryContainer to scheme.primary
        OptionState.CORRECT -> correctColor().copy(alpha = 0.16f) to correctColor()
        OptionState.WRONG -> scheme.errorContainer to scheme.error
    }
    val spec = tween<Color>(MotionMs.MEDIUM)
    return animateColorAsState(container, spec, label = "optionFill").value to animateColorAsState(border, spec, label = "optionBorder").value
}

@Composable
private fun OptionRow(letter: String, text: String, state: OptionState, enabled: Boolean, onClick: () -> Unit) {
    val (container, border) = optionColors(state)
    val interaction = remember { MutableInteractionSource() }
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = container,
        border = BorderStroke(if (state == OptionState.NORMAL) 1.dp else 2.dp, border),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 40.dp)
            .shakeWhen(state == OptionState.WRONG)
            .pressScale(interaction, pressed = 0.98f)
            .clip(RoundedCornerShape(12.dp))
            .selectable(
                selected = state == OptionState.SELECTED,
                enabled = enabled,
                role = Role.RadioButton,
                interactionSource = interaction,
                indication = LocalIndication.current,
                onClick = onClick,
            ),
    ) {
        Row(Modifier.padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            LetterBadge(letter, state)
            Spacer(Modifier.width(12.dp))
            Text(text, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun LetterButton(letter: String, state: OptionState, enabled: Boolean, onClick: () -> Unit) {
    val (container, border) = optionColors(state)
    val interaction = remember { MutableInteractionSource() }
    Surface(
        shape = CircleShape,
        color = container,
        border = BorderStroke(if (state == OptionState.NORMAL) 1.dp else 2.dp, border),
        modifier = Modifier
            .size(56.dp)
            .shakeWhen(state == OptionState.WRONG)
            .popWhen(state == OptionState.CORRECT, peak = 1.12f)
            .pressScale(interaction, pressed = 0.92f)
            .clip(CircleShape)
            .selectable(
                selected = state == OptionState.SELECTED,
                enabled = enabled,
                role = Role.RadioButton,
                interactionSource = interaction,
                indication = LocalIndication.current,
                onClick = onClick,
            ),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(letter, style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Composable
private fun LetterBadge(letter: String, state: OptionState) {
    val (_, border) = optionColors(state)
    // Grows with the text size setting so the letter stays inside the circle.
    val size = with(LocalDensity.current) { maxOf(28.dp, 24.sp.toDp()) }
    Box(
        Modifier
            .size(size)
            .popWhen(state == OptionState.CORRECT)
            .border(1.5.dp, border, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(letter, style = MaterialTheme.typography.labelLarge)
    }
}
