package com.khang.toeic.feature.speakwrite

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.khang.toeic.R
import com.khang.toeic.core.data.SwResponse
import com.khang.toeic.core.designsystem.theme.SkillColors
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.feature.listening.DiffDetails
import com.khang.toeic.feature.listening.accuracyColor
import com.khang.toeic.feature.listening.diffText
import com.khang.toeic.feature.listening.domain.WordDiffResult
import com.khang.toeic.feature.speakwrite.domain.SentenceCheck
import com.khang.toeic.feature.speakwrite.domain.SpeakingAnalyzer
import com.khang.toeic.feature.speakwrite.domain.SpeakingMetrics
import com.khang.toeic.feature.speakwrite.domain.SwRubric
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import com.khang.toeic.feature.speakwrite.domain.WritingMetrics
import com.khang.toeic.feature.test.session.correctColor
import java.text.DateFormat
import java.util.Date

fun formatClock(ms: Long): String {
    val total = ((ms + 999) / 1000).coerceAtLeast(0)
    return "%d:%02d".format(total / 60, total % 60)
}

fun skillColor(skill: SwSkill) = if (skill == SwSkill.SPEAKING) SkillColors.Speaking else SkillColors.Writing

@Composable
fun taskTypeName(type: SwTaskType): String = stringResource(
    when (type) {
        SwTaskType.READ_ALOUD -> R.string.sw_type_read_aloud
        SwTaskType.DESCRIBE_PICTURE -> R.string.sw_type_describe_picture
        SwTaskType.RESPOND_QUESTIONS -> R.string.sw_type_respond_questions
        SwTaskType.RESPOND_INFO -> R.string.sw_type_respond_info
        SwTaskType.EXPRESS_OPINION -> R.string.sw_type_express_opinion
        SwTaskType.WRITE_SENTENCE -> R.string.sw_type_write_sentence
        SwTaskType.RESPOND_EMAIL -> R.string.sw_type_respond_email
        SwTaskType.OPINION_ESSAY -> R.string.sw_type_opinion_essay
    },
)

@Composable
private fun rubricCriteria(type: SwTaskType): Array<String> = stringArrayResource(
    when (type) {
        SwTaskType.READ_ALOUD -> R.array.sw_rubric_read_aloud
        SwTaskType.DESCRIBE_PICTURE -> R.array.sw_rubric_describe_picture
        SwTaskType.RESPOND_QUESTIONS -> R.array.sw_rubric_respond_questions
        SwTaskType.RESPOND_INFO -> R.array.sw_rubric_respond_info
        SwTaskType.EXPRESS_OPINION -> R.array.sw_rubric_express_opinion
        SwTaskType.WRITE_SENTENCE -> R.array.sw_rubric_write_sentence
        SwTaskType.RESPOND_EMAIL -> R.array.sw_rubric_respond_email
        SwTaskType.OPINION_ESSAY -> R.array.sw_rubric_opinion_essay
    },
)

/** Microphone permission: returns a function that runs an action once RECORD_AUDIO is granted. */
class MicGate(val denied: Boolean, val request: (() -> Unit) -> Unit)

@Composable
fun rememberMicGate(): MicGate {
    val context = LocalContext.current
    var pending by remember { mutableStateOf<(() -> Unit)?>(null) }
    var showRationale by remember { mutableStateOf(false) }
    var denied by rememberSaveable { mutableStateOf(false) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        denied = !granted
        if (granted) pending?.invoke()
        pending = null
    }
    if (showRationale) {
        AlertDialog(
            onDismissRequest = { showRationale = false; pending = null },
            icon = { Icon(painterResource(R.drawable.ic_mic), contentDescription = null) },
            title = { Text(stringResource(R.string.shadow_mic_title)) },
            text = { Text(stringResource(R.string.sw_mic_body)) },
            confirmButton = {
                TextButton(onClick = {
                    showRationale = false
                    launcher.launch(Manifest.permission.RECORD_AUDIO)
                }) { Text(stringResource(R.string.shadow_mic_allow)) }
            },
            dismissButton = { TextButton(onClick = { showRationale = false; pending = null }) { Text(stringResource(R.string.cancel)) } },
        )
    }
    return MicGate(denied) { action ->
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
            action()
        } else {
            pending = action
            showRationale = true
        }
    }
}

