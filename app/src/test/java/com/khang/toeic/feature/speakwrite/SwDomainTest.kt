package com.khang.toeic.feature.speakwrite

import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.feature.speakwrite.domain.SpeakingAnalyzer
import com.khang.toeic.feature.speakwrite.domain.SwRubric
import com.khang.toeic.feature.speakwrite.domain.SwScoreConverter
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import com.khang.toeic.feature.speakwrite.domain.SwTiming
import com.khang.toeic.feature.speakwrite.domain.WritingAnalyzer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SwDomainTest {

    @Test
    fun taskTypesAndMaxScoresAddUpToRawMax() {
        val speaking = (1..11).sumOf { SwTaskType.of(SwSkill.SPEAKING, it).maxScore }
        val writing = (1..8).sumOf { SwTaskType.of(SwSkill.WRITING, it).maxScore }
        assertEquals(SwScoreConverter.SPEAKING_RAW_MAX, speaking)
        assertEquals(SwScoreConverter.WRITING_RAW_MAX, writing)
        assertEquals(SwTaskType.READ_ALOUD, SwTaskType.of(SwSkill.SPEAKING, 2))
        assertEquals(SwTaskType.RESPOND_INFO, SwTaskType.of(SwSkill.SPEAKING, 8))
        assertEquals(SwTaskType.RESPOND_EMAIL, SwTaskType.of(SwSkill.WRITING, 7))
        assertEquals(SwTaskType.OPINION_ESSAY, SwTaskType.of(SwSkill.WRITING, 8))
    }

    @Test
    fun scaledScoresFollowTheTables() {
        assertEquals(0, SwScoreConverter.scaled(SwSkill.SPEAKING, 0))
        assertEquals(60, SwScoreConverter.scaled(SwSkill.SPEAKING, 10))
        assertEquals(90, SwScoreConverter.scaled(SwSkill.SPEAKING, 15))
        assertEquals(160, SwScoreConverter.scaled(SwSkill.SPEAKING, 28))
        assertEquals(200, SwScoreConverter.scaled(SwSkill.SPEAKING, 35))
        assertEquals(200, SwScoreConverter.scaled(SwSkill.SPEAKING, 40))
        assertEquals(110, SwScoreConverter.scaled(SwSkill.WRITING, 15))
        assertEquals(170, SwScoreConverter.scaled(SwSkill.WRITING, 23)) // 165 rounds to 170
        assertEquals(200, SwScoreConverter.scaled(SwSkill.WRITING, 28))
    }

    @Test
    fun rubricSuggestsShareOfMax() {
        assertEquals(0, SwRubric.suggestedScore(SwTaskType.READ_ALOUD, 0))
        assertEquals(2, SwRubric.suggestedScore(SwTaskType.READ_ALOUD, 2)) // 1.5 rounds up
        assertEquals(3, SwRubric.suggestedScore(SwTaskType.READ_ALOUD, 4))
        assertEquals(5, SwRubric.suggestedScore(SwTaskType.EXPRESS_OPINION, 4))
        assertEquals(4, SwRubric.suggestedScore(SwTaskType.EXPRESS_OPINION, 3))
    }

    @Test
    fun speakingRateAndReadAloud() {
        assertEquals(120, SpeakingAnalyzer.wordsPerMinute("one two three four five six seven eight nine ten", 5_000))
        assertEquals(0, SpeakingAnalyzer.wordsPerMinute("hello", 0))
        val m = SpeakingAnalyzer.metrics("welcome to the art museum", 3_000, "Welcome to the Riverside Art Museum.")
        assertEquals(5, m.words)
        assertEquals(listOf("riverside"), m.missing)
        assertTrue(m.accuracy!! in 0.8f..0.85f)
    }

    @Test
    fun requiredWordFormsAreAccepted() {
        fun ok(text: String, word: String) = WritingAnalyzer.containsForm(WritingAnalyzer.words(text).map { it.lowercase() }, word)
        assertTrue(ok("The man rides a bicycle.", "ride"))
        assertTrue(ok("The man rode a bicycle.", "ride"))
        assertTrue(ok("They are riding bikes.", "ride"))
        assertTrue(ok("Two men shook hands.", "shake"))
        assertTrue(ok("The women sat on a bench.", "sit"))
        assertTrue(ok("People are sitting.", "sit"))
        assertTrue(ok("A box is next to the door.", "next to"))
        assertFalse(ok("The man walks.", "ride"))
        assertFalse(ok("A pride of lions.", "ride"))
    }

    @Test
    fun sentenceCheck() {
        val good = WritingAnalyzer.checkSentence("The man is riding a bicycle to work.", listOf("man", "ride"))
        assertTrue(good.passed)

        val presentS = WritingAnalyzer.checkSentence("The man rides a bike.", listOf("man", "ride"))
        assertTrue(presentS.hasVerb)

        val bad = WritingAnalyzer.checkSentence("a man on a bike", listOf("man", "ride"))
        assertFalse(bad.capitalStart)
        assertFalse(bad.periodEnd)
        assertFalse(bad.hasVerb)
        assertEquals(mapOf("man" to true, "ride" to false), bad.requiredWords)
        assertFalse(bad.passed)

        val two = WritingAnalyzer.checkSentence("The man is here. He rides.", listOf("man", "ride"))
        assertFalse(two.singleSentence)
    }

    @Test
    fun wordAndSentenceCounts() {
        assertEquals(6, WritingAnalyzer.wordCount("Dear Ms. Lee, I'm writing today."))
        assertEquals(2, WritingAnalyzer.sentenceCount("I agree. It's good!"))
        assertEquals(0, WritingAnalyzer.wordCount("  "))
    }

    @Test
    fun timing() {
        assertEquals(96, SwTiming.practiceSeconds(SwSkill.WRITING, 3, 480))
        assertEquals(600, SwTiming.practiceSeconds(SwSkill.WRITING, 6, 600))
        assertEquals(45, SwTiming.practiceSeconds(SwSkill.SPEAKING, 1, 45))
        assertEquals(listOf(listOf(1, 2, 3, 4, 5), listOf(6), listOf(7), listOf(8)), SwTiming.writingSections((1..8).toList()))
    }
}
