package com.khang.toeic.core.content

import com.khang.toeic.core.model.ContentBundle
import com.khang.toeic.core.model.Passage
import com.khang.toeic.core.model.Question
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.TestType
import com.khang.toeic.core.model.TranscriptLine
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ContentValidatorTest {

    private val validator = ContentValidator()

    private fun q(id: String, options: Int = 4, answer: Int = 0, stem: String? = null) = Question(
        id = id, stem = stem, options = (1..options).map { "Option $it" }, answer = answer,
        explanationVi = "Giải thích", difficulty = 2,
    )

    private fun bundle(
        groups: List<QuestionGroup> = emptyList(),
        swTasks: List<SwTask> = emptyList(),
        tests: List<TestDefinition> = emptyList(),
    ) = ContentBundle(1, groups, emptyList(), emptyList(), swTasks, tests, emptyList())

    private fun errorsOf(b: ContentBundle) = validator.validate(b).errors

    @Test
    fun validPart5_passes() {
        val g = QuestionGroup("p5_x", 5, "office", 2, questions = listOf(q("p5_x_q1", stem = "He ------- late.")))
        assertTrue(errorsOf(bundle(listOf(g))).isEmpty())
    }

    @Test
    fun part5_withoutBlank_fails() {
        val g = QuestionGroup("p5_x", 5, "office", 2, questions = listOf(q("p5_x_q1", stem = "No blank here.")))
        assertTrue(errorsOf(bundle(listOf(g))).any { "chỗ trống" in it })
    }

    @Test
    fun answerOutOfRange_fails() {
        val g = QuestionGroup("p5_x", 5, "office", 2, questions = listOf(q("p5_x_q1", answer = 4, stem = "A ------- B")))
        assertTrue(errorsOf(bundle(listOf(g))).any { "answer" in it })
    }

    @Test
    fun part2_needsThreeOptionsAndTranscript() {
        val g = QuestionGroup("p2_x", 2, "office", 2, questions = listOf(q("p2_x_q1", options = 4)))
        val errors = errorsOf(bundle(listOf(g)))
        assertTrue(errors.any { "3 phương án" in it })
        assertTrue(errors.any { "transcript" in it })
    }

    @Test
    fun part3_needsTwoSpeakersAndThreeQuestions() {
        val g = QuestionGroup(
            "p3_x", 3, "office", 2,
            transcript = listOf(TranscriptLine("W", text = "Hi."), TranscriptLine("W", text = "Bye.")),
            questions = listOf(q("p3_x_q1", stem = "Why?")),
        )
        val errors = errorsOf(bundle(listOf(g)))
        assertTrue(errors.any { "2 người nói" in it })
        assertTrue(errors.any { "3 câu" in it })
    }

    @Test
    fun part6_missingBlankMarker_fails() {
        val g = QuestionGroup(
            "p6_x", 6, "office", 2,
            passages = listOf(Passage("email", text = "Text [[1]] and [[2]] and [[3]].")),
            questions = (1..4).map { q("p6_x_q$it") },
        )
        assertTrue(errorsOf(bundle(listOf(g))).any { "[[4]]" in it })
    }

    @Test
    fun duplicateQuestionIds_fail() {
        val a = QuestionGroup("p5_a", 5, "office", 2, questions = listOf(q("dup", stem = "A ------- B")))
        val b = QuestionGroup("p5_b", 5, "office", 2, questions = listOf(q("dup", stem = "C ------- D")))
        assertTrue(errorsOf(bundle(listOf(a, b))).any { "trùng id câu hỏi" in it })
    }

    @Test
    fun testReferencingUnknownItem_fails() {
        val t = TestDefinition("t1", TestType.MINI, "Mini", 60, items = listOf("missing_group"))
        assertTrue(errorsOf(bundle(tests = listOf(t))).any { "missing_group" in it })
    }

    @Test
    fun writingPictureTask_needsTwoRequiredWords() {
        val task = SwTask(
            id = "wr_x", setId = "s", skill = SwSkill.WRITING, taskNo = 1, prompt = "Write.",
            imageDescription = "A cat.", requiredWords = listOf("cat"), prepSec = 0, responseSec = 480,
            sampleAnswer = "A cat sits.", difficulty = 1,
        )
        assertFalse(validator.validate(bundle(swTasks = listOf(task))).isValid)
    }
}
