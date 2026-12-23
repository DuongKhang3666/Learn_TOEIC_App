package com.khang.toeic.feature.test.session

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import com.khang.toeic.core.designsystem.component.MotionMs
import com.khang.toeic.core.designsystem.component.rememberReducedMotion
import com.khang.toeic.core.designsystem.component.sharedAxisDistance
import com.khang.toeic.core.designsystem.component.sharedAxisX
import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.tts.TextToSpeech
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.model.SessionMode
import kotlinx.coroutines.launch
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.feature.questiontools.QuestionToolsHost
import com.khang.toeic.feature.questiontools.QuestionToolsViewModel

@Composable
fun TestSessionScreen(
    onExit: () -> Unit,
    onFinished: (attemptId: Long) -> Unit,
    viewModel: TestSessionViewModel = hiltViewModel(),
    tools: QuestionToolsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val bookmarked by tools.bookmarked.collectAsStateWithLifecycle()

    LifecycleEventEffect(Lifecycle.Event.ON_STOP) { viewModel.onStop() }
    LifecycleEventEffect(Lifecycle.Event.ON_START) { viewModel.onStart() }

    LaunchedEffect(state.finishedAttemptId) {
        state.finishedAttemptId?.let(onFinished)
    }

    TestSessionContent(
        state = state,
        onSelect = viewModel::select,
        onToggleFlag = viewModel::toggleFlag,
        onGoTo = viewModel::goTo,
        onNext = viewModel::next,
        onPrevious = viewModel::previous,
        onTogglePlay = viewModel::togglePlay,
        onReplay = viewModel::replay,
        onPlayLine = viewModel::playLine,
        onSpeed = viewModel::setSpeed,
        onToggleTranscript = viewModel::toggleTranscript,
        onRequestSubmit = viewModel::requestSubmit,
        onDismissSubmit = viewModel::dismissSubmit,
        onSubmit = viewModel::submit,
        onContinueWithoutAudio = viewModel::continueWithoutAudio,
        onTimeWarningShown = viewModel::onTimeWarningShown,
        onInterruptedShown = viewModel::onInterruptedNoticeShown,
        onResumeAudio = viewModel::resumeAfterAudioPause,
        onExit = {
            viewModel.onStop()
            onExit()
        },
        // Exam mode keeps the real-test conditions: no bookmarks or dictionary while testing.
        bookmarked = bookmarked,
        onBookmark = tools::editBookmark.takeIf { !state.isExam },
        onLookup = tools::lookup.takeIf { !state.isExam },
    )
    QuestionToolsHost(tools)
}

