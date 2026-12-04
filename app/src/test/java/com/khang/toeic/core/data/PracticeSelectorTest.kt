package com.khang.toeic.core.data

import com.khang.toeic.core.model.Question
import com.khang.toeic.core.model.QuestionGroup
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class PracticeSelectorTest {

    private fun q(id: String) = Question(id = id, options = listOf("a", "b", "c", "d"), answer = 0, explanationVi = "", difficulty = 3)

    private fun group(id: String, part: Int, difficulty: Int, vararg qIds: String, topic: String = "office") =
        QuestionGroup(id = id, part = part, topic = topic, difficulty = difficulty, questions = qIds.map { q(it) })

    private val groups = listOf(
        group("g1", 3, 1, "g1q1", "g1q2", "g1q3"),
        group("g2", 3, 3, "g2q1", "g2q2", "g2q3"),
        group("g3", 3, 5, "g3q1", "g3q2", "g3q3"),
        group("g4", 3, 2, "g4q1", "g4q2", "g4q3", topic = "travel"),
    )

    @Test
    fun difficultyAndTopicFilter() {
        val easy = PracticeSelector.matching(groups, PracticeFilter(difficulty = DifficultyFilter.EASY), emptySet(), emptySet())
        assertEquals(listOf("g1", "g4"), easy.map { it.id })
        val travel = PracticeSelector.matching(groups, PracticeFilter(topic = "travel"), emptySet(), emptySet())
        assertEquals(listOf("g4"), travel.map { it.id })
    }

    @Test
    fun unseenExcludesGroupsWithAnyAnsweredQuestion() {
        val unseen = PracticeSelector.matching(groups, PracticeFilter(source = PracticeSource.UNSEEN), setOf("g2q3"), emptySet())
        assertEquals(listOf("g1", "g3", "g4"), unseen.map { it.id })
    }

    @Test
    fun mistakesKeepsOnlyMistakeQuestions() {
        val picked = PracticeSelector.select(
            groups, PracticeFilter(questionCount = null, source = PracticeSource.MISTAKES),
            answeredIds = emptySet(), openMistakeIds = setOf("g1q2", "g3q1", "g3q3"), random = Random(1),
        )
        assertEquals(setOf("g1", "g3"), picked.map { it.id }.toSet())
        assertEquals(setOf("g1q2", "g3q1", "g3q3"), picked.flatMap { it.questions }.map { it.id }.toSet())
    }

    @Test
    fun countStopsOnceReachedAndUnseenComeFirst() {
        val answered = setOf("g1q1", "g2q1")
        val picked = PracticeSelector.select(groups, PracticeFilter(questionCount = 5), answered, emptySet(), Random(7))
        assertEquals(2, picked.size) // 3 + 3 ≥ 5
        assertTrue(picked.all { g -> g.questions.none { it.id in answered } })
    }

    @Test
    fun restrictToKeepsPart6Whole() {
        val p6 = group("p6", 6, 3, "p6q1", "p6q2", "p6q3", "p6q4")
        val trimmed = listOf(p6, groups[0]).restrictTo(listOf("p6q2", "g1q3"))
        assertEquals(4, trimmed[0].questions.size)
        assertEquals(listOf("g1q3"), trimmed[1].questions.map { it.id })
        assertTrue(listOf(groups[1]).restrictTo(listOf("x")).isEmpty())
    }
}
