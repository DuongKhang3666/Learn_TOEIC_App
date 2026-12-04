package com.khang.toeic.feature.vocab.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.StudyWord
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.feature.vocab.WordSpeaker
import com.khang.toeic.navigation.WordDetailRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WordDetailUiState(val loading: Boolean = true, val word: StudyWord? = null)

@HiltViewModel
class WordDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: VocabStudyRepository,
    private val speaker: WordSpeaker,
) : ViewModel() {

    private val vocabId = savedStateHandle.toRoute<WordDetailRoute>().vocabId
    private var speakJob: Job? = null

    val state: StateFlow<WordDetailUiState> = repository.observeWords()
        .map { all -> WordDetailUiState(loading = false, word = all.firstOrNull { it.vocab.id == vocabId }) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), WordDetailUiState())

    init {
        speaker.warmUp()
    }

    fun speak(text: String) {
        speakJob?.cancel()
        speakJob = viewModelScope.launch { speaker.speak(text) }
    }

    fun add() {
        viewModelScope.launch { repository.add(vocabId) }
    }

    fun remove() {
        viewModelScope.launch { repository.remove(vocabId) }
    }

    override fun onCleared() = speaker.stop()
}