/** Title for the top bar: the test's name, or what kind of practice this is. */
@Composable
private fun sessionTitle(state: TestSessionUiState): String = when {
    state.title.isNotBlank() -> state.title
    state.kind == AttemptKind.REVIEW_MISTAKES -> stringResource(R.string.session_title_mistakes)
    state.kind == AttemptKind.UNIT -> stringResource(R.string.kind_unit)
    state.partFilter != null -> stringResource(R.string.session_title_part, state.partFilter)
    else -> stringResource(R.string.kind_practice)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TestSessionContent(
    state: TestSessionUiState,
    onSelect: (String, Int) -> Unit,
    onToggleFlag: (String) -> Unit,
    onGoTo: (Int) -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onTogglePlay: () -> Unit,
    onReplay: () -> Unit,
    onPlayLine: (Int) -> Unit,
    onSpeed: (Float) -> Unit,
    onToggleTranscript: (String) -> Unit,
    onRequestSubmit: () -> Unit,
    onDismissSubmit: () -> Unit,
    onSubmit: () -> Unit,
    onContinueWithoutAudio: () -> Unit,
    onTimeWarningShown: () -> Unit,
    onInterruptedShown: () -> Unit,
    onResumeAudio: () -> Unit,
    onExit: () -> Unit,
    bookmarked: Set<String> = emptySet(),
    onBookmark: ((String) -> Unit)? = null,
    onLookup: ((String) -> Unit)? = null,
) {
    var showExit by rememberSaveable { mutableStateOf(false) }
    var showSheet by rememberSaveable { mutableStateOf(false) }
    val snackbar = remember { SnackbarHostState() }
    val context = LocalContext.current

    BackHandler(enabled = !state.loading && state.error == null) { showExit = true }

    val timeWarning = stringResource(R.string.session_time_warning)
    // Snackbars run in their own scope: clearing the flag must not cancel them.
    val scope = rememberCoroutineScope()
    LaunchedEffect(state.showTimeWarning) {
        if (state.showTimeWarning) {
            onTimeWarningShown()
            scope.launch { snackbar.showSnackbar(timeWarning) }
        }
    }
    val interrupted = stringResource(R.string.session_interrupted)
    LaunchedEffect(state.showInterruptedNotice) {
        if (state.showInterruptedNotice) {
            onInterruptedShown()
            scope.launch { snackbar.showSnackbar(interrupted) }
        }
    }

    when {
        state.error != null -> {
            CenterMessage(stringResource(R.string.session_error, state.error)) {
                TextButton(onClick = onExit) { Text(stringResource(R.string.session_close)) }
            }
            return
        }
        state.loading || state.page == null -> {
            CenterMessage(stringResource(R.string.session_loading)) { CircularProgressIndicator() }
            return
        }
    }
    val page = state.page!!

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = { showExit = true }) {
                        Icon(painterResource(R.drawable.ic_close), contentDescription = stringResource(R.string.session_close))
                    }
                },
                title = {
                    Column {
                        Text(sessionTitle(state), style = MaterialTheme.typography.labelMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text(
                            if (page.group.questions.size > 1) {
                                stringResource(R.string.session_questions_range, page.firstNumber, page.lastNumber, page.group.part)
                            } else {
                                stringResource(R.string.session_question_single, page.firstNumber, page.group.part)
                            },
                            style = MaterialTheme.typography.titleMedium,
                        )
                    }
                },
                actions = {
                    TimerChip(state)
                    IconButton(onClick = { showSheet = true }) {
                        Icon(painterResource(R.drawable.ic_grid), contentDescription = stringResource(R.string.session_answer_sheet))
                    }
                },
            )
        },
        bottomBar = { SessionBottomBar(state, onPrevious, onNext, onRequestSubmit) },
        snackbarHost = { SnackbarHost(snackbar) },
    ) { padding ->
        // Next / previous group slides along the horizontal axis; each page keeps its own scroll.
        val reduced = rememberReducedMotion()
        val distance = sharedAxisDistance()
        AnimatedContent(
            targetState = page,
            contentKey = { it.group.id },
            transitionSpec = {
                sharedAxisX(targetState.firstNumber >= initialState.firstNumber, reduced, distance)
            },
            label = "sessionPage",
            modifier = Modifier.fillMaxSize(),
        ) { page ->
        val listState = rememberLazyListState()
        LazyColumn(
            state = listState,
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = padding.calculateTopPadding() + 8.dp, bottom = padding.calculateBottomPadding() + 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            if (page.isListening) {
                item(key = "audio") {
                    AudioPanel(state, onTogglePlay, onReplay, onSpeed, onToggleTranscript)
                }
            }
            item(key = "material-${page.group.id}") {
                GroupMaterial(page.group, page.firstNumber, onLookup = onLookup)
            }
            val transcriptVisible = !state.isExam && page.group.id in state.transcriptShown
            if (transcriptVisible) {
                item(key = "transcript") {
                    Box(Modifier.animateItem()) {
                        TranscriptCard(page.group.transcript, page.group.translationVi, state.audio.activeLine, onLookup = onLookup,
                            onPlayLine = onPlayLine.takeIf { page.group.audioRef == null && page.group.part in 3..4 },
                        )
                    }
                }
            }
            page.group.questions.forEachIndexed { i, question ->
                item(key = question.id) {
                    QuestionBlock(
                        number = page.firstNumber + i,
                        question = question,
                        part = page.group.part,
                        selected = state.answers[question.id],
                        enabled = state.canAnswer(state.currentPage, question.id),
                        revealed = state.isRevealed(question.id),
                        hideOptionText = page.group.part <= 2,
                        flagged = question.id in state.flagged,
                        onSelect = { onSelect(question.id, it) },
                        onToggleFlag = { onToggleFlag(question.id) },
                        bookmarked = question.id in bookmarked,
                        onBookmark = onBookmark?.let { { it(question.id) } },
                        onLookup = onLookup,
                    )
                }
            }
            if (!state.isExam && page.group.part >= 5 && page.group.translationVi != null &&
                page.group.questions.all { it.id in state.answers }
            ) {
                item(key = "translation") {
                    Box(Modifier.animateItem()) { TranscriptCard(emptyList(), page.group.translationVi, null) }
                }
            }
        }
        }
    }

    if (showSheet) {
        ModalBottomSheet(onDismissRequest = { showSheet = false }) {
            AnswerSheet(
                state = state,
                onPick = { index ->
                    showSheet = false
                    onGoTo(index)
                },
                onSubmit = {
                    showSheet = false
                    onRequestSubmit()
                },
            )
        }
    }

    if (state.audioPaused) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text(stringResource(R.string.session_audio_paused_title)) },
            text = { Text(stringResource(R.string.session_audio_paused_body)) },
            confirmButton = { TextButton(onClick = onResumeAudio) { Text(stringResource(R.string.session_audio_paused_resume)) } },
        )
    }
    if (state.showSubmitConfirm) {
        AlertDialog(
            onDismissRequest = onDismissSubmit,
            title = { Text(stringResource(R.string.session_submit_title)) },
            text = {
                Text(
                    if (state.unansweredCount > 0) stringResource(R.string.session_submit_unanswered, state.unansweredCount)
                    else stringResource(R.string.session_submit_all_done),
                )
            },
            confirmButton = { Button(onClick = onSubmit) { Text(stringResource(R.string.session_submit)) } },
            dismissButton = { TextButton(onClick = onDismissSubmit) { Text(stringResource(R.string.session_continue)) } },
        )
    }

    if (showExit) {
        AlertDialog(
            onDismissRequest = { showExit = false },
            title = { Text(stringResource(R.string.session_exit_title)) },
            text = { Text(stringResource(R.string.session_exit_body)) },
            confirmButton = {
                TextButton(onClick = {
                    showExit = false
                    onExit()
                }) { Text(stringResource(R.string.session_exit_confirm)) }
            },
            dismissButton = { Button(onClick = { showExit = false }) { Text(stringResource(R.string.session_continue)) } },
        )
    }

    if (state.ttsProblem) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text(stringResource(R.string.session_tts_title)) },
            text = { Text(stringResource(R.string.session_tts_body)) },
            confirmButton = {
                Button(onClick = {
                    val install = Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA)
                    try {
                        context.startActivity(install)
                    } catch (_: ActivityNotFoundException) {
                        runCatching { context.startActivity(Intent("com.android.settings.TTS_SETTINGS")) }
                    }
                }) { Text(stringResource(R.string.session_tts_install)) }
            },
            dismissButton = { TextButton(onClick = onContinueWithoutAudio) { Text(stringResource(R.string.session_tts_skip)) } },
        )
    }

    if (state.submitting) {
        AlertDialog(
            onDismissRequest = {},
            confirmButton = {},
            text = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(Modifier.size(24.dp))
                    Spacer(Modifier.width(16.dp))
                    Text(stringResource(R.string.session_submitting))
                }
            },
        )
    }
}

