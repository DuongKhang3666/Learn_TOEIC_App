package com.khang.toeic.feature.vocab.list

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.khang.toeic.core.data.LEECH_LAPSES
import com.khang.toeic.core.data.StudyWord
import com.khang.toeic.core.data.VocabRepository
import com.khang.toeic.core.data.VocabStudyRepository
import com.khang.toeic.core.data.WordStatus
import com.khang.toeic.navigation.VocabListRoute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

/** IN_NOTEBOOK = every word with a card; the others match [WordStatus]. */
/** LEECH = forgotten [LEECH_LAPSES]+ times after learning ("từ hay quên"). */
enum class ListFilter { ALL, IN_NOTEBOOK, NEW, LEARNING, KNOWN, UNSTARTED, LEECH }

data class VocabListUiState(
    val loading: Boolean = true,
    val topic: String? = null,
    val query: String = "",
    val filter: ListFilter = ListFilter.ALL,
    val words: List<StudyWord> = emptyList(),
    /** Words of this topic not in the notebook yet. */
    val topicUnstarted: Int = 0,
    val addedMessage: Int? = null,
)

@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
@HiltViewModel
class VocabListViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val study: VocabStudyRepository,
    private val vocab: VocabRepository,
) : ViewModel() {

    private val route = savedStateHandle.toRoute<VocabListRoute>()
    private val topic = route.topic
    private val query = MutableStateFlow("")
    private val filter = MutableStateFlow(
        when {
            route.leeches -> ListFilter.LEECH
            topic == null -> ListFilter.IN_NOTEBOOK
            else -> ListFilter.ALL
        },
    )
    private val added = MutableStateFlow<Int?>(null)

    /** Ids matching the search (FTS over word, meaning, example); null = no search. */
    private val matches = query.debounce(200).mapLatest { q ->
        if (q.isBlank()) null else vocab.search(q, SEARCH_LIMIT).mapTo(HashSet()) { it.id }
    }.onStart { emit(null) }

    val state: StateFlow<VocabListUiState> = combine(study.observeWords(), query, filter, matches, added) { all, q, f, ids, msg ->
        val inScope = if (topic == null) all else all.filter { it.vocab.topic == topic }
        val shown = inScope
            .filter { ids == null || it.vocab.id in ids }
            .filter { f.accepts(it) }
            .let { list -> if (f == ListFilter.LEECH) list.sortedByDescending { it.card?.lapses ?: 0 } else list }
        VocabListUiState(
            loading = false,
            topic = topic,
            query = q,
            filter = f,
            words = shown,
            topicUnstarted = if (topic == null) 0 else inScope.count { it.status == WordStatus.UNSTARTED },
            addedMessage = msg,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), VocabListUiState(topic = topic))

    fun setQuery(value: String) = query.update { value }
    fun setFilter(value: ListFilter) = filter.update { value }

    fun addTopic() {
        val t = topic ?: return
        viewModelScope.launch { added.value = study.addTopic(t) }
    }

    fun add(word: StudyWord) {
        viewModelScope.launch { study.add(word.vocab.id) }
    }

    fun messageShown() {
        added.value = null
    }

    private companion object {
        const val SEARCH_LIMIT = 500
    }
}

fun ListFilter.accepts(word: StudyWord): Boolean =
    if (this == ListFilter.LEECH) (word.card?.lapses ?: 0) >= LEECH_LAPSES else accepts(word.status)

fun ListFilter.accepts(status: WordStatus): Boolean = when (this) {
    ListFilter.LEECH -> false
    ListFilter.ALL -> true
    ListFilter.IN_NOTEBOOK -> status != WordStatus.UNSTARTED
    ListFilter.NEW -> status == WordStatus.NEW
    ListFilter.LEARNING -> status == WordStatus.LEARNING
    ListFilter.KNOWN -> status == WordStatus.KNOWN
    ListFilter.UNSTARTED -> status == WordStatus.UNSTARTED
}
