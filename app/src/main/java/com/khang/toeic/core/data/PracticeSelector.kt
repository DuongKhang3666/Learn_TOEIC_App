package com.khang.toeic.core.data

import com.khang.toeic.core.model.QuestionGroup
import kotlin.random.Random

enum class DifficultyFilter(val range: IntRange) {
    ALL(1..5),
    EASY(1..2),
    MEDIUM(3..3),
    HARD(4..5),
}

enum class PracticeSource {
    /** Everything, questions not yet done first. */
    ALL,

    /** Only groups with no answered question. */
    UNSEEN,

    /** Only questions currently in the mistake notebook. */
    MISTAKES,
}

/** @param questionCount target number of questions; null = every matching question. */
data class PracticeFilter(
    val questionCount: Int? = 10,
    val difficulty: DifficultyFilter = DifficultyFilter.ALL,
    val topic: String? = null,
    val source: PracticeSource = PracticeSource.ALL,
)

/** Picks the groups for a practice session (spec 5.3). Pure, so it is unit-tested. */
object PracticeSelector {

    fun matching(
        groups: List<QuestionGroup>,
        filter: PracticeFilter,
        answeredIds: Set<String>,
        openMistakeIds: Set<String>,
    ): List<QuestionGroup> {
        val filtered = groups
            .filter { it.difficulty in filter.difficulty.range }
            .filter { filter.topic == null || it.topic == filter.topic }
        return when (filter.source) {
            PracticeSource.ALL -> filtered
            PracticeSource.UNSEEN -> filtered.filter { g -> g.questions.none { it.id in answeredIds } }
            PracticeSource.MISTAKES -> filtered.restrictTo(openMistakeIds)
        }
    }

    fun select(
        groups: List<QuestionGroup>,
        filter: PracticeFilter,
        answeredIds: Set<String>,
        openMistakeIds: Set<String>,
        random: Random = Random.Default,
    ): List<QuestionGroup> {
        val candidates = matching(groups, filter, answeredIds, openMistakeIds)
        // Unseen material first, each half shuffled so repeated sessions differ.
        val (seen, unseen) = candidates.partition { g -> g.questions.any { it.id in answeredIds } }
        val ordered = unseen.shuffled(random) + seen.shuffled(random)
        val target = filter.questionCount ?: return ordered
        val picked = mutableListOf<QuestionGroup>()
        var count = 0
        for (group in ordered) {
            if (count >= target) break
            picked += group
            count += group.questions.size
        }
        return picked
    }
}