@Composable
fun MicDeniedRow() {
    val context = LocalContext.current
    Column {
        Text(stringResource(R.string.shadow_mic_denied), color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        TextButton(onClick = {
            context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", context.packageName, null)))
        }) { Text(stringResource(R.string.sw_open_settings)) }
    }
}

/** The task as the test shows it: number, type, directions, text / picture / schedule / email. */
@Composable
fun TaskPrompt(task: SwTask, modifier: Modifier = Modifier, showHeader: Boolean = true) {
    val type = SwTaskType.of(task.skill, task.taskNo)
    Column(modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        if (showHeader) {
            Text(
                stringResource(R.string.sw_task_header, task.taskNo, taskTypeName(type)),
                style = MaterialTheme.typography.labelLarge,
                color = skillColor(task.skill),
            )
        }
        if (type == SwTaskType.READ_ALOUD) {
            Text(stringResource(R.string.sw_read_aloud_hint), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            InfoCard { Text(task.prompt, style = MaterialTheme.typography.bodyLarge) }
        } else {
            Text(task.prompt, style = MaterialTheme.typography.bodyLarge)
        }
        task.imageDescription?.let { description ->
            InfoCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painterResource(R.drawable.ic_image), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(stringResource(R.string.sw_picture), style = MaterialTheme.typography.labelLarge)
                }
                Text(description, style = MaterialTheme.typography.bodyMedium)
            }
        }
        task.infoText?.let { info ->
            InfoCard { Text(info, style = MaterialTheme.typography.bodyMedium, fontFamily = FontFamily.Monospace) }
        }
        if (task.requiredWords.isNotEmpty()) {
            RequiredWords(task.requiredWords, null)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RequiredWords(words: List<String>, used: Map<String, Boolean>?) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(stringResource(R.string.sw_required_words), style = MaterialTheme.typography.labelLarge, modifier = Modifier.align(Alignment.CenterVertically))
        words.forEach { w ->
            val ok = used?.get(w)
            AssistChip(
                onClick = {},
                label = { Text(w, fontWeight = FontWeight.SemiBold) },
                leadingIcon = if (ok == true) {
                    { Icon(painterResource(R.drawable.ic_check), contentDescription = null, tint = correctColor(), modifier = Modifier.size(16.dp)) }
                } else {
                    null
                },
            )
        }
    }
}

@Composable
fun InfoCard(content: @Composable () -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) { content() }
    }
}

