package com.khang.toeic.core.data

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SessionMode
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import kotlin.random.Random

/** What a practice setup screen filters from. */
data class PracticePool(
    val groups: List<QuestionGroup>,
    val answeredIds: Set<String>,
    val openMistakeIds: Set<String>,
) {
    fun matching(filter: PracticeFilter) = PracticeSelector.matching(groups, filter, answeredIds, openMistakeIds)
    val topics: List<String> get() = groups.map { it.topic }.distinct().sorted()
}

/** Builds practice attempts (by Part, from the mistake notebook, from bookmarks). */
class PracticeLauncher @Inject constructor(
    private val questions: QuestionRepository,
    private val attempts: AttemptRepository,
    private val mistakes: MistakeRepository,
    private val bookmarks: BookmarkRepository,
    private val stats: PracticeStatsRepository,
) {
    suspend fun pool(part: Int) = PracticePool(
        groups = questions.getPracticeGroups(part),
        answeredIds = stats.getAnsweredQuestionIds(),
        openMistakeIds = mistakes.getOpenIds().toSet(),
    )

    /** @return the new attempt id, or null when nothing matches. */
    suspend fun startPart(part: Int, filter: PracticeFilter, random: Random = Random.Default): Long? {
        val p = pool(part)
        val groups = PracticeSelector.select(p.groups, filter, p.answeredIds, p.openMistakeIds, random)
        if (groups.isEmpty()) return null
        val kind = if (filter.source == PracticeSource.MISTAKES) AttemptKind.REVIEW_MISTAKES else AttemptKind.PRACTICE
        return attempts.start(null, kind, SessionMode.PRACTICE, groups, partFilter = part)
    }

    /** Re-do open mistakes (all Parts, or one), listening first, at most [MAX_REDO] questions. */
    suspend fun startMistakes(part: Int? = null): Long? {
        val groups = questions.getGroupsForQuestions(mistakes.getOpenIds())
            .filter { part == null || it.part == part }
            .sortedBy { it.part }
            .takeQuestions(MAX_REDO)
        if (groups.isEmpty()) return null
        return attempts.start(null, AttemptKind.REVIEW_MISTAKES, SessionMode.PRACTICE, groups, partFilter = part)
    }

    suspend fun startBookmarks(): Long? {
        val ids = bookmarks.observeQuestionBookmarks().first().map { it.questionId }
        val groups = questions.getGroupsForQuestions(ids).sortedBy { it.part }.takeQuestions(MAX_REDO)
        if (groups.isEmpty()) return null
        return attempts.start(null, AttemptKind.PRACTICE, SessionMode.PRACTICE, groups)
    }

    private fun List<QuestionGroup>.takeQuestions(max: Int): List<QuestionGroup> {
        var count = 0
        return takeWhile { g -> (count < max).also { count += g.questions.size } }
    }

    private companion object {
        const val MAX_REDO = 30
    }
}
