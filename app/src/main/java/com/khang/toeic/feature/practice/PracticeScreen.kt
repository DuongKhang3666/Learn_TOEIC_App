package com.khang.toeic.feature.practice

import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import androidx.compose.foundation.clickable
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.partNameRes
import com.khang.toeic.core.designsystem.theme.SkillColors
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.feature.test.ResumeCard

@Composable
fun PracticeScreen(
    onOpenPart: (Int) -> Unit,
    onOpenMistakes: () -> Unit,
    onOpenBookmarks: () -> Unit,
    onOpenGrammar: () -> Unit,
    onOpenDrills: (DrillMode) -> Unit,
    onOpenSw: (SwSkill) -> Unit,
    onResume: (Long) -> Unit,
    /** Opens an extra practice screen by guide target key (vocab_quiz, confusables, errors, builder, roleplay). */
    onOpenExtra: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: PracticeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { Text(stringResource(R.string.practice_title), style = MaterialTheme.typography.headlineMedium) }

        state.inProgress?.let { attempt ->
            item(key = "resume") { ResumeCard(attempt, null, onResume) }
        }

        item { SectionHeader(stringResource(R.string.practice_tools)) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ToolCard(
                    icon = R.drawable.ic_error_book,
                    title = stringResource(R.string.practice_mistakes),
                    subtitle = stringResource(R.string.practice_mistakes_count, state.openMistakes),
                    tint = MaterialTheme.colorScheme.error,
                    onClick = onOpenMistakes,
                    modifier = Modifier.weight(1f),
                )
                ToolCard(
                    icon = R.drawable.ic_bookmark,
                    title = stringResource(R.string.practice_bookmarks),
                    subtitle = stringResource(R.string.practice_bookmarks_count, state.bookmarks),
                    tint = MaterialTheme.colorScheme.primary,
                    onClick = onOpenBookmarks,
                    modifier = Modifier.weight(1f),
                )
                ToolCard(
                    icon = R.drawable.ic_note,
                    title = stringResource(R.string.grammar_title),
                    subtitle = stringResource(R.string.practice_grammar_count, state.grammarTopics),
                    tint = MaterialTheme.colorScheme.tertiary,
                    onClick = onOpenGrammar,
                    modifier = Modifier.weight(1f),
                )
            }
        }

        item { SectionHeader(stringResource(R.string.practice_words_grammar)) }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ToolCard(
                        icon = R.drawable.ic_quiz,
                        title = stringResource(R.string.vocab_quiz_title),
                        subtitle = stringResource(R.string.vocab_quiz_sub),
                        tint = MaterialTheme.colorScheme.primary,
                        onClick = { onOpenExtra("vocab_quiz") },
                        modifier = Modifier.weight(1f),
                    )
                    ToolCard(
                        icon = R.drawable.ic_compare,
                        title = stringResource(R.string.confusables_title),
                        subtitle = stringResource(R.string.practice_confusables_sub),
                        tint = MaterialTheme.colorScheme.tertiary,
                        onClick = { onOpenExtra("confusables") },
                        modifier = Modifier.weight(1f),
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    ToolCard(
                        icon = R.drawable.ic_spellcheck,
                        title = stringResource(R.string.errors_title),
                        subtitle = stringResource(R.string.practice_errors_sub),
                        tint = MaterialTheme.colorScheme.error,
                        onClick = { onOpenExtra("errors") },
                        modifier = Modifier.weight(1f),
                    )
                    ToolCard(
                        icon = R.drawable.ic_puzzle,
                        title = stringResource(R.string.builder_title),
                        subtitle = stringResource(R.string.practice_builder_sub),
                        tint = SkillColors.Reading,
                        onClick = { onOpenExtra("builder") },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        item { SectionHeader(stringResource(R.string.practice_listening)) }
        items(state.parts.filter { it.part <= 4 }, key = { "p${it.part}" }) { PartCard(it, SkillColors.Listening, onOpenPart) }
        item { SectionHeader(stringResource(R.string.practice_drills)) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ToolCard(
                    icon = R.drawable.ic_keyboard,
                    title = stringResource(R.string.drill_dictation_title),
                    subtitle = stringResource(R.string.practice_dictation_sub),
                    tint = SkillColors.Listening,
                    onClick = { onOpenDrills(DrillMode.DICTATION) },
                    modifier = Modifier.weight(1f),
                )
                ToolCard(
                    icon = R.drawable.ic_mic,
                    title = stringResource(R.string.drill_shadowing_title),
                    subtitle = stringResource(R.string.practice_shadowing_sub),
                    tint = SkillColors.Speaking,
                    onClick = { onOpenDrills(DrillMode.SHADOWING) },
                    modifier = Modifier.weight(1f),
                )
                ToolCard(
                    icon = R.drawable.ic_forum,
                    title = stringResource(R.string.roleplay_title),
                    subtitle = stringResource(R.string.practice_roleplay_sub),
                    tint = SkillColors.Speaking,
                    onClick = { onOpenExtra("roleplay") },
                    modifier = Modifier.weight(1f),
                )
            }
        }
        item { SectionHeader(stringResource(R.string.practice_reading)) }
        items(state.parts.filter { it.part >= 5 }, key = { "p${it.part}" }) { PartCard(it, SkillColors.Reading, onOpenPart) }

        item { SectionHeader(stringResource(R.string.practice_sw)) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                ToolCard(
                    icon = R.drawable.ic_mic,
                    title = stringResource(R.string.sw_speaking),
                    subtitle = stringResource(R.string.practice_speaking_sub),
                    tint = SkillColors.Speaking,
                    onClick = { onOpenSw(SwSkill.SPEAKING) },
                    modifier = Modifier.weight(1f),
                )
                ToolCard(
                    icon = R.drawable.ic_keyboard,
                    title = stringResource(R.string.sw_writing),
                    subtitle = stringResource(R.string.practice_writing_sub),
                    tint = SkillColors.Writing,
                    onClick = { onOpenSw(SwSkill.WRITING) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(text, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 4.dp))
}

@Composable
private fun ToolCard(
    icon: Int,
    title: String,
    subtitle: String,
    tint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(modifier.clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(painterResource(icon), contentDescription = null, tint = tint)
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun PartCard(progress: PartProgress, color: Color, onOpen: (Int) -> Unit) {
    val enabled = progress.total > 0
    Card(
        colors = CardDefaults.cardColors(),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = enabled) { onOpen(progress.part) },
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(
                "${progress.part}",
                style = MaterialTheme.typography.headlineSmall,
                color = color,
                modifier = Modifier.padding(end = 16.dp),
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    stringResource(R.string.part_title, progress.part, stringResource(partNameRes(progress.part))),
                    style = MaterialTheme.typography.titleSmall,
                )
                AnimatedProgressBar(
                    progress = if (progress.total == 0) 0f else progress.answered.toFloat() / progress.total,
                    color = color,
                    trackColor = color.copy(alpha = 0.15f),
                    drawStopIndicator = {},
                    modifier = Modifier.fillMaxWidth(),
                )
                Text(
                    stringResource(R.string.practice_part_progress, progress.answered, progress.total),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Icon(
                painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                modifier = Modifier.padding(start = 8.dp).size(24.dp),
            )
        }
    }
}
