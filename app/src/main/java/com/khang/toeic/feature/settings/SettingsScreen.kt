package com.khang.toeic.feature.settings

import android.content.ActivityNotFoundException
import android.content.Intent
import android.speech.tts.TextToSpeech
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.audio.TtsState
import com.khang.toeic.core.datastore.ThemeMode
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.model.Accent
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Date
import java.util.Locale
import kotlin.math.roundToInt

private enum class Confirm { RESTORE_FILE, RESTORE_AUTO, RESET_1, RESET_2 }

@Composable
fun SettingsScreen(onBack: () -> Unit, onOpenCalibration: () -> Unit = {}, viewModel: SettingsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    var confirm by rememberSaveable { mutableStateOf<Confirm?>(null) }
    var pendingRestore by remember { mutableStateOf<android.net.Uri?>(null) }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        uri?.let(viewModel::exportTo)
    }
    val restoreLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            pendingRestore = uri
            confirm = Confirm.RESTORE_FILE
        }
    }
    val statsLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/csv")) { uri ->
        uri?.let(viewModel::exportStatsTo)
    }
    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let(viewModel::importPack)
    }
    // Back from installing voice data: look for the new voices.
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) { viewModel.recheckTts() }

    Scaffold(topBar = { BackTopBar(stringResource(R.string.settings_title), onBack) }) { padding ->
        if (state.loading) return@Scaffold
        val prefs = state.prefs
        Column(
            Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Section(stringResource(R.string.settings_display)) {
                Text(stringResource(R.string.settings_theme), style = MaterialTheme.typography.titleSmall)
                ThemeOptions(prefs.themeMode, viewModel::setTheme)
                HorizontalDivider()
                Text(stringResource(R.string.settings_font_size), style = MaterialTheme.typography.titleSmall)
                Chips(FONT_SCALES, prefs.fontScale, { stringResource(fontLabel(it)) }, viewModel::setFontScale)
                Text(
                    stringResource(R.string.settings_font_preview),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Section(stringResource(R.string.settings_voice)) {
                TtsStatus(state.tts, prefs.preferredAccent, onInstall = {
                    try {
                        context.startActivity(Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA))
                    } catch (_: ActivityNotFoundException) {
                        runCatching { context.startActivity(Intent(TTS_SETTINGS)) }
                    }
                })
                Text(stringResource(R.string.settings_accent), style = MaterialTheme.typography.titleSmall)
                Chips(Accent.entries, prefs.preferredAccent, { accentLabel(it, state.tts) }, viewModel::setAccent)
                RateSlider(prefs.ttsRate, viewModel::setTtsRate)
                HorizontalDivider()
                Text(stringResource(R.string.settings_voice_pack), style = MaterialTheme.typography.titleSmall)
                if (state.bundledVoiceClips > 0) {
                    Hint(stringResource(R.string.settings_voice_pack_bundled, state.bundledVoiceClips))
                }
                if (state.voiceClips > 0) {
                    Hint(stringResource(R.string.settings_voice_pack_installed, state.voiceClips))
                    TextButton(onClick = viewModel::deleteVoicePack, enabled = !state.busy) {
                        Text(stringResource(R.string.settings_voice_pack_delete))
                    }
                } else if (state.bundledVoiceClips == 0) {
                    Hint(stringResource(R.string.settings_voice_pack_none))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = viewModel::testVoice, enabled = state.tts is TtsState.Ready) {
                        Text(stringResource(R.string.settings_voice_test))
                    }
                    TextButton(onClick = { runCatching { context.startActivity(Intent(TTS_SETTINGS)) } }) {
                        Text(stringResource(R.string.settings_tts_system))
                    }
                }
            }

            Section(stringResource(R.string.calib_title)) {
                Hint(stringResource(R.string.calib_settings_desc))
                OutlinedButton(onClick = onOpenCalibration) { Text(stringResource(R.string.calib_open)) }
            }

            Section(stringResource(R.string.settings_cards)) {
                Text(stringResource(R.string.settings_new_cards), style = MaterialTheme.typography.titleSmall)
                Chips(NEW_CARDS, prefs.newCardsPerDay, { it.toString() }) { viewModel.setCardLimits(newPerDay = it) }
                Text(stringResource(R.string.settings_max_reviews), style = MaterialTheme.typography.titleSmall)
                Chips(MAX_REVIEWS, prefs.maxReviewsPerDay, { it.toString() }) { viewModel.setCardLimits(maxReviews = it) }
                RetentionSlider(prefs.desiredRetention, viewModel::setDesiredRetention)
            }

            Section(stringResource(R.string.settings_backup)) {
                Hint(stringResource(R.string.settings_backup_desc))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = { exportLauncher.launch("toeic-backup-${LocalDate.now().format(FILE_DATE)}.json") }, enabled = !state.busy) {
                        Text(stringResource(R.string.settings_backup_export))
                    }
                    OutlinedButton(onClick = { restoreLauncher.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }, enabled = !state.busy) {
                        Text(stringResource(R.string.settings_backup_restore))
                    }
                }
                HorizontalDivider()
                Text(stringResource(R.string.settings_auto_backup), style = MaterialTheme.typography.titleSmall)
                Hint(
                    state.lastAutoBackup?.let { stringResource(R.string.settings_auto_backup_last, formatTime(it)) }
                        ?: stringResource(R.string.settings_auto_backup_none),
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = viewModel::backupNow, enabled = !state.busy) {
                        Text(stringResource(R.string.settings_auto_backup_now))
                    }
                    TextButton(onClick = { confirm = Confirm.RESTORE_AUTO }, enabled = !state.busy && state.lastAutoBackup != null) {
                        Text(stringResource(R.string.settings_auto_backup_restore))
                    }
                }
            }

            Section(stringResource(R.string.settings_stats_export)) {
                Hint(stringResource(R.string.settings_stats_export_desc))
                OutlinedButton(onClick = { statsLauncher.launch("toeic-question-stats-${LocalDate.now().format(FILE_DATE)}.csv") }, enabled = !state.busy) {
                    Text(stringResource(R.string.settings_stats_export_button))
                }
            }

            Section(stringResource(R.string.settings_import)) {
                Hint(stringResource(R.string.settings_import_desc))
                OutlinedButton(onClick = { importLauncher.launch(arrayOf("application/zip", "application/x-zip-compressed", "application/octet-stream")) }, enabled = !state.busy) {
                    Text(stringResource(R.string.settings_import_pick))
                }
            }

            Section(stringResource(R.string.settings_danger)) {
                Hint(stringResource(R.string.settings_reset_desc))
                Button(
                    onClick = { confirm = Confirm.RESET_1 },
                    enabled = !state.busy,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error, contentColor = MaterialTheme.colorScheme.onError),
                ) { Text(stringResource(R.string.settings_reset)) }
            }
        }
    }

    if (state.busy) {
        AlertDialog(
            onDismissRequest = {},
            confirmButton = {},
            text = {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    CircularProgressIndicator()
                    Text(stringResource(R.string.settings_working))
                }
            },
        )
    }

    confirm?.let { which ->
        ConfirmDialog(
            which = which,
            onDismiss = { confirm = null },
            onConfirm = {
                confirm = null
                when (which) {
                    Confirm.RESTORE_FILE -> pendingRestore?.let(viewModel::restoreFrom)
                    Confirm.RESTORE_AUTO -> viewModel.restoreLatestAuto()
                    Confirm.RESET_1 -> confirm = Confirm.RESET_2
                    Confirm.RESET_2 -> viewModel.resetProgress()
                }
            },
        )
    }

    state.message?.let { MessageDialog(it, viewModel::onMessageShown) }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
            content()
        }
    }
}

