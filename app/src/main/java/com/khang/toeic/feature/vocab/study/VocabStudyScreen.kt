package com.khang.toeic.feature.vocab.study

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import com.khang.toeic.core.designsystem.component.popWhen
import com.khang.toeic.core.designsystem.component.shakeWhen
import com.khang.toeic.core.designsystem.component.sharedAxisDistance
import com.khang.toeic.core.designsystem.component.sharedAxisX
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.AnswerHaptics
import com.khang.toeic.core.designsystem.component.MotionMs
import com.khang.toeic.core.designsystem.component.SlideUpPanel
import com.khang.toeic.core.designsystem.component.pressScale
import com.khang.toeic.core.designsystem.component.rememberReducedMotion
import com.khang.toeic.core.srs.Rating
import com.khang.toeic.feature.test.session.correctColor
import com.khang.toeic.feature.vocab.WordBody
import com.khang.toeic.feature.vocab.WordHeader
import com.khang.toeic.feature.vocab.intervalLabel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VocabStudyScreen(
    onBack: () -> Unit,
    viewModel: VocabStudyViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_close), contentDescription = stringResource(R.string.close))
                    }
                },
                title = {
                    Text(
                        stringResource(if (state.kind == StudyKind.NEW) R.string.vocab_study_new_title else R.string.vocab_study_review_title),
                    )
                },
                actions = {
                    if (state.canUndo) {
                        IconButton(onClick = viewModel::undo) {
                            Icon(painterResource(R.drawable.ic_undo), contentDescription = stringResource(R.string.vocab_undo))
                        }
                    }
                    if (!state.finished && !state.empty && !state.loading) {
                        Text(
                            stringResource(R.string.vocab_study_remaining, state.remaining),
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(end = 16.dp),
                        )
                    }
                },
            )
        },
    ) { padding ->
        Box(
            Modifier
                .padding(padding)
                .fillMaxSize(),
        ) {
            when {
                state.loading -> Unit
                state.empty -> Message(stringResource(R.string.vocab_study_empty), onBack)
                state.finished -> Finished(state, onBack, viewModel::undo)
                else -> state.current?.let { StudyContent(state, it, viewModel) }
            }
        }
    }
}

@Composable
private fun Message(text: String, onBack: () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text, style = MaterialTheme.typography.titleMedium, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Button(onClick = onBack) { Text(stringResource(R.string.vocab_study_back)) }
    }
}

@Composable
private fun Finished(state: VocabStudyUiState, onBack: () -> Unit, onUndo: () -> Unit) {
    Column(
        Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(stringResource(R.string.vocab_study_done), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text(stringResource(R.string.vocab_study_done_count, state.doneCount, state.correctCount), style = MaterialTheme.typography.bodyLarge)
        Text(
            stringResource(R.string.vocab_study_done_time, maxOf(1, Math.round(state.elapsedMs / 60_000.0).toInt())),
            style = MaterialTheme.typography.bodyLarge,
        )
        Spacer(Modifier.height(24.dp))
        Button(onClick = onBack) { Text(stringResource(R.string.vocab_study_back)) }
        if (state.canUndo) {
            TextButton(onClick = onUndo) { Text(stringResource(R.string.vocab_undo_last)) }
        }
    }
}

@Composable
private fun StudyContent(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    AnswerHaptics(state.correct)
    Column(Modifier.fillMaxSize()) {
        val total = state.doneCount + state.remaining
        AnimatedProgressBar(
            if (total == 0) 0f else state.doneCount.toFloat() / total,
            modifier = Modifier.fillMaxWidth(),
            durationMs = MotionMs.LONG,
        )
        // Each new card slides in from the right; the answered one moves out to the left.
        val reduced = rememberReducedMotion()
        val distance = sharedAxisDistance()
        AnimatedContent(
            targetState = card,
            transitionSpec = { sharedAxisX(forward = true, reduced = reduced, distancePx = distance) },
            label = "studyCard",
            modifier = Modifier.weight(1f),
        ) { shown ->
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                if (shown.isNew) {
                    Text(
                        stringResource(R.string.vocab_study_new_word),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.secondary,
                    )
                }
                when (shown.exercise) {
                    Exercise.FLIP -> FlipCard(state, shown, vm)
                    Exercise.MEANING -> MeaningQuiz(state, shown, vm)
                    Exercise.LISTEN -> ListenQuiz(state, shown, vm)
                    Exercise.FILL -> FillQuiz(state, shown, vm)
                    Exercise.TYPE -> TypeQuiz(state, shown, vm)
                }
            }
        }
        BottomActions(state, card, vm)
    }
}