@Composable
private fun CenterMessage(text: String, extra: @Composable () -> Unit) {
    Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text(text, style = MaterialTheme.typography.bodyLarge)
            extra()
        }
    }
}

@Composable
private fun TimerChip(state: TestSessionUiState) {
    val remaining = state.remainingMs
    val shown = remaining ?: state.elapsedMs
    val low = remaining != null && remaining <= 5 * 60_000L
    val tint by animateColorAsState(
        if (low) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant, tween(MotionMs.LONG), label = "timerTint",
    )
    val textColor by animateColorAsState(
        if (low) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface, tween(MotionMs.LONG), label = "timerText",
    )
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(horizontal = 4.dp),
    ) {
        Icon(
            painterResource(R.drawable.ic_timer),
            contentDescription = null,
            modifier = Modifier.size(18.dp),
            tint = tint,
        )
        Spacer(Modifier.width(4.dp))
        Text(
            formatClock(shown),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = textColor,
        )
    }
}

fun formatClock(ms: Long): String {
    val total = ms / 1000
    val h = total / 3600
    val m = (total % 3600) / 60
    val s = total % 60
    return if (h > 0) "%d:%02d:%02d".format(h, m, s) else "%02d:%02d".format(m, s)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AudioPanel(
    state: TestSessionUiState,
    onTogglePlay: () -> Unit,
    onReplay: () -> Unit,
    onSpeed: (Float) -> Unit,
    onToggleTranscript: (String) -> Unit,
) {
    val page = state.page ?: return
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (state.mode == SessionMode.EXAM) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_headphones), contentDescription = null)
                    Spacer(Modifier.width(12.dp))
                    val text = when {
                        state.listeningSkipped || state.currentPage <= state.listeningDoneUpTo -> R.string.session_listening_locked
                        state.audio.playing -> R.string.session_listening_now
                        else -> R.string.session_listening_wait
                    }
                    Text(stringResource(text), style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    FilledTonalIconButton(onClick = onTogglePlay, enabled = state.audio.available) {
                        Crossfade(state.audio.playing, animationSpec = tween(MotionMs.SHORT), label = "playIcon") { playing ->
                            Icon(
                                painterResource(if (playing) R.drawable.ic_pause else R.drawable.ic_play),
                                contentDescription = stringResource(
                                    if (playing) R.string.session_audio_pause else R.string.session_audio_play,
                                ),
                            )
                        }
                    }
                    IconButton(onClick = onReplay, enabled = state.audio.available) {
                        Icon(painterResource(R.drawable.ic_replay), contentDescription = stringResource(R.string.session_audio_replay))
                    }
                    Spacer(Modifier.weight(1f))
                    val shown = page.group.id in state.transcriptShown
                    val canShow = page.group.questions.any { it.id in state.answers } || state.ttsProblem
                    TextButton(onClick = { onToggleTranscript(page.group.id) }, enabled = canShow || shown) {
                        Text(stringResource(if (shown) R.string.session_hide_transcript else R.string.session_show_transcript))
                    }
                }
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.Center) {
                    Text(
                        stringResource(R.string.session_speed),
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.align(Alignment.CenterVertically),
                    )
                    listOf(0.75f, 1f, 1.25f, 1.5f).forEach { speed ->
                        FilterChip(
                            selected = state.audio.speed == speed,
                            onClick = { onSpeed(speed) },
                            label = { Text("${speed}x".replace(".0x", "x")) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SessionBottomBar(
    state: TestSessionUiState,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onSubmit: () -> Unit,
) {
    BottomAppBar {
        if (state.inListeningSection) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(painterResource(R.drawable.ic_headphones), contentDescription = null)
                Spacer(Modifier.width(12.dp))
                Text(stringResource(R.string.session_listening_playing), style = MaterialTheme.typography.bodyMedium)
            }
            return@BottomAppBar
        }
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            OutlinedButton(onClick = onPrevious, enabled = state.canNavigateTo(state.currentPage - 1)) {
                Icon(painterResource(R.drawable.ic_chevron_left), contentDescription = null)
                Text(stringResource(R.string.session_previous))
            }
            Text(
                stringResource(R.string.session_answered_count, state.answers.size, state.totalQuestions),
                style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.weight(1f),
            )
            val isLast = !state.canNavigateTo(state.currentPage + 1)
            if (isLast) {
                Button(onClick = onSubmit) { Text(stringResource(R.string.session_submit)) }
            } else {
                Button(onClick = onNext) {
                    Text(stringResource(R.string.session_next))
                    Icon(painterResource(R.drawable.ic_chevron_right), contentDescription = null)
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AnswerSheet(state: TestSessionUiState, onPick: (Int) -> Unit, onSubmit: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .navigationBarsPadding(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.session_answer_sheet), style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
            Text(stringResource(R.string.session_answered_count, state.answers.size, state.totalQuestions))
        }
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            state.pages.forEachIndexed { pageIndex, page ->
                val navigable = state.canNavigateTo(pageIndex) || pageIndex == state.currentPage
                page.group.questions.forEachIndexed { i, q ->
                    NumberCell(
                        number = page.firstNumber + i,
                        answered = q.id in state.answers,
                        correct = if (state.isRevealed(q.id)) state.answers[q.id] == q.answer else null,
                        flagged = q.id in state.flagged,
                        current = pageIndex == state.currentPage,
                        enabled = navigable,
                        onClick = { onPick(pageIndex) },
                    )
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Legend(MaterialTheme.colorScheme.primaryContainer, stringResource(R.string.session_legend_answered))
            Legend(MaterialTheme.colorScheme.tertiaryContainer, stringResource(R.string.session_legend_flagged))
            if (state.isExam) Legend(MaterialTheme.colorScheme.surfaceContainerHighest, stringResource(R.string.session_legend_locked))
        }
        Button(onClick = onSubmit, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.session_submit)) }
        Spacer(Modifier.size(8.dp))
    }
}

@Composable
private fun NumberCell(
    number: Int,
    answered: Boolean,
    correct: Boolean?,
    flagged: Boolean,
    current: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
) {
    val scheme = MaterialTheme.colorScheme
    val container = when {
        correct == true -> correctColor().copy(alpha = 0.2f)
        correct == false -> scheme.errorContainer
        flagged -> scheme.tertiaryContainer
        answered -> scheme.primaryContainer
        else -> scheme.surface
    }
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = container,
        border = BorderStroke(if (current) 2.dp else 1.dp, if (current) scheme.primary else scheme.outlineVariant),
        modifier = Modifier
            .size(48.dp)
            .alpha(if (enabled) 1f else 0.45f)
            .clickable(enabled = enabled, onClick = onClick),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text("$number", style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun Legend(color: androidx.compose.ui.graphics.Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Surface(shape = RoundedCornerShape(4.dp), color = color, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant), modifier = Modifier.size(14.dp)) {}
        Spacer(Modifier.width(6.dp))
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}
