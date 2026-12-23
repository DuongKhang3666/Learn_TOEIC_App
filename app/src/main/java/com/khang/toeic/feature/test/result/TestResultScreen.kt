package com.khang.toeic.feature.test.result

import com.khang.toeic.core.designsystem.component.animatedCount
import com.khang.toeic.core.designsystem.component.staggeredEnter
import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.feature.roadmap.domain.RoadmapLogic
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.designsystem.component.focusRes
import com.khang.toeic.core.designsystem.component.labelRes
import com.khang.toeic.core.designsystem.component.nameRes
import com.khang.toeic.core.designsystem.theme.SkillColors
import com.khang.toeic.core.scoring.ScoreLevel
import com.khang.toeic.feature.test.session.correctColor
import com.khang.toeic.feature.test.session.formatClock

@Composable
fun TestResultScreen(
    onReview: (Long) -> Unit,
    onDone: () -> Unit,
    viewModel: TestResultViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val details = state.details
    if (state.loading || details == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            if (state.loading) CircularProgressIndicator() else Text("—")
        }
        return
    }
    val attempt = details.attempt
    val total = attempt.total
    val answeredTotal = details.score.parts.sumOf { it.total }
    val correctTotal = details.score.parts.sumOf { it.correct }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(stringResource(R.string.result_title), style = MaterialTheme.typography.headlineMedium)
        Text(
            listOf(details.title, stringResource(attempt.kind.labelRes)).filter { it.isNotBlank() }.joinToString(" · "),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )

        if (attempt.kind == AttemptKind.UNIT && answeredTotal > 0) {
            val percent = Math.round(correctTotal * 100f / answeredTotal)
            val passed = percent >= RoadmapLogic.PASS_PERCENT
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = if (passed) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.errorContainer,
                ),
                modifier = Modifier.fillMaxWidth().staggeredEnter(0),
            ) {
                Text(
                    if (passed) stringResource(R.string.unit_result_pass, percent)
                    else stringResource(R.string.unit_result_fail, percent, RoadmapLogic.PASS_PERCENT),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(20.dp),
                )
            }
        }

        if (total != null) {
            val level = ScoreLevel.forTotal(total.score)
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth().staggeredEnter(1),
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(stringResource(R.string.result_estimated), style = MaterialTheme.typography.labelLarge)
                    Text(
                        stringResource(R.string.result_total, animatedCount(total.score, durationMs = 1200)),
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(stringResource(R.string.result_range, total.low, total.high), style = MaterialTheme.typography.bodyLarge)
                    if (state.isRetake) {
                        Text(
                            stringResource(R.string.result_retake_note),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                    state.calibrated?.let { cal ->
                        Text(
                            stringResource(R.string.result_calibrated, cal.score, cal.low, cal.high),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                    state.previousTotal?.let { prev ->
                        val diff = total.score - prev
                        Text(
                            when {
                                diff > 0 -> stringResource(R.string.result_compare_up, diff)
                                diff < 0 -> stringResource(R.string.result_compare_down, -diff)
                                else -> stringResource(R.string.result_compare_same)
                            },
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionCard(
                    title = stringResource(R.string.result_listening),
                    score = attempt.listeningScaled,
                    raw = attempt.listeningRaw,
                    max = attempt.listeningTotal,
                    color = SkillColors.Listening,
                    modifier = Modifier.weight(1f),
                )
                SectionCard(
                    title = stringResource(R.string.result_reading),
                    score = attempt.readingScaled,
                    raw = attempt.readingRaw,
                    max = attempt.readingTotal,
                    color = SkillColors.Reading,
                    modifier = Modifier.weight(1f),
                )
            }

            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(stringResource(R.string.result_level_now), style = MaterialTheme.typography.labelLarge)
                    Text(
                        stringResource(R.string.level_label, level.index, stringResource(level.nameRes)),
                        style = MaterialTheme.typography.titleLarge,
                    )
                    Text(stringResource(level.focusRes), style = MaterialTheme.typography.bodyMedium)
                }
            }
        } else {
            Text(
                stringResource(R.string.result_correct_count, animatedCount(correctTotal), answeredTotal),
                style = MaterialTheme.typography.headlineSmall,
            )
        }

        Card(Modifier.fillMaxWidth().staggeredEnter(3)) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(stringResource(R.string.result_by_part), style = MaterialTheme.typography.titleMedium)
                details.score.parts.forEach { part ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(stringResource(R.string.result_part_row, part.part), modifier = Modifier.widthIn(min = 64.dp).padding(end = 8.dp), softWrap = false)
                        AnimatedProgressBar(
                            progress = part.accuracy.toFloat(),
                            color = if (part.part in details.score.weakParts) MaterialTheme.colorScheme.error else correctColor(),
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            stringResource(R.string.result_part_value, part.correct, part.total),
                            modifier = Modifier.padding(start = 12.dp).widthIn(min = 48.dp),
                            softWrap = false,
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
                Text(
                    if (details.score.weakParts.isEmpty()) stringResource(R.string.result_no_weak_parts)
                    else stringResource(R.string.result_weak_parts, details.score.weakParts.joinToString { "Part $it" }),
                    style = MaterialTheme.typography.bodyMedium,
                )
                val questionCount = attempt.questionIds.size.coerceAtLeast(1)
                Text(
                    stringResource(R.string.result_time, formatClock(attempt.elapsedMs), (attempt.elapsedMs / 1000 / questionCount).toInt()),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        if (total != null) {
            Text(
                stringResource(R.string.result_disclaimer),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = { onReview(attempt.id) }, modifier = Modifier.weight(1f)) {
                Text(stringResource(R.string.result_review))
            }
            Button(onClick = onDone, modifier = Modifier.weight(1f)) {
                Text(stringResource(if (state.fromOnboarding) R.string.result_start_learning else R.string.result_home))
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    score: Int?,
    raw: Int?,
    max: Int?,
    color: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Card(modifier) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.labelLarge, color = color)
            if (score == null || raw == null || max == null) {
                Text(stringResource(R.string.result_not_tested), style = MaterialTheme.typography.titleMedium)
            } else {
                Text(stringResource(R.string.result_section_score, score), style = MaterialTheme.typography.headlineSmall)
                Text(stringResource(R.string.result_raw, raw, max), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
