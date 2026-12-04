package com.khang.toeic.feature.debug

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.content.SeedState
import com.khang.toeic.core.model.QuestionGroup

@Composable
fun DebugDataScreen(
    modifier: Modifier = Modifier,
    viewModel: DebugDataViewModel = hiltViewModel(),
) {
    val summary by viewModel.summary.collectAsStateWithLifecycle()
    val seedState by viewModel.seedState.collectAsStateWithLifecycle()
    val query by viewModel.searchQuery.collectAsStateWithLifecycle()
    val results by viewModel.searchResults.collectAsStateWithLifecycle()
    val part by viewModel.selectedPart.collectAsStateWithLifecycle()
    val preview by viewModel.partPreview.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        item { Text(stringResource(R.string.debug_title), style = MaterialTheme.typography.headlineMedium) }

        item {
            SectionCard {
                Text(stringResource(R.string.debug_content_version, summary.version?.toString() ?: "—"))
                Text(stringResource(R.string.debug_seed_state, seedState.label()))
                Button(onClick = viewModel::reseed) { Text(stringResource(R.string.debug_reseed)) }
            }
        }

        val warnings = (seedState as? SeedState.Ready)?.warnings.orEmpty()
        if (warnings.isNotEmpty()) {
            item {
                SectionCard {
                    Text(stringResource(R.string.debug_warnings), style = MaterialTheme.typography.titleMedium)
                    warnings.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall) }
                }
            }
        }

        item {
            SectionCard {
                Text(stringResource(R.string.debug_questions_by_part), style = MaterialTheme.typography.titleMedium)
                summary.questionsByPart.forEach {
                    Text(stringResource(R.string.debug_part_count, it.part, it.count))
                }
            }
        }

        item {
            SectionCard {
                Text(stringResource(R.string.debug_other_content), style = MaterialTheme.typography.titleMedium)
                Text(stringResource(R.string.debug_vocab, summary.vocabCount))
                Text(stringResource(R.string.debug_grammar_count, summary.grammarCount))
                Text(stringResource(R.string.debug_sw_count, summary.speakingCount, summary.writingCount))
                Text(stringResource(R.string.debug_units_count, summary.unitCount))
                Text(stringResource(R.string.debug_tests), style = MaterialTheme.typography.titleSmall)
                summary.tests.forEach { Text("• ${it.title} (${it.type}, ${it.durationSec / 60} phút)") }
            }
        }

        item {
            SectionCard {
                OutlinedTextField(
                    value = query,
                    onValueChange = { viewModel.searchQuery.value = it },
                    label = { Text(stringResource(R.string.debug_vocab_search)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                if (query.isNotBlank() && results.isEmpty()) {
                    Text(stringResource(R.string.debug_no_results))
                }
                results.forEach { v ->
                    Text("${v.word} ${v.ipaUs.orEmpty()} (${v.pos}) — ${v.meaningVi}")
                }
            }
        }

        item {
            Text(stringResource(R.string.debug_preview_part), style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                (1..7).forEach { p ->
                    FilterChip(
                        selected = p == part,
                        onClick = { viewModel.selectedPart.value = p },
                        label = { Text("Part $p") },
                    )
                }
            }
        }

        items(preview, key = { it.id }) { group -> GroupPreview(group) }
    }
}

@Composable
private fun SectionCard(content: @Composable () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) { content() }
    }
}

@Composable
private fun GroupPreview(group: QuestionGroup) {
    SectionCard {
        Text("${group.id} · ${group.topic} · độ khó ${group.difficulty}", style = MaterialTheme.typography.labelLarge)
        group.imageDescription?.let { Text("[Ảnh] $it", style = MaterialTheme.typography.bodySmall) }
        group.graphic?.let { g ->
            Text("[Bảng] ${g.title.orEmpty()}: ${g.columns.joinToString(" | ")}", style = MaterialTheme.typography.bodySmall)
        }
        group.transcript.forEach { Text("${it.speaker} (${it.accent}): ${it.text}", style = MaterialTheme.typography.bodySmall) }
        group.passages.forEach { Text(it.text, style = MaterialTheme.typography.bodySmall, maxLines = 6) }
        group.questions.forEach { q ->
            HorizontalDivider()
            q.stem?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
            q.options.forEachIndexed { i, opt ->
                Text("(${'A' + i}) $opt", style = MaterialTheme.typography.bodySmall)
            }
            Text(
                stringResource(R.string.debug_answer, ('A' + q.answer).toString()),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

private fun SeedState.label(): String = when (this) {
    SeedState.Idle -> "chờ"
    SeedState.Running -> "đang nạp…"
    is SeedState.Ready -> if (seededNow) "vừa nạp v$version" else "đã có v$version"
    is SeedState.Failed -> "lỗi: $message"
}
