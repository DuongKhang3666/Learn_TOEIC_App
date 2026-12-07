package com.khang.toeic.core.data

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.PracticeSpec
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.RoadmapUnit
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
    suspend fun startPart(part: Int, filter: PracticeFilter, random: Random = Random.Default, timed: Boolean = false): Long? {
        val p = pool(part)
        val groups = PracticeSelector.select(p.groups, filter, p.answeredIds, p.openMistakeIds, random)
        if (groups.isEmpty()) return null
        val kind = if (filter.source == PracticeSource.MISTAKES) AttemptKind.REVIEW_MISTAKES else AttemptKind.PRACTICE
        val limit = if (timed) ReadingPace.timeLimitMs(part, groups.sumOf { it.questions.size }) else null
        return attempts.start(null, kind, SessionMode.PRACTICE, groups, partFilter = part, timeLimitMs = limit)
    }

    /**
     * Re-do mistakes (all Parts, or one), listening first, at most [MAX_REDO] questions: those due
     * for review, or every open one when none is due.
     */
    suspend fun startMistakes(part: Int? = null): Long? {
        val due = mistakes.getDueIds()
        val ids = if (due.isNotEmpty()) due else mistakes.getOpenIds()
        val groups = questions.getGroupsForQuestions(ids)
            .filter { part == null || it.part == part }
            .sortedBy { it.part }
            .takeQuestions(MAX_REDO)
        if (groups.isEmpty()) return null
        return attempts.start(null, AttemptKind.REVIEW_MISTAKES, SessionMode.PRACTICE, groups, partFilter = part)
    }

    /**
     * Targeted practice for a weak spot: practice questions with that skill or trap tag across all
     * Parts, unseen first, at most [WEAK_SPOT_COUNT] questions (multi-question groups keep only the
     * matching questions).
     */
    suspend fun startWeakSpot(spot: WeakSpot, random: Random = Random.Default): Long? {
        val answered = stats.getAnsweredQuestionIds()
        val groups = (1..7).flatMap { questions.getPracticeGroups(it) }
            .map { g -> g.copy(questions = g.questions.filter { spot.matches(it.skillTag, it.trapTag) }) }
            .filter { it.questions.isNotEmpty() }
            .shuffled(random)
            .sortedBy { g -> g.questions.count { it.id in answered } } // unseen first
            .takeQuestions(WEAK_SPOT_COUNT)
            .sortedBy { it.part }
        if (groups.isEmpty()) return null
        return attempts.start(null, AttemptKind.PRACTICE, SessionMode.PRACTICE, groups)
    }

    suspend fun startBookmarks(): Long? {
        val ids = bookmarks.observeQuestionBookmarks().first().map { it.questionId }
        val groups = questions.getGroupsForQuestions(ids).sortedBy { it.part }.takeQuestions(MAX_REDO)
        if (groups.isEmpty()) return null
        return attempts.start(null, AttemptKind.PRACTICE, SessionMode.PRACTICE, groups)
    }

    /**
     * Exercises for a grammar lesson: Part 5 questions with [skillTag], plus Part 6 passages that
     * contain one (kept whole, as everywhere). Unseen material first.
     */
    suspend fun startGrammar(skillTag: String, count: Int = GRAMMAR_COUNT, random: Random = Random.Default): Long? {
        val part5 = questions.getPracticeGroups(5)
            .map { g -> g.copy(questions = g.questions.filter { it.skillTag == skillTag }) }
            .filter { it.questions.isNotEmpty() }
        val part6 = questions.getPracticeGroups(6).filter { g -> g.questions.any { it.skillTag == skillTag } }
        val groups = PracticeSelector.select(
            part5 + part6,
            PracticeFilter(questionCount = count),
            stats.getAnsweredQuestionIds(),
            mistakes.getOpenIds().toSet(),
            random,
        ).sortedBy { it.part }
        if (groups.isEmpty()) return null
        return attempts.start(null, AttemptKind.PRACTICE, SessionMode.PRACTICE, groups)
    }

    /** A plan task: [count] questions of [part], unseen first. */
    suspend fun startPlanPractice(part: Int, count: Int): Long? =
        startPart(part, PracticeFilter(questionCount = count.coerceAtLeast(1)))

    /** Practice from a roadmap unit, within its difficulty range. */
    suspend fun startUnitPractice(spec: PracticeSpec, random: Random = Random.Default): Long? {
        val groups = unitGroups(spec, random)
        if (groups.isEmpty()) return null
        return attempts.start(null, AttemptKind.PRACTICE, SessionMode.PRACTICE, groups, partFilter = spec.part)
    }

    /**
     * End-of-unit check for a unit without a written unit test: its practice specs, as an exam
     * (no answers shown until the end). Recorded as a UNIT attempt keyed by the unit id.
     */
    suspend fun startUnitCheck(unit: RoadmapUnit, random: Random = Random.Default): Long? {
        val groups = unit.practice.flatMap { unitGroups(it, random) }.distinctBy { it.id }.sortedBy { it.part }
        if (groups.isEmpty()) return null
        return attempts.start(unit.id, AttemptKind.UNIT, SessionMode.EXAM, groups)
    }

    /** Spec count = questions for Parts 1, 2, 5 and question groups for the others. */
    private suspend fun unitGroups(spec: PracticeSpec, random: Random): List<QuestionGroup> {
        val pool = questions.getPracticeGroups(spec.part).filter { it.difficulty in spec.difficultyMin..spec.difficultyMax }
        val perQuestion = spec.part in SINGLE_QUESTION_PARTS
        val selected = PracticeSelector.select(
            pool,
            PracticeFilter(questionCount = if (perQuestion) spec.count else null),
            stats.getAnsweredQuestionIds(),
            mistakes.getOpenIds().toSet(),
            random,
        )
        return if (perQuestion) selected else selected.take(spec.count)
    }

    private fun List<QuestionGroup>.takeQuestions(max: Int): List<QuestionGroup> {
        var count = 0
        return takeWhile { g -> (count < max).also { count += g.questions.size } }
    }

    private companion object {
        const val MAX_REDO = 30
        const val GRAMMAR_COUNT = 10
        const val WEAK_SPOT_COUNT = 12
        val SINGLE_QUESTION_PARTS = setOf(1, 2, 5)
    }
}
