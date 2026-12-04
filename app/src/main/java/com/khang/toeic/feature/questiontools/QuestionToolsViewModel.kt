package com.khang.toeic.feature.questiontools

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.BookmarkRepository
import com.khang.toeic.core.data.VocabNotebookRepository
import com.khang.toeic.core.data.VocabRepository
import com.khang.toeic.core.model.VocabItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BookmarkEditor(val questionId: String, val note: String, val exists: Boolean)

data class LookupUi(
    val word: String,
    val loading: Boolean = true,
    val item: VocabItem? = null,
    val inNotebook: Boolean = false,
)

data class QuestionToolsUiState(
    val editor: BookmarkEditor? = null,
    val lookup: LookupUi? = null,
)

/**
 * Bookmarks with notes and tap-to-lookup, shared by every screen that shows questions
 * (practice session, review, question detail). One instance per screen.
 */
@HiltViewModel
class QuestionToolsViewModel @Inject constructor(
    private val bookmarks: BookmarkRepository,
    private val vocab: VocabRepository,
    private val notebook: VocabNotebookRepository,
) : ViewModel() {

    val bookmarked: StateFlow<Set<String>> = bookmarks.observeBookmarkedQuestionIds()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptySet())

    private val _state = MutableStateFlow(QuestionToolsUiState())
    val state: StateFlow<QuestionToolsUiState> = _state.asStateFlow()

    private var lookupJob: Job? = null

    // ------------------------------------------------------------------ Bookmarks

    fun editBookmark(questionId: String) {
        viewModelScope.launch {
            val exists = questionId in bookmarks.observeBookmarkedQuestionIds().first()
            val note = if (exists) bookmarks.getQuestionNote(questionId).orEmpty() else ""
            _state.update { it.copy(editor = BookmarkEditor(questionId, note, exists)) }
        }
    }

    fun saveBookmark(note: String) {
        val editor = _state.value.editor ?: return
        _state.update { it.copy(editor = null) }
        viewModelScope.launch { bookmarks.setQuestionBookmark(editor.questionId, note) }
    }

    fun removeBookmark() {
        val editor = _state.value.editor ?: return
        _state.update { it.copy(editor = null) }
        viewModelScope.launch { bookmarks.removeQuestionBookmark(editor.questionId) }
    }

    fun dismissEditor() = _state.update { it.copy(editor = null) }

    // ------------------------------------------------------------------ Lookup

    fun lookup(word: String) {
        val clean = word.trim()
        if (clean.isEmpty()) return
        lookupJob?.cancel()
        _state.update { it.copy(lookup = LookupUi(clean)) }
        lookupJob = viewModelScope.launch {
            val item = vocab.lookup(clean)
            val inNotebook = item != null && notebook.observeInNotebook(item.id).first()
            _state.update { it.copy(lookup = LookupUi(clean, loading = false, item = item, inNotebook = inNotebook)) }
        }
    }

    fun addToNotebook() {
        val item = _state.value.lookup?.item ?: return
        viewModelScope.launch {
            notebook.add(item.id)
            _state.update { s -> s.copy(lookup = s.lookup?.copy(inNotebook = true)) }
        }
    }

    fun dismissLookup() {
        lookupJob?.cancel()
        _state.update { it.copy(lookup = null) }
    }
}
