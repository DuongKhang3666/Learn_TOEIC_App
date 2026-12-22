package com.khang.toeic.feature.vocab.study

import com.khang.toeic.core.model.VocabItem
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class StudyExercisesTest {

    private fun word(id: String, w: String, pos: String = "n", meaning: String = "nghĩa $w", example: String? = null) =
        VocabItem(id = id, word = w, pos = pos, meaningVi = meaning, exampleEn = example, topic = "office", level = 1)

    @Test
    fun cloze_blanksInflectedForms() {
        val launch = word("1", "launch", "v", example = "They launched the product and the Launch went well.")
        assertEquals("They _____ the product and the _____ went well.", StudyExercises.cloze(launch))
        assertNull(StudyExercises.cloze(word("2", "invoice", example = "Pay the bill.")))
        assertNull(StudyExercises.cloze(word("3", "agenda")))
    }

    @Test
    fun distractors_preferSamePosAndAreDistinct() {
        val target = word("t", "approve", "v")
        val pool = listOf(
            target,
            word("a", "submit", "v"), word("b", "review", "v"), word("c", "postpone", "v"),
            word("d", "invoice", "n"), word("e", "agenda", "n"),
            word("f", "submit", "v", meaning = "duplicate text"),
        )
        val picked = StudyExercises.distractors(target, pool, Random(1)) { it.word }
        assertEquals(3, picked.size)
        assertTrue(picked.all { it.pos == "v" })
        assertEquals(3, picked.map { it.word }.distinct().size)
        assertFalse(picked.any { it.id == "t" })
    }

    @Test
    fun matches_ignoresCaseAndSpaces() {
        assertTrue(StudyExercises.matches("  Board   Meeting ", "board meeting"))
        assertFalse(StudyExercises.matches("boards", "board"))
    }

    @Test
    fun exerciseFor_fallsBackWhenNotPossible() {
        val noExample = word("1", "agenda")
        assertEquals(Exercise.FLIP, StudyExercises.exerciseFor(StudyMode.MEANING, isNew = true, index = 0, canListen = true, item = noExample))
        assertEquals(Exercise.MEANING, StudyExercises.exerciseFor(StudyMode.LISTEN, false, 0, canListen = false, item = noExample))
        assertEquals(Exercise.MEANING, StudyExercises.exerciseFor(StudyMode.FILL, false, 0, true, noExample))
        val mixed = (0..4).map { StudyExercises.exerciseFor(StudyMode.MIXED, false, it, true, word("2", "launch", example = "We launch today.")) }
        assertEquals(listOf(Exercise.MEANING, Exercise.FILL, Exercise.LISTEN, Exercise.TYPE, Exercise.FLIP), mixed)
    }

    @Test
    fun hint_keepsFirstLetterAndSpaces() {
        assertEquals("b _ _ _ _ _", StudyExercises.hint("budget"))
        assertEquals("b _ _ _ _   _ _ _ _ _ _ _", StudyExercises.hint("board meeting"))
    }
}
