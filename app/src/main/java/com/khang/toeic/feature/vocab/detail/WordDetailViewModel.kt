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
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WordDetailUiState(
    val loading: Boolean = true,
    val word: StudyWord? = null,
    /** Sentences from in-app questions that use this word. */
    val appExamples: List<String> = emptyList(),
)

@HiltViewModel
class WordDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val repository: VocabStudyRepository,
    private val speaker: WordSpeaker,
    private val questions: com.khang.toeic.core.data.QuestionRepository,
) : ViewModel() {

    private val vocabId = savedStateHandle.toRoute<WordDetailRoute>().vocabId
    private var speakJob: Job? = null

    private val examples = kotlinx.coroutines.flow.MutableStateFlow<List<String>>(emptyList())

    val state: StateFlow<WordDetailUiState> = kotlinx.coroutines.flow.combine(repository.observeWords(), examples) { all, ex ->
        WordDetailUiState(loading = false, word = all.firstOrNull { it.vocab.id == vocabId }, appExamples = ex)
    }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), WordDetailUiState())

    init {
        speaker.warmUp()
        viewModelScope.launch {
            val word = repository.getAllVocab().firstOrNull { it.id == vocabId }?.word ?: return@launch
            examples.value = questions.examplesFor(word)
        }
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
