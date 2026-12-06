package com.khang.toeic.feature.speakwrite.domain

import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.SwTask
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SwCoachTest {

    private fun task(
        skill: SwSkill,
        no: Int,
        prompt: String = "Respond to the email. Ask TWO questions and make ONE request.",
        sample: String = "",
        phrases: List<String> = emptyList(),
    ) = SwTask("t", "s", skill, no, prompt, prepSec = 0, responseSec = 60, sampleAnswer = sample, usefulPhrases = phrases, difficulty = 2)

    private inline fun <reified T : Remark> List<Remark>.one(): T = filterIsInstance<T>().single()

    @Test
    fun email_checksGreetingQuestionsLinkingAndSpelling() {
        val email = """
            Dear Ms. Park,
            Thank you for your message about the workshop. I would be happy to attend. However, I have two questions.
            First, what time does the session start? Second, is lunch provided? In addition, could you please send me
            the agenda before Friday? I'm writing to confirm my place.
            Best regards,
            Minh
        """.trimIndent()
        val remarks = SwCoach.reviewWriting(
            email,
            task(SwSkill.WRITING, 6, phrases = listOf("I'm writing to …", "Please let me know")),
            SwTaskType.RESPOND_EMAIL,
            listOf("worshop"),
        )
        assertEquals(Tone.GOOD, remarks.one<Remark.Greeting>().tone)
        assertEquals(3, remarks.one<Remark.Questions>().asked)
        assertTrue(remarks.one<Remark.Linking>().used.containsAll(listOf("however", "first", "second", "in addition")))
        assertEquals(listOf("worshop"), remarks.one<Remark.Spelling>().words)
        assertEquals(1, remarks.one<Remark.Phrases>().used)
        assertEquals(Tone.PROBLEM, remarks.one<Remark.Length>().tone) // ~60 words < 70 % of 100
    }

    @Test
    fun email_missingClosingAndQuestions() {
        val remarks = SwCoach.reviewWriting("Hello team, I will come to the meeting.", task(SwSkill.WRITING, 6), SwTaskType.RESPOND_EMAIL, emptyList())
        val g = remarks.one<Remark.Greeting>()
        assertTrue(g.greeting && !g.closing)
        assertEquals(Tone.PROBLEM, remarks.one<Remark.Questions>().tone)
        assertEquals(Tone.GOOD, remarks.one<Remark.Spelling>().tone)
    }

    @Test
    fun requiredQuestions_parsesWordsAndDigits() {
        assertEquals(2, SwCoach.requiredQuestions("ask TWO questions and make ONE request"))
        assertEquals(3, SwCoach.requiredQuestions("Ask 3 questions."))
        assertEquals(null, SwCoach.requiredQuestions("Describe the picture."))
    }

    @Test
    fun essay_flagsRepetitionParagraphsAndExample() {
        val essay = List(12) { "Technology helps workers because technology saves time." }.joinToString(" ")
        val remarks = SwCoach.reviewWriting(essay, task(SwSkill.WRITING, 8), SwTaskType.OPINION_ESSAY, null)
        assertTrue(remarks.any { it is Remark.SpellingUnavailable })
        assertEquals("technology", remarks.one<Remark.Repeated>().words.first().first)
        assertEquals(Tone.TIP, remarks.one<Remark.Paragraphs>().tone)
        assertEquals(Tone.TIP, remarks.one<Remark.Example>().tone)
    }

    @Test
    fun sentenceTask_onlySpelling() {
        val remarks = SwCoach.reviewWriting("The man is riding a bike.", task(SwSkill.WRITING, 1), SwTaskType.WRITE_SENTENCE, emptyList())
        assertEquals(1, remarks.size)
    }

    @Test
    fun speaking_rateSilenceFillersKeywords() {
        val sample = "I usually take the train to work because the train is fast and cheap. Traffic downtown is terrible."
        val said = "um I take the train to work uh because it is fast and um cheap"
        val remarks = SwCoach.reviewSpeaking(said, 30_000, task(SwSkill.SPEAKING, 5, sample = sample), SwTaskType.RESPOND_QUESTIONS)
        assertEquals(30, remarks.one<Remark.Rate>().wordsPerMinute) // 15 words in 30 s
        assertEquals(Tone.PROBLEM, remarks.one<Remark.Silence>().tone)
        assertEquals(3, remarks.one<Remark.Fillers>().found.sumOf { it.second })
        val k = remarks.one<Remark.Keywords>()
        assertTrue("train" !in k.missing && "traffic" in k.missing)
    }

    @Test
    fun readAloud_hasNoKeywordOrSilenceRemarks() {
        val remarks = SwCoach.reviewSpeaking("Welcome to the city museum", 3_000, task(SwSkill.SPEAKING, 1, sample = "x"), SwTaskType.READ_ALOUD)
        assertTrue(remarks.none { it is Remark.Keywords || it is Remark.Silence })
    }

    @Test
    fun keywords_skipStopwordsAndRankByFrequency() {
        val keys = SwCoach.keywords("The schedule shows the meeting. The meeting starts at nine in the conference room.")
        assertEquals("meeting", keys.first())
        assertTrue("the" !in keys && "starts" in keys)
    }
}
