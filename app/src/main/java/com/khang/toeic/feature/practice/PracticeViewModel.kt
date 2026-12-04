package com.khang.toeic.feature.practice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.data.Attempt
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.data.BookmarkRepository
import com.khang.toeic.core.data.GrammarRepository
import com.khang.toeic.core.data.MistakeRepository
import com.khang.toeic.core.data.PracticeStatsRepository
import com.khang.toeic.core.data.QuestionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

data class PartProgress(val part: Int, val total: Int, val answered: Int)

data class PracticeUiState(
    val loading: Boolean = true,
    val parts: List<PartProgress> = (1..7).map { PartProgress(it, 0, 0) },
    val openMistakes: Int = 0,
    val bookmarks: Int = 0,
    val grammarTopics: Int = 0,
    val inProgress: Attempt? = null,
)

@HiltViewModel
class PracticeViewModel @Inject constructor(
    questions: QuestionRepository,
    stats: PracticeStatsRepository,
    mistakes: MistakeRepository,
    bookmarks: BookmarkRepository,
    attempts: AttemptRepository,
    grammar: GrammarRepository,
) : ViewModel() {

    private val base = combine(
        questions.observeQuestionCountByPart(),
        stats.observeAnsweredCountByPart(),
        mistakes.observeOpenCount(),
        bookmarks.observeQuestionCount(),
        attempts.observeInProgress(),
    ) { totals, answered, openMistakes, bookmarkCount, inProgress ->
        val totalOf = totals.associate { it.part to it.count }
        val answeredOf = answered.associate { it.part to it.count }
        PracticeUiState(
            loading = false,
            parts = (1..7).map { PartProgress(it, totalOf[it] ?: 0, answeredOf[it] ?: 0) },
            openMistakes = openMistakes,
            bookmarks = bookmarkCount,
            inProgress = inProgress,
        )
    }

    val state: StateFlow<PracticeUiState> = combine(base, grammar.observeTopics()) { s, topics ->
        s.copy(grammarTopics = topics.size)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PracticeUiState())
}
