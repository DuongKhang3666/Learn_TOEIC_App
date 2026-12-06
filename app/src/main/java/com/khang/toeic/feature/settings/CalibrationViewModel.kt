package com.khang.toeic.feature.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.LearningProgressRepository
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.scoring.Calibration
import com.khang.toeic.core.scoring.RealScore
import com.khang.toeic.core.scoring.RealScoreSource
import com.khang.toeic.core.scoring.ScoreConverter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

data class CalibrationUiState(
    val loading: Boolean = true,
    val scores: List<RealScore> = emptyList(),
    val calibration: Calibration = Calibration.NONE,
    val today: LocalDate = LocalDate.now(),
)

/** Input check for a new real score; null fields mean "invalid". */
data class RealScoreInput(val date: LocalDate?, val listening: Int?, val reading: Int?) {
    val valid: Boolean get() = date != null && listening != null && reading != null

    companion object {
        fun parse(date: String, listening: String, reading: String, today: LocalDate) = RealScoreInput(
            runCatching { LocalDate.parse(date.trim()) }.getOrNull()?.takeIf { !it.isAfter(today) },
            section(listening),
            section(reading),
        )

        /** TOEIC section scores are 5..495 in steps of 5. */
        private fun section(text: String) = text.trim().toIntOrNull()
            ?.takeIf { it in ScoreConverter.SECTION_MIN..ScoreConverter.SECTION_MAX && it % 5 == 0 }
    }
}

@HiltViewModel
class CalibrationViewModel @Inject constructor(
    private val prefs: UserPreferencesRepository,
    progress: LearningProgressRepository,
    private val clock: Clock,
) : ViewModel() {

    val uiState: StateFlow<CalibrationUiState> =
        combine(prefs.userPreferences, progress.observeCalibration()) { p, cal ->
            CalibrationUiState(false, p.realScores, cal, LocalDate.now(clock))
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CalibrationUiState())

    fun add(input: RealScoreInput, source: RealScoreSource) {
        if (!input.valid) return
        viewModelScope.launch { prefs.addRealScore(RealScore(input.date!!, input.listening!!, input.reading!!, source)) }
    }

    fun remove(score: RealScore) {
        viewModelScope.launch { prefs.removeRealScore(score) }
    }
}
