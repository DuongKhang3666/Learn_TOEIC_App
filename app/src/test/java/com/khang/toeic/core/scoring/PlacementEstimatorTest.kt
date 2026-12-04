package com.khang.toeic.core.scoring

import com.khang.toeic.core.model.Question
import com.khang.toeic.core.model.QuestionGroup
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PlacementEstimatorTest {

    private fun items(vararg pairs: Pair<Int, Boolean>) = pairs.map { ItemResponse(it.first, it.second) }

    @Test
    fun allCorrectAndAllWrongStayFiniteViaPrior() {
        val allRight = RaschModel.estimate(items(1 to true, 3 to true, 5 to true, 4 to true))
        val allWrong = RaschModel.estimate(items(1 to false, 3 to false, 5 to false, 4 to false))
        assertTrue(allRight.theta > 0.5 && allRight.theta < 4.0)
        assertTrue(allWrong.theta < -0.5 && allWrong.theta > -4.0)
        assertTrue(allRight.standardError.isFinite())
    }

    @Test
    fun mixedAnswersGiveSensibleAbility() {
        // Right on easy items, wrong on hard ones → ability around the middle.
        val middle = RaschModel.estimate(
            items(1 to true, 1 to true, 2 to true, 2 to true, 3 to true, 3 to false, 4 to false, 4 to false, 5 to false, 5 to false),
        )
        assertTrue(middle.theta in -1.0..1.0)
        // Solving harder items must give a higher ability.
        val stronger = RaschModel.estimate(
            items(1 to true, 1 to true, 2 to true, 2 to true, 3 to true, 3 to true, 4 to true, 4 to false, 5 to true, 5 to false),
        )
        assertTrue(stronger.theta > middle.theta)
    }

    @Test
    fun sectionEstimateRangeContainsScore() {
        val estimate = PlacementEstimator.estimateSection(
            items(1 to true, 2 to true, 2 to false, 3 to true, 3 to false, 4 to false, 5 to false),
        )
        assertNotNull(estimate)
        estimate!!
        assertTrue(estimate.low <= estimate.score && estimate.score <= estimate.high)
        assertTrue(estimate.score in 5..495)
        assertNull(PlacementEstimator.estimateSection(emptyList()))
    }

    @Test
    fun thetaTableAnchors() {
        assertEquals(275, PlacementEstimator.thetaToScore(0.0))
        assertEquals(5, PlacementEstimator.thetaToScore(-4.0))
        assertEquals(495, PlacementEstimator.thetaToScore(4.0))
    }

    private fun group(id: String, part: Int, vararg answersCorrect: Boolean) = QuestionGroup(
        id = id, part = part, topic = "t", difficulty = 3,
        questions = answersCorrect.mapIndexed { i, _ ->
            Question(id = "${id}_q$i", options = listOf("a", "b", "c", "d"), answer = 0, explanationVi = "", difficulty = 3)
        },
    )

    @Test
    fun scorerSplitsSectionsAndFindsWeakParts() {
        val groups = listOf(
            group("p1", 1, true, true, true, true),
            group("p3", 3, true, true, true),
            group("p5", 5, true, true, true, true),
            group("p7", 7, true, true, true, true),
        )
        // Everything right except all of Part 7.
        val answers = groups.flatMap { it.questions }.associate { q -> q.id to if (q.id.startsWith("p7")) 1 else 0 }
        val score = AttemptScorer.score(groups, answers, ScoringMethod.TABLE)

        assertEquals(7, score.listening!!.total)
        assertEquals(7, score.listening!!.correct)
        assertEquals(8, score.reading!!.total)
        assertEquals(4, score.reading!!.correct)
        assertEquals(listOf(1, 3, 5, 7), score.parts.map { it.part })
        assertEquals(listOf(7), score.weakParts)
        assertTrue(score.isFullLr)
        val total = score.total!!
        assertEquals(score.listening!!.estimate.score + score.reading!!.estimate.score, total.score)
    }

    @Test
    fun singlePartIsWeakWhenAccuracyIsLow() {
        val groups = listOf(group("p5", 5, true, true, true, true, true, true, true, true, true, true))
        val one = groups.flatMap { it.questions }.mapIndexed { i, q -> q.id to if (i == 0) 0 else 1 }.toMap()
        assertEquals(listOf(5), AttemptScorer.score(groups, one, ScoringMethod.TABLE).weakParts)

        val most = groups.flatMap { it.questions }.mapIndexed { i, q -> q.id to if (i < 8) 0 else 1 }.toMap()
        assertEquals(emptyList<Int>(), AttemptScorer.score(groups, most, ScoringMethod.TABLE).weakParts)
    }

    @Test
    fun unansweredCountsAsWrongAndMissingSectionIsNull() {
        val groups = listOf(group("p5", 5, true, true))
        val score = AttemptScorer.score(groups, mapOf("p5_q0" to 0, "p5_q1" to null), ScoringMethod.IRT)
        assertNull(score.listening)
        assertEquals(1, score.reading!!.correct)
        assertEquals(5 + score.reading!!.estimate.score, score.total!!.score)
    }
}
