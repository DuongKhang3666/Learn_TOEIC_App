package com.khang.toeic.feature.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.scoring.RealScore
import com.khang.toeic.core.scoring.RealScoreSource
import com.khang.toeic.core.scoring.SectionCorrection

/** Weakness #4: enter real TOEIC scores so the app's estimates can be corrected. */
@Composable
fun CalibrationScreen(onBack: () -> Unit, viewModel: CalibrationViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    Scaffold(topBar = { BackTopBar(stringResource(R.string.calib_title), onBack) }) { padding ->
        if (state.loading) return@Scaffold
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(stringResource(R.string.calib_intro), style = MaterialTheme.typography.bodyMedium)
            Summary(state)
            AddForm(state, viewModel::add)
            if (state.scores.isNotEmpty()) {
                Text(stringResource(R.string.calib_entered), style = MaterialTheme.typography.titleMedium)
                state.scores.reversed().forEach { s ->
                    val pair = state.calibration.pairs.firstOrNull { it.real == s }
                    ScoreRow(s, pair?.app?.let { (it.listening ?: 5) + (it.reading ?: 5) }, onRemove = { viewModel.remove(s) })
                }
            }
        }
    }
}

@Composable
private fun Summary(state: CalibrationUiState) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(stringResource(R.string.calib_status), style = MaterialTheme.typography.labelLarge)
            val cal = state.calibration
            if (!cal.active) {
                Text(
                    stringResource(if (state.scores.isEmpty()) R.string.calib_none else R.string.calib_no_pair),
                    style = MaterialTheme.typography.bodyMedium,
                )
            } else {
                CorrectionLine(stringResource(R.string.result_listening), cal.listening)
                CorrectionLine(stringResource(R.string.result_reading), cal.reading)
                Text(stringResource(R.string.calib_applied), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun CorrectionLine(section: String, c: SectionCorrection?) {
    if (c == null) return
    val shift = c.shiftAt(TYPICAL_SECTION_SCORE)
    Text(
        stringResource(R.string.calib_line, section, if (shift >= 0) "+$shift" else "$shift", c.margin, c.pairs),
        style = MaterialTheme.typography.bodyLarge,
    )
}

@Composable
private fun AddForm(state: CalibrationUiState, onAdd: (RealScoreInput, RealScoreSource) -> Unit) {
    var date by rememberSaveable { mutableStateOf(state.today.toString()) }
    var listening by rememberSaveable { mutableStateOf("") }
    var reading by rememberSaveable { mutableStateOf("") }
    var source by rememberSaveable { mutableStateOf(RealScoreSource.OFFICIAL_EXAM) }
    val input = RealScoreInput.parse(date, listening, reading, state.today)
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(stringResource(R.string.calib_add), style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = date, onValueChange = { date = it }, singleLine = true,
                label = { Text(stringResource(R.string.calib_date)) },
                isError = date.isNotBlank() && input.date == null,
                modifier = Modifier.fillMaxWidth(),
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ScoreField(listening, { listening = it }, stringResource(R.string.result_listening), input.listening == null, Modifier.weight(1f))
                ScoreField(reading, { reading = it }, stringResource(R.string.result_reading), input.reading == null, Modifier.weight(1f))
            }
            Text(stringResource(R.string.calib_source), style = MaterialTheme.typography.titleSmall)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                RealScoreSource.entries.forEach { s ->
                    FilterChip(selected = s == source, onClick = { source = s }, label = { Text(stringResource(sourceLabel(s))) })
                }
            }
            Button(
                onClick = { onAdd(input, source); listening = ""; reading = "" },
                enabled = input.valid,
            ) { Text(stringResource(R.string.calib_save)) }
            Text(stringResource(R.string.calib_hint), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ScoreField(value: String, onChange: (String) -> Unit, label: String, invalid: Boolean, modifier: Modifier) {
    OutlinedTextField(
        value = value, onValueChange = { onChange(it.filter(Char::isDigit).take(3)) }, singleLine = true,
        label = { Text(label) },
        isError = value.isNotEmpty() && invalid,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = modifier,
    )
}

@Composable
private fun ScoreRow(score: RealScore, appTotal: Int?, onRemove: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 4.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(
                    stringResource(R.string.calib_row, score.total, score.listening, score.reading),
                    style = MaterialTheme.typography.titleSmall,
                )
                Text(
                    "${score.date} · ${stringResource(sourceLabel(score.source))}",
                    style = MaterialTheme.typography.bodySmall,
                )
                Text(
                    if (appTotal != null) stringResource(R.string.calib_row_app, appTotal) else stringResource(R.string.calib_row_unpaired),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            TextButton(onClick = onRemove) { Text(stringResource(R.string.calib_delete)) }
        }
    }
}

private fun sourceLabel(s: RealScoreSource) = when (s) {
    RealScoreSource.OFFICIAL_EXAM -> R.string.calib_source_exam
    RealScoreSource.ETS_BOOK -> R.string.calib_source_ets
    RealScoreSource.OTHER -> R.string.calib_source_other
}

private const val TYPICAL_SECTION_SCORE = 300
