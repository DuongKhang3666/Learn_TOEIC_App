package com.khang.toeic.feature.grammar

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.GrammarRepository
import com.khang.toeic.core.data.PracticeLauncher
import com.khang.toeic.core.data.PracticeStatsRepository
import com.khang.toeic.core.database.dao.SkillAccuracy
import com.khang.toeic.core.model.GrammarTopic
import com.khang.toeic.navigation.GrammarLessonRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/** A lesson with its exercise count and the user's accuracy on its skill tag. */
data class GrammarTopicItem(val topic: GrammarTopic, val exercises: Int, val accuracy: SkillAccuracy?)

data class GrammarListUiState(val loading: Boolean = true, val topics: List<GrammarTopicItem> = emptyList())

@HiltViewModel
class GrammarListViewModel @Inject constructor(
    grammar: GrammarRepository,
    stats: PracticeStatsRepository,
) : ViewModel() {
    val state: StateFlow<GrammarListUiState> = combine(
        grammar.observeTopics(),
        stats.observePracticeCountBySkill(),
        stats.observeAccuracyBySkill(),
    ) { topics, counts, accuracy ->
        GrammarListUiState(
            loading = false,
            topics = topics.map { GrammarTopicItem(it, counts[it.skillTag] ?: 0, accuracy[it.skillTag]) },
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GrammarListUiState())
}

data class GrammarLessonUiState(
    val loading: Boolean = true,
    val item: GrammarTopicItem? = null,
    val starting: Boolean = false,
    val startedAttemptId: Long? = null,
    val nothingToPractice: Boolean = false,
)

@HiltViewModel
class GrammarLessonViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    grammar: GrammarRepository,
    stats: PracticeStatsRepository,
    private val launcher: PracticeLauncher,
) : ViewModel() {

    private val topicId = savedStateHandle.toRoute<GrammarLessonRoute>().topicId
    private val session = MutableStateFlow(GrammarLessonUiState())

    val state: StateFlow<GrammarLessonUiState> = combine(
        flow { emit(grammar.getTopic(topicId)) },
        stats.observePracticeCountBySkill(),
        stats.observeAccuracyBySkill(),
        session,
    ) { topic, counts, accuracy, s ->
        s.copy(
            loading = false,
            item = topic?.let { GrammarTopicItem(it, counts[it.skillTag] ?: 0, accuracy[it.skillTag]) },
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), GrammarLessonUiState())

    fun practice() {
        val tag = state.value.item?.topic?.skillTag ?: return
        if (session.value.starting) return
        session.update { it.copy(starting = true) }
        viewModelScope.launch {
            val id = launcher.startGrammar(tag)
            session.update { it.copy(starting = false, startedAttemptId = id, nothingToPractice = id == null) }
        }
    }

    fun onNavigated() = session.update { it.copy(startedAttemptId = null) }
    fun messageShown() = session.update { it.copy(nothingToPractice = false) }
}
