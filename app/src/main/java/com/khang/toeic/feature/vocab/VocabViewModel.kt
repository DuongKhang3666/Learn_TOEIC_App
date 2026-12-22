package com.khang.toeic.feature.vocab

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.data.VocabSummary
import com.khang.toeic.core.data.WordStatus
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.feature.vocab.study.StudyMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class TopicProgress(val topic: String, val total: Int, val inNotebook: Int, val known: Int)

data class VocabUiState(
    val loading: Boolean = true,
    val summary: VocabSummary = VocabSummary(),
    val newPerDay: Int = 0,
    val mode: StudyMode = StudyMode.FLIP,
    val topics: List<TopicProgress> = emptyList(),
    /** Words forgotten again and again. */
    val leeches: Int = 0,
)

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class VocabViewModel @Inject constructor(
    repository: VocabStudyRepository,
    preferences: UserPreferencesRepository,
) : ViewModel() {

    private val mode = MutableStateFlow(StudyMode.FLIP)

    private val summary = preferences.userPreferences.map { it.newCardsPerDay }.distinctUntilChanged()
        .flatMapLatest { n -> repository.observeSummary(n).map { n to it } }

    private val topics = repository.observeWords().map { words ->
        words.groupBy { it.vocab.topic }.map { (topic, list) ->
            TopicProgress(
                topic = topic,
                total = list.size,
                inNotebook = list.count { it.status != WordStatus.UNSTARTED },
                known = list.count { it.status == WordStatus.KNOWN },
            )
        }.sortedBy { it.topic }
    }

    val state: StateFlow<VocabUiState> = combine(summary, topics, mode, repository.observeLeeches()) { (n, s), t, m, l ->
        VocabUiState(loading = false, summary = s, newPerDay = n, mode = m, topics = t, leeches = l.size)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), VocabUiState())

    fun setMode(value: StudyMode) {
        mode.value = value
    }
}
