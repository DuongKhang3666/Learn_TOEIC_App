package com.khang.toeic.feature.settings

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.audio.SpeechClips
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.audio.TtsEngine
import com.khang.toeic.core.audio.TtsState
import com.khang.toeic.core.audio.VoiceGender
import com.khang.toeic.core.audio.VoiceSpec
import com.khang.toeic.core.backup.BackupManager
import com.khang.toeic.core.content.ContentImporter
import com.khang.toeic.core.content.ImportResult
import com.khang.toeic.core.datastore.ThemeMode
import com.khang.toeic.core.datastore.UserPreferences
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.Accent
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.FileNotFoundException
import javax.inject.Inject

/** One-off result shown in a dialog after a long action. */
sealed interface SettingsMessage {
    data class BackupSaved(val bytes: Int) : SettingsMessage
    data class StatsSaved(val questions: Int) : SettingsMessage
    data class Restored(val rows: Int, val createdAt: Long) : SettingsMessage
    data class Imported(val result: ImportResult.Success) : SettingsMessage
    data class ImportFailed(val errors: List<String>) : SettingsMessage
    data object ProgressReset : SettingsMessage
    data class Failed(val reason: String) : SettingsMessage
}

data class SettingsUiState(
    val loading: Boolean = true,
    val prefs: UserPreferences = UserPreferences(),
    val tts: TtsState = TtsState.Initializing,
    /** Time of the newest automatic backup, null if none yet. */
    val lastAutoBackup: Long? = null,
    val busy: Boolean = false,
    val message: SettingsMessage? = null,
    /** Neural recordings installed from a voice pack (weakness #1). */
    val voiceClips: Int = 0,
    val bundledVoiceClips: Int = 0,
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val preferences: UserPreferencesRepository,
    private val tts: TtsEngine,
    private val backups: BackupManager,
    private val importer: ContentImporter,
    private val speechClips: SpeechClips,
    private val attempts: AttemptRepository,
) : ViewModel() {

    private val local = MutableStateFlow(LocalState())

    private data class LocalState(val lastAutoBackup: Long? = null, val busy: Boolean = false, val message: SettingsMessage? = null, val voiceClips: Int = 0, val bundledVoiceClips: Int = 0)

    val uiState: StateFlow<SettingsUiState> = combine(preferences.userPreferences, tts.state, local) { prefs, ttsState, l ->
        SettingsUiState(false, prefs, ttsState, l.lastAutoBackup, l.busy, l.message, l.voiceClips, l.bundledVoiceClips)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SettingsUiState())

    private var speakJob: Job? = null

    init {
        tts.ensureStarted()
        refreshAutoBackups()
        refreshVoiceClips()
    }

    private fun refreshVoiceClips() = launch {
        val (n, bundled) = withContext(Dispatchers.IO) { speechClips.count() to speechClips.bundledCount() }
        local.update { it.copy(voiceClips = n, bundledVoiceClips = bundled) }
    }

    fun deleteVoicePack() = launch {
        withContext(Dispatchers.IO) { speechClips.deleteAll() }
        refreshVoiceClips()
    }

    // ------------------------------------------------------------------ Display

    fun setTheme(mode: ThemeMode) = launch { preferences.setThemeMode(mode) }
    fun setFontScale(scale: Float) = launch { preferences.setFontScale(scale) }

    // ------------------------------------------------------------------ Voice

    fun setAccent(accent: Accent) = launch { preferences.setPreferredAccent(accent) }
    fun setTtsRate(rate: Float) = launch { preferences.setTtsRate(rate) }

    fun setDesiredRetention(value: Float) = launch { preferences.setDesiredRetention(value) }

    fun testVoice() {
        speakJob?.cancel()
        speakJob = viewModelScope.launch {
            val prefs = preferences.userPreferences.first()
            tts.speak(SAMPLE, VoiceSpec(prefs.preferredAccent, VoiceGender.NEUTRAL), prefs.ttsRate)
        }
    }

    /** After installing voice data the engine must be re-created to see it. */
    fun recheckTts() {
        if (tts.state.value is TtsState.Ready) return
        tts.restart()
    }

    // ------------------------------------------------------------------ Flashcards

    fun setCardLimits(newPerDay: Int? = null, maxReviews: Int? = null) {
        val p = uiState.value.prefs
        launch { preferences.setCardLimits(newPerDay ?: p.newCardsPerDay, maxReviews ?: p.maxReviewsPerDay) }
    }

    // ------------------------------------------------------------------ Data

    fun exportTo(uri: Uri) = runBusy {
        val text = backups.createBackup()
        withContext(Dispatchers.IO) {
            val out = context.contentResolver.openOutputStream(uri, "wt") ?: throw FileNotFoundException(uri.toString())
            out.bufferedWriter().use { it.write(text) }
        }
        SettingsMessage.BackupSaved(text.length)
    }

    fun exportStatsTo(uri: Uri) = runBusy {
        val csv = attempts.questionStatsCsv()
        withContext(Dispatchers.IO) {
            val out = context.contentResolver.openOutputStream(uri, "wt") ?: throw FileNotFoundException(uri.toString())
            out.bufferedWriter().use { it.write(csv) }
        }
        SettingsMessage.StatsSaved(csv.lines().count { it.isNotBlank() } - 1)
    }

    fun restoreFrom(uri: Uri) = runBusy {
        val text = withContext(Dispatchers.IO) {
            context.contentResolver.openInputStream(uri)?.use { it.bufferedReader().readText() }
        } ?: throw FileNotFoundException(uri.toString())
        val summary = backups.restore(text)
        SettingsMessage.Restored(summary.rows, summary.createdAt)
    }

    fun restoreLatestAuto() = runBusy {
        val file = backups.autoBackups().firstOrNull() ?: throw FileNotFoundException("no automatic backup")
        val summary = backups.restore(withContext(Dispatchers.IO) { file.readText() })
        SettingsMessage.Restored(summary.rows, summary.createdAt)
    }

    fun backupNow() = runBusy {
        val file = backups.writeAutoBackup()
        SettingsMessage.BackupSaved(file.length().toInt())
    }

    fun importPack(uri: Uri) = runBusy {
        val result = withContext(Dispatchers.IO) {
            context.contentResolver.openInputStream(uri)?.use { importer.import(it) }
        } ?: throw FileNotFoundException(uri.toString())
        refreshVoiceClips()
        when (result) {
            is ImportResult.Success -> SettingsMessage.Imported(result)
            is ImportResult.Failure -> SettingsMessage.ImportFailed(result.errors)
        }
    }

    fun resetProgress() = runBusy {
        backups.resetProgress()
        SettingsMessage.ProgressReset
    }

    fun onMessageShown() = local.update { it.copy(message = null) }

    private fun runBusy(block: suspend () -> SettingsMessage) {
        if (local.value.busy) return
        local.update { it.copy(busy = true) }
        viewModelScope.launch {
            val message = try {
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                SettingsMessage.Failed(e.message ?: e.toString())
            }
            local.update { it.copy(busy = false, message = message) }
            refreshAutoBackups()
        }
    }

    private fun refreshAutoBackups() {
        viewModelScope.launch {
            val newest = withContext(Dispatchers.IO) { backups.autoBackups().firstOrNull()?.lastModified() }
            local.update { it.copy(lastAutoBackup = newest) }
        }
    }

    private fun launch(block: suspend () -> Unit) {
        viewModelScope.launch { block() }
    }

    override fun onCleared() {
        speakJob?.cancel()
    }

    private companion object {
        const val SAMPLE = "Hello! This is how the listening voice will sound in your practice."
    }
}