/** Phase, big countdown and progress bar of a timed Speaking run. */
@Composable
fun CountdownPanel(run: SpeakRunState, partial: String, level: Float, color: androidx.compose.ui.graphics.Color) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            stringResource(
                when (run.phase) {
                    SpeakPhase.PREP -> R.string.sw_phase_prep
                    SpeakPhase.RESPONSE -> R.string.sw_phase_response
                    SpeakPhase.SAVING -> R.string.sw_phase_saving
                    else -> R.string.sw_phase_ready
                },
            ),
            style = MaterialTheme.typography.titleMedium,
            color = if (run.phase == SpeakPhase.RESPONSE) MaterialTheme.colorScheme.error else color,
        )
        Text(formatClock(run.remainingMs), style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
        LinearProgressIndicator(progress = { run.progress }, modifier = Modifier.fillMaxWidth(), color = color)
        if (run.phase == SpeakPhase.RESPONSE) {
            LinearProgressIndicator(progress = { level }, modifier = Modifier.fillMaxWidth(0.4f), color = MaterialTheme.colorScheme.error)
            val live = listOf(run.transcript, partial).filter { it.isNotBlank() }.joinToString(" ")
            if (live.isNotBlank()) {
                Text(live, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        if (run.recordFailed) Text(stringResource(R.string.sw_record_failed), color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        if (run.sttError != 0) Text(stringResource(R.string.sw_stt_error, run.sttError), color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun CaptureOptionsRow(options: CaptureOptions, sttAvailable: Boolean, enabled: Boolean, onRecord: (Boolean) -> Unit, onTranscribe: (Boolean) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.sw_opt_record), Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            Switch(checked = options.record, onCheckedChange = onRecord, enabled = enabled)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.sw_opt_transcribe), Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
            Switch(checked = options.transcribe, onCheckedChange = onTranscribe, enabled = enabled && sttAvailable)
        }
        Text(
            stringResource(if (sttAvailable) R.string.sw_opt_hint else R.string.sw_stt_unavailable),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/** Local metrics of a spoken answer: transcript, speaking rate, read-aloud diff. */
@Composable
fun SpeakingFeedback(transcript: String?, metrics: SpeakingMetrics?, diff: WordDiffResult?) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        if (transcript.isNullOrBlank()) {
            Text(stringResource(R.string.sw_no_transcript), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        } else if (diff != null) {
            Text(stringResource(R.string.sw_read_accuracy, diff.percent), style = MaterialTheme.typography.titleSmall, color = accuracyColor(diff.accuracy))
            Text(diffText(diff), style = MaterialTheme.typography.bodyMedium)
            DiffDetails(diff)
        } else {
            Text(stringResource(R.string.sw_transcript), style = MaterialTheme.typography.labelLarge)
            Text(transcript, style = MaterialTheme.typography.bodyMedium)
        }
        if (metrics != null && metrics.words > 0) {
            val good = metrics.wordsPerMinute in SpeakingAnalyzer.GOOD_RATE
            Text(
                stringResource(R.string.sw_rate, metrics.words, metrics.wordsPerMinute) + " · " +
                    stringResource(
                        when {
                            good -> R.string.sw_rate_good
                            metrics.wordsPerMinute < SpeakingAnalyzer.GOOD_RATE.first -> R.string.sw_rate_slow
                            else -> R.string.sw_rate_fast
                        },
                    ),
                style = MaterialTheme.typography.bodySmall,
                color = if (good) correctColor() else SkillColors.Speaking,
            )
        }
    }
}

/** Local checks of a written answer (spec 6.6). */
@Composable
fun WritingFeedback(metrics: WritingMetrics?, check: SentenceCheck?, words: List<String>) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        if (check != null) {
            RequiredWords(words, check.requiredWords)
            CheckLine(check.hasVerb, R.string.sw_check_verb)
            CheckLine(check.capitalStart, R.string.sw_check_capital)
            CheckLine(check.periodEnd, R.string.sw_check_period)
            CheckLine(check.singleSentence, R.string.sw_check_single)
        }
        if (metrics != null) {
            Text(
                stringResource(R.string.sw_word_sentence_count, metrics.words, metrics.sentences),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun CheckLine(ok: Boolean, label: Int) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            painterResource(if (ok) R.drawable.ic_check else R.drawable.ic_close),
            contentDescription = null,
            tint = if (ok) correctColor() else MaterialTheme.colorScheme.error,
            modifier = Modifier.size(16.dp),
        )
        Spacer(Modifier.width(6.dp))
        Text(stringResource(label), style = MaterialTheme.typography.bodySmall)
    }
}

/** Expandable help: sample answer (read by TTS), template, useful phrases. */
@Composable
fun SampleSection(task: SwTask, samplePlaying: Boolean, ttsUnavailable: Boolean, onPlaySample: () -> Unit) {
    var open by rememberSaveable(task.id) { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(onClick = { open = !open }) {
            Icon(painterResource(R.drawable.ic_lightbulb), contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(6.dp))
            Text(stringResource(if (open) R.string.sw_hide_help else R.string.sw_show_help))
        }
        if (!open) return@Column
        InfoCard {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(stringResource(R.string.sw_sample), style = MaterialTheme.typography.labelLarge, modifier = Modifier.weight(1f))
                TextButton(onClick = onPlaySample) {
                    Icon(painterResource(if (samplePlaying) R.drawable.ic_stop else R.drawable.ic_volume), contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(stringResource(if (samplePlaying) R.string.sw_stop else R.string.sw_listen))
                }
            }
            Text(task.sampleAnswer, style = MaterialTheme.typography.bodyMedium)
            if (ttsUnavailable) Text(stringResource(R.string.drill_tts_unavailable), color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
        }
        task.template?.let {
            InfoCard {
                Text(stringResource(R.string.sw_template), style = MaterialTheme.typography.labelLarge)
                Text(it, style = MaterialTheme.typography.bodyMedium)
            }
        }
        if (task.usefulPhrases.isNotEmpty()) {
            InfoCard {
                Text(stringResource(R.string.sw_phrases), style = MaterialTheme.typography.labelLarge)
                task.usefulPhrases.forEach { Text("• $it", style = MaterialTheme.typography.bodyMedium) }
            }
        }
    }
}

/** Rubric checklist + score picker (self-scoring, spec 5.8 / 5.9). */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RubricCard(type: SwTaskType, checked: Set<Int>, score: Int?, onToggle: (Int) -> Unit, onScore: (Int) -> Unit) {
    val criteria = rubricCriteria(type)
    InfoCard {
        Text(stringResource(R.string.sw_self_score), style = MaterialTheme.typography.titleSmall)
        criteria.take(SwRubric.criteriaCount(type)).forEachIndexed { i, text ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().clickable { onToggle(i) },
            ) {
                Checkbox(checked = i in checked, onCheckedChange = { onToggle(i) })
                Text(text, style = MaterialTheme.typography.bodyMedium)
            }
        }
        val suggested = SwRubric.suggestedScore(type, checked.size)
        Text(
            stringResource(R.string.sw_suggested, suggested, type.maxScore),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            (0..type.maxScore).forEach { s ->
                FilterChip(selected = score == s, onClick = { onScore(s) }, label = { Text("$s") })
            }
        }
        if (score != null) {
            Text(stringResource(R.string.sw_score_saved, score, type.maxScore), style = MaterialTheme.typography.labelLarge, color = correctColor())
        }
    }
}

/** Earlier answers to a task, newest first. */
@Composable
fun HistorySection(history: List<SwResponse>, type: SwTaskType, playing: Playing?, onPlay: (SwResponse) -> Unit, skipId: Long? = null) {
    val items = history.filter { it.id != skipId }
    if (items.isEmpty()) return
    var open by rememberSaveable { mutableStateOf<Long?>(null) }
    val format = remember { DateFormat.getDateTimeInstance(DateFormat.SHORT, DateFormat.SHORT) }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(stringResource(R.string.sw_history, items.size), style = MaterialTheme.typography.titleSmall)
        items.take(MAX_HISTORY).forEach { r ->
            Card(Modifier.fillMaxWidth().clickable { open = if (open == r.id) null else r.id }) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(format.format(Date(r.createdAt)), style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                        r.speaking?.accuracy?.let {
                            Text("${(it * 100).toInt()}%", style = MaterialTheme.typography.labelLarge, color = accuracyColor(it))
                            Spacer(Modifier.width(8.dp))
                        }
                        Text(
                            r.selfScore?.let { stringResource(R.string.sw_score_of, it, type.maxScore) } ?: stringResource(R.string.sw_unscored),
                            style = MaterialTheme.typography.labelLarge,
                        )
                        if (r.audioPath != null) {
                            TextButton(onClick = { onPlay(r) }) {
                                Icon(
                                    painterResource(if (playing == Playing.Answer(r.id)) R.drawable.ic_stop else R.drawable.ic_play),
                                    contentDescription = stringResource(R.string.sw_play_mine),
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                    if (open == r.id) {
                        val body = r.text ?: r.transcript
                        Text(body?.takeIf { it.isNotBlank() } ?: stringResource(R.string.sw_no_transcript), style = MaterialTheme.typography.bodySmall)
                        r.speaking?.takeIf { it.words > 0 }?.let { Text(stringResource(R.string.sw_rate, it.words, it.wordsPerMinute), style = MaterialTheme.typography.bodySmall) }
                        r.writing?.let { Text(stringResource(R.string.sw_word_sentence_count, it.words, it.sentences), style = MaterialTheme.typography.bodySmall) }
                    }
                }
            }
        }
    }
}

private const val MAX_HISTORY = 20