@Composable
private fun FlipCard(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    val item = card.word.vocab
    val reduced = rememberReducedMotion()
    // On reveal the back of the card turns in from edge-on (a quarter turn), like flipping a card.
    val turn = remember(card) { Animatable(0f) }
    LaunchedEffect(state.revealed, card) {
        if (state.revealed && !reduced) {
            turn.snapTo(90f)
            turn.animateTo(0f, tween(MotionMs.LONG))
        }
    }
    Card(
        onClick = { if (!state.revealed) vm.reveal() },
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                rotationY = turn.value
                cameraDistance = 16 * density
            },
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            WordHeader(item, onSpeak = { vm.speak(item.word) }, big = true)
            if (state.revealed) {
                WordBody(item, onSpeakExample = { vm.speak(it) })
            } else {
                Text(
                    stringResource(R.string.vocab_study_tap_to_flip),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun MeaningQuiz(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    val item = card.word.vocab
    Text(stringResource(R.string.vocab_quiz_meaning), style = MaterialTheme.typography.titleMedium)
    WordHeader(item, onSpeak = { vm.speak(item.word) }, big = true)
    Options(state, card, vm)
    Feedback(state, card, vm)
}

@Composable
private fun FillQuiz(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    Text(stringResource(R.string.vocab_quiz_fill), style = MaterialTheme.typography.titleMedium)
    Text(card.cloze.orEmpty(), style = MaterialTheme.typography.headlineSmall)
    card.word.vocab.exampleVi?.let {
        Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    Options(state, card, vm)
    Feedback(state, card, vm)
}

@Composable
private fun ListenQuiz(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    val item = card.word.vocab
    Text(stringResource(R.string.vocab_quiz_listen), style = MaterialTheme.typography.titleMedium)
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        FilledTonalButton(onClick = { vm.speak(item.word) }) {
            Icon(painterResource(R.drawable.ic_volume), contentDescription = null)
            Text(stringResource(R.string.vocab_listen_again), modifier = Modifier.padding(start = 8.dp))
        }
        OutlinedButton(onClick = { vm.speak(item.word, slow = true) }) { Text(stringResource(R.string.vocab_listen_slow)) }
    }
    Text(stringResource(R.string.vocab_listen_hint, item.pos, item.meaningVi), style = MaterialTheme.typography.bodyMedium)
    TypedField(state, vm)
    Feedback(state, card, vm)
}

@Composable
private fun TypeQuiz(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    val item = card.word.vocab
    Text(stringResource(R.string.vocab_quiz_type), style = MaterialTheme.typography.titleMedium)
    Text(item.meaningVi, style = MaterialTheme.typography.headlineSmall)
    Text(
        stringResource(R.string.vocab_type_hint, item.pos, StudyExercises.hint(item.word)),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
    item.definitionEn?.let {
        Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
    TypedField(state, vm)
    Feedback(state, card, vm)
}

@Composable
private fun TypedField(state: VocabStudyUiState, vm: VocabStudyViewModel) {
    OutlinedTextField(
        value = state.typed,
        onValueChange = vm::onTyped,
        readOnly = state.revealed,
        singleLine = true,
        label = { Text(stringResource(R.string.vocab_listen_field)) },
        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.None, autoCorrectEnabled = false, imeAction = ImeAction.Done),
        keyboardActions = KeyboardActions(onDone = { vm.checkTyped() }),
        isError = state.correct == false,
        modifier = Modifier.fillMaxWidth().shakeWhen(state.correct == false),
    )
}

@Composable
private fun Options(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        card.options.forEachIndexed { index, text ->
            val border = when {
                !state.revealed -> MaterialTheme.colorScheme.outlineVariant
                index == card.answerIndex -> correctColor()
                index == state.chosenIndex -> MaterialTheme.colorScheme.error
                else -> MaterialTheme.colorScheme.outlineVariant
            }
            val shownBorder by animateColorAsState(border, tween(MotionMs.MEDIUM), label = "vocabOption")
            val interaction = remember { MutableInteractionSource() }
            OutlinedCard(
                border = BorderStroke(if (state.revealed && (index == card.answerIndex || index == state.chosenIndex)) 2.dp else 1.dp, shownBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .shakeWhen(state.revealed && index == state.chosenIndex && index != card.answerIndex)
                    .popWhen(state.revealed && index == card.answerIndex, peak = 1.03f)
                    .pressScale(interaction)
                    .clickable(interactionSource = interaction, indication = LocalIndication.current, enabled = !state.revealed) { vm.choose(index) },
            ) {
                Text(text, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(16.dp))
            }
        }
    }
}

@Composable
private fun Feedback(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    Column { SlideUpPanel(state.revealed) { FeedbackBody(state, card, vm) } }
}

@Composable
private fun FeedbackBody(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) = Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
    val item = card.word.vocab
    Text(
        stringResource(if (state.correct == true) R.string.vocab_quiz_right else R.string.vocab_quiz_wrong, item.word),
        style = MaterialTheme.typography.titleMedium,
        color = if (state.correct == true) correctColor() else MaterialTheme.colorScheme.error,
        fontWeight = FontWeight.Bold,
    )
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            WordHeader(item, onSpeak = { vm.speak(item.word) })
            WordBody(item, onSpeakExample = { vm.speak(it) })
        }
    }
}

@Composable
private fun BottomActions(state: VocabStudyUiState, card: StudyCard, vm: VocabStudyViewModel) {
    Column(
        Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .imePadding()
            .padding(16.dp),
    ) {
        when {
            card.exercise == Exercise.FLIP && !state.revealed ->
                Button(onClick = vm::reveal, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.vocab_show_answer)) }
            card.exercise == Exercise.FLIP -> RatingRow(state, vm)
            !state.revealed && (card.exercise == Exercise.LISTEN || card.exercise == Exercise.TYPE) ->
                Button(onClick = vm::checkTyped, enabled = state.typed.isNotBlank(), modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.vocab_check))
                }
            state.revealed -> Button(onClick = vm::next, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.vocab_next)) }
        }
    }
}

@Composable
private fun RatingRow(state: VocabStudyUiState, vm: VocabStudyViewModel) {
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
        Rating.entries.forEach { rating ->
            val (label, color) = when (rating) {
                Rating.AGAIN -> R.string.rating_again to MaterialTheme.colorScheme.error
                Rating.HARD -> R.string.rating_hard to MaterialTheme.colorScheme.tertiary
                Rating.GOOD -> R.string.rating_good to MaterialTheme.colorScheme.primary
                Rating.EASY -> R.string.rating_easy to correctColor()
            }
            Button(
                onClick = { vm.rate(rating) },
                colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = Color.White),
                contentPadding = PaddingValues(horizontal = 4.dp, vertical = 8.dp),
                modifier = Modifier.weight(1f),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(stringResource(label), style = MaterialTheme.typography.labelLarge)
                    state.intervals[rating]?.let { Text(intervalLabel(it), style = MaterialTheme.typography.labelSmall) }
                }
            }
        }
    }
}
