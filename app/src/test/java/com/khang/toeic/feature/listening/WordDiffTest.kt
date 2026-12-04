package com.khang.toeic.feature.listening

import com.khang.toeic.core.audio.VoiceGender
import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.model.Question
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.TranscriptLine
import com.khang.toeic.feature.listening.domain.DiffKind
import com.khang.toeic.feature.listening.domain.DrillSentences
import com.khang.toeic.feature.listening.domain.NumberWords
import com.khang.toeic.feature.listening.domain.SentenceSplitter
import com.khang.toeic.feature.listening.domain.TextNormalizer
import com.khang.toeic.feature.listening.domain.WordDiff
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WordDiffTest {

    @Test
    fun identical_ignoringCaseAndPunctuation() {
        val r = WordDiff.diff("When does the training session start?", "when does the training session start")
        assertEquals(1f, r.accuracy)
        assertTrue(r.tokens.all { it.kind == DiffKind.CORRECT })
    }

    @Test
    fun numbersAndSymbols_matchTheirWords() {
        assertEquals(listOf("twenty", "percent", "off"), TextNormalizer.words("20% off"))
        assertEquals(1f, WordDiff.diff("It starts at ten fifteen.", "It starts at 10:15").accuracy)
        assertEquals(1f, WordDiff.diff("It costs $25.", "it costs twenty-five dollars").accuracy)
        assertEquals(1f, WordDiff.diff("on the twelfth floor", "on the 12th floor").accuracy)
        assertEquals("one hundred twenty five", NumberWords.cardinal(125))
        assertEquals("two thousand twenty six", NumberWords.cardinal(2026))
        assertEquals("twenty first", NumberWords.ordinal(21))
        assertEquals("ninetieth", NumberWords.ordinal(90))
    }

    @Test
    fun contractionsAndAbbreviations_areEquivalent() {
        assertEquals(1f, WordDiff.diff("We won't be able to deliver.", "we will not be able to deliver").accuracy)
        assertEquals(1f, WordDiff.diff("I'd like to share it's figures", "I would like to share it is figures").accuracy)
        assertEquals(1f, WordDiff.diff("at ten A.M. with Dr. Patel", "at ten am with dr patel").accuracy)
        assertEquals(1f, WordDiff.diff("Check your e-mail.", "check your e mail").accuracy)
    }

    @Test
    fun misspelling_isWrong_missingAndExtraAreSeparate() {
        val r = WordDiff.diff("The meeting is on Thursday", "the meating is Thursday please")
        assertEquals(listOf("meeting" to "meating"), r.wrong)
        assertEquals(listOf("on"), r.missing)
        assertEquals(listOf("please"), r.extra)
        // 3 correct of 5 expected + 1 extra.
        assertEquals(0.5f, r.accuracy)
        assertEquals(50, r.percent)
    }

    @Test
    fun unrelatedWord_isMissingPlusExtra() {
        val r = WordDiff.diff("put the boxes here", "put the cat here")
        assertEquals(listOf("boxes"), r.missing)
        assertEquals(listOf("cat"), r.extra)
        // Order is kept: missing comes before extra at the same position.
        assertEquals(listOf(DiffKind.CORRECT, DiffKind.CORRECT, DiffKind.MISSING, DiffKind.EXTRA, DiffKind.CORRECT), r.tokens.map { it.kind })
    }

    @Test
    fun emptyAnswer_scoresZero() {
        val r = WordDiff.diff("Where should I put these boxes?", "")
        assertEquals(0f, r.accuracy)
        assertEquals(6, r.missing.size)
    }

    @Test
    fun splitter_keepsAbbreviationsTogether() {
        val text = "Hello, this message is for Mr. Robert Fields. Your appointment is at ten A.M. with Dr. Patel. Please arrive early! Thanks."
        assertEquals(
            listOf(
                "Hello, this message is for Mr. Robert Fields.",
                "Your appointment is at ten A.M. with Dr. Patel.",
                "Please arrive early!",
                "Thanks.",
            ),
            SentenceSplitter.split(text),
        )
        assertEquals(listOf("It costs 2.50 dollars."), SentenceSplitter.split("It costs 2.50 dollars."))
    }

    @Test
    fun hint_keepsFirstLetters() {
        assertEquals("T__ r_____ i_ d__ 1_.", DrillSentences.firstLetterHint("The report is due 10."))
        assertEquals("W__'_ i_?", DrillSentences.firstLetterHint("Who's in?"))
        assertEquals("d__'_ g_", DrillSentences.firstLetterHint("don't go"))
    }

    @Test
    fun sentences_perPart() {
        fun q(options: List<String>) = Question(id = "q", options = options, answer = 0, explanationVi = "", difficulty = 1)
        val p1 = QuestionGroup(id = "a", part = 1, topic = "t", difficulty = 1, questions = listOf(q(listOf("A man is sitting.", "B", "C", "D"))))
        assertEquals(4, DrillSentences.of(p1).size)

        val p2 = QuestionGroup(
            id = "b", part = 2, topic = "t", difficulty = 1,
            transcript = listOf(TranscriptLine("M", Accent.UK, "Where is it?")),
            questions = listOf(q(listOf("Here.", "There.", "Yes."))),
        )
        val s2 = DrillSentences.of(p2)
        assertEquals(listOf("Where is it?", "Here.", "There.", "Yes."), s2.map { it.text })
        assertEquals(VoiceGender.MALE, s2[0].voice.gender)
        assertEquals(VoiceGender.FEMALE, s2[1].voice.gender)

        val p3 = QuestionGroup(
            id = "c", part = 3, topic = "t", difficulty = 1,
            transcript = listOf(
                TranscriptLine("W", Accent.US, "Hi Daniel. We need paper."),
                TranscriptLine("M", Accent.AU, "Sure."),
            ),
            questions = listOf(q(listOf("a", "b", "c", "d"))),
        )
        val s3 = DrillSentences.of(p3)
        assertEquals(listOf("Hi Daniel.", "We need paper.", "Sure."), s3.map { it.text })
        assertEquals(Accent.AU, s3[2].voice.accent)
        assertEquals("M", s3[2].speaker)
    }
}
