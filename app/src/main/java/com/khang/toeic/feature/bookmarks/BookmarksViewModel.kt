package com.khang.toeic.feature.bookmarks

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.BookmarkRepository
import com.khang.toeic.core.data.PracticeLauncher
import com.khang.toeic.core.data.QuestionBookmark
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BookmarksUiState(
    val loading: Boolean = true,
    val items: List<QuestionBookmark> = emptyList(),
    val starting: Boolean = false,
    val startedAttemptId: Long? = null,
)

@HiltViewModel
class BookmarksViewModel @Inject constructor(
    bookmarks: BookmarkRepository,
    private val launcher: PracticeLauncher,
) : ViewModel() {

    private val controls = MutableStateFlow(BookmarksUiState())

    val state: StateFlow<BookmarksUiState> = combine(controls, bookmarks.observeQuestionBookmarks()) { c, items ->
        c.copy(loading = false, items = items)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), BookmarksUiState())

    fun practice() {
        if (controls.value.starting) return
        controls.update { it.copy(starting = true) }
        viewModelScope.launch {
            val id = launcher.startBookmarks()
            controls.update { it.copy(starting = false, startedAttemptId = id) }
        }
    }

    fun onNavigated() = controls.update { it.copy(startedAttemptId = null) }
}
