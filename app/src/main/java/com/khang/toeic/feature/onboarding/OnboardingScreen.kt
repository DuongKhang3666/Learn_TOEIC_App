package com.khang.toeic.feature.onboarding

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

@Composable
fun OnboardingScreen(
    onStartPlacement: (testId: String) -> Unit,
    onSkip: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state.result) {
        when (val result = state.result) {
            is OnboardingResult.StartPlacement -> onStartPlacement(result.testId)
            OnboardingResult.Skip -> onSkip()
            null -> Unit
        }
    }
    BackHandler(enabled = state.step == OnboardingStep.PLACEMENT) { viewModel.back() }

    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        when (state.step) {
            OnboardingStep.GOAL -> GoalStep(state, viewModel)
            OnboardingStep.PLACEMENT -> PlacementStep(
                minutes = (state.placement?.durationSec ?: 1200) / 60,
                hasPlacement = state.placement != null,
                onStart = { viewModel.finish(startPlacement = true) },
                onLater = { viewModel.finish(startPlacement = false) },
            )
        }
    }
}

private val DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
private fun GoalStep(state: OnboardingUiState, viewModel: OnboardingViewModel) {
    Text(stringResource(R.string.onboarding_welcome), style = MaterialTheme.typography.headlineMedium)
    Text(stringResource(R.string.onboarding_intro), style = MaterialTheme.typography.bodyMedium)

    OutlinedTextField(
        value = state.name,
        onValueChange = viewModel::setName,
        label = { Text(stringResource(R.string.onboarding_name)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words, imeAction = ImeAction.Done),
        modifier = Modifier.fillMaxWidth(),
    )

    GoalFields(
        targetScore = state.targetScore,
        examDate = state.examDate,
        dailyMinutes = state.dailyMinutes,
        onTarget = viewModel::setTarget,
        onExamDate = viewModel::setExamDate,
        onDailyMinutes = viewModel::setDailyMinutes,
    )

    Spacer(Modifier.padding(4.dp))
    Button(onClick = viewModel::next, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.onboarding_next))
    }
}

@Composable
private fun PlacementStep(minutes: Int, hasPlacement: Boolean, onStart: () -> Unit, onLater: () -> Unit) {
    Text(stringResource(R.string.onboarding_placement_title), style = MaterialTheme.typography.headlineMedium)
    Text(stringResource(R.string.onboarding_placement_body, minutes), style = MaterialTheme.typography.bodyLarge)
    Button(onClick = onStart, enabled = hasPlacement, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.onboarding_placement_start))
    }
    OutlinedButton(onClick = onLater, modifier = Modifier.fillMaxWidth()) {
        Text(stringResource(R.string.onboarding_placement_later))
    }
}