@Composable
private fun Hint(text: String) {
    Text(text, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun <T> Chips(options: List<T>, selected: T, label: @Composable (T) -> String, onSelect: (T) -> Unit) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { option ->
            FilterChip(selected = option == selected, onClick = { onSelect(option) }, label = { Text(label(option)) })
        }
    }
}

@Composable
private fun ThemeOptions(selected: ThemeMode, onSelect: (ThemeMode) -> Unit) {
    Column(Modifier.selectableGroup()) {
        ThemeMode.entries.forEach { mode ->
            Row(
                Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .selectable(selected = mode == selected, onClick = { onSelect(mode) }, role = Role.RadioButton),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                RadioButton(selected = mode == selected, onClick = null)
                Text(stringResource(mode.labelRes()), style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
private fun TtsStatus(tts: TtsState, accent: Accent, onInstall: () -> Unit) {
    when (tts) {
        TtsState.Initializing -> Hint(stringResource(R.string.settings_tts_checking))
        is TtsState.Ready -> {
            Hint(stringResource(R.string.settings_tts_ready, tts.voiceCount))
            if ((tts.perAccent[accent] ?: 0) == 0) {
                Text(
                    stringResource(R.string.settings_tts_no_accent, accent.name),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.tertiary,
                )
            }
        }
        is TtsState.Unavailable -> Box {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    stringResource(R.string.settings_tts_missing),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error,
                )
                Button(onClick = onInstall) { Text(stringResource(R.string.settings_tts_install)) }
            }
        }
    }
}

@Composable
private fun accentLabel(accent: Accent, tts: TtsState): String {
    val name = stringResource(
        when (accent) {
            Accent.US -> R.string.accent_us
            Accent.UK -> R.string.accent_uk
            Accent.AU -> R.string.accent_au
            Accent.CA -> R.string.accent_ca
        },
    )
    val count = (tts as? TtsState.Ready)?.perAccent?.get(accent) ?: return name
    return "$name ($count)"
}

@Composable
private fun RateSlider(rate: Float, onChange: (Float) -> Unit) {
    // Local value while dragging; saved when the finger lifts.
    var value by remember(rate) { mutableFloatStateOf(rate) }
    Column {
        Text(stringResource(R.string.settings_tts_rate, value), style = MaterialTheme.typography.titleSmall)
        Slider(
            value = value,
            onValueChange = { value = (it * 20).roundToInt() / 20f },
            onValueChangeFinished = { onChange(value) },
            valueRange = 0.5f..1.5f,
            steps = 19,
        )
    }
}

@Composable
private fun RetentionSlider(retention: Float, onChange: (Float) -> Unit) {
    var value by remember(retention) { mutableFloatStateOf(retention) }
    Column {
        Text(stringResource(R.string.settings_retention, (value * 100).roundToInt()), style = MaterialTheme.typography.titleSmall)
        Slider(
            value = value,
            onValueChange = { value = (it * 100).roundToInt() / 100f },
            onValueChangeFinished = { onChange(value) },
            valueRange = 0.8f..0.95f,
            steps = 14,
        )
        Text(stringResource(R.string.settings_retention_desc), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun ConfirmDialog(which: Confirm, onDismiss: () -> Unit, onConfirm: () -> Unit) {
    val (title, body, action) = when (which) {
        Confirm.RESTORE_FILE, Confirm.RESTORE_AUTO -> Triple(R.string.settings_restore_title, R.string.settings_restore_body, R.string.settings_restore_confirm)
        Confirm.RESET_1 -> Triple(R.string.settings_reset_title, R.string.settings_reset_body1, R.string.settings_reset_next)
        Confirm.RESET_2 -> Triple(R.string.settings_reset_title2, R.string.settings_reset_body2, R.string.settings_reset_confirm)
    }
    val destructive = which != Confirm.RESET_1
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(title)) },
        text = { Text(stringResource(body)) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(stringResource(action), color = if (destructive) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) } },
    )
}

@Composable
private fun MessageDialog(message: SettingsMessage, onDismiss: () -> Unit) {
    val (title, body) = when (message) {
        is SettingsMessage.BackupSaved -> stringResource(R.string.settings_msg_saved) to stringResource(R.string.settings_msg_saved_body, message.bytes / 1024 + 1)
        is SettingsMessage.StatsSaved -> stringResource(R.string.settings_msg_saved) to stringResource(R.string.settings_stats_saved_body, message.questions)
        is SettingsMessage.Restored -> stringResource(R.string.settings_msg_restored) to
            stringResource(R.string.settings_msg_restored_body, message.rows, formatTime(message.createdAt))
        is SettingsMessage.Imported -> stringResource(R.string.settings_msg_imported) to with(message.result) {
            stringResource(R.string.settings_msg_imported_body, groups, questions, tests, vocab, grammar, swTasks, units, mediaFiles) +
                warnings.take(MAX_LINES).joinToString("") { "\n• $it" }
        }
        is SettingsMessage.ImportFailed -> stringResource(R.string.settings_msg_import_failed) to
            message.errors.take(MAX_LINES).joinToString("\n") { "• $it" } + if (message.errors.size > MAX_LINES) "\n…" else ""
        SettingsMessage.ProgressReset -> stringResource(R.string.settings_msg_reset) to stringResource(R.string.settings_msg_reset_body)
        is SettingsMessage.Failed -> stringResource(R.string.settings_msg_failed) to message.reason
    }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(body, modifier = Modifier.verticalScroll(rememberScrollState())) },
        confirmButton = { TextButton(onClick = onDismiss) { Text(stringResource(R.string.ok)) } },
    )
}

internal fun ThemeMode.labelRes(): Int = when (this) {
    ThemeMode.SYSTEM -> R.string.theme_system
    ThemeMode.LIGHT -> R.string.theme_light
    ThemeMode.DARK -> R.string.theme_dark
}

private fun fontLabel(scale: Float): Int = when (scale) {
    0.85f -> R.string.font_small
    1f -> R.string.font_normal
    1.15f -> R.string.font_large
    1.3f -> R.string.font_larger
    else -> R.string.font_largest
}

private fun formatTime(millis: Long): String =
    if (millis <= 0) "?" else SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(millis))

private val FONT_SCALES = listOf(0.85f, 1f, 1.15f, 1.3f, 1.5f)
private val NEW_CARDS = listOf(5, 10, 15, 20, 30)
private val MAX_REVIEWS = listOf(50, 100, 200, 500)
private val FILE_DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyyMMdd")
private const val TTS_SETTINGS = "com.android.settings.TTS_SETTINGS"
private const val MAX_LINES = 8
