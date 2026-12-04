package com.khang.toeic.core.audio

import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.model.Graphic
import com.khang.toeic.core.model.Question
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SessionMode
import com.khang.toeic.core.model.TranscriptLine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AudioScriptBuilderTest {

    private fun q(id: String, stem: String? = null, options: Int = 4) = Question(
        id = id, stem = stem, options = (1..options).map { "option $it" }, answer = 0,
        explanationVi = "", difficulty = 2,
    )

    private val part1 = QuestionGroup(id = "p1", part = 1, topic = "t", difficulty = 1, questions = listOf(q("p1q")))
    private val part2 = QuestionGroup(
        id = "p2", part = 2, topic = "t", difficulty = 1,
        transcript = listOf(TranscriptLine("W", Accent.UK, "Where is the meeting?")),
        questions = listOf(q("p2q", options = 3)),
    )
    private val part3 = QuestionGroup(
        id = "p3", part = 3, topic = "t", difficulty = 2,
        graphic = Graphic(columns = listOf("a"), rows = listOf(listOf("1"))),
        transcript = listOf(
            TranscriptLine("M", Accent.US, "Hello."),
            TranscriptLine("W", Accent.AU, "Hi."),
            TranscriptLine("M2", Accent.CA, "Morning."),
        ),
        questions = listOf(q("a", "Who?"), q("b", "What?"), q("c", "Why?")),
    )

    private fun texts(script: AudioScript) =
        script.segments.filterIsInstance<AudioSegment.Speech>().map { it.text }

    @Test
    fun part1Exam_hasDirectionsLettersAndAnswerPause() {
        val script = AudioScriptBuilder.build(part1, SessionMode.EXAM, firstNumber = 3)
        val t = texts(script)
        assertTrue(t.first().startsWith("Number 3."))
        assertEquals(listOf("A.", "option 1", "B.", "option 2", "C.", "option 3", "D.", "option 4"), t.drop(1))
        assertEquals(AudioSegment.Pause(AudioScriptBuilder.P1_P2_ANSWER_PAUSE_MS), script.segments.last())
    }

    @Test
    fun part1Practice_hasNoDirectionsOrPause() {
        val script = AudioScriptBuilder.build(part1, SessionMode.PRACTICE, firstNumber = 3)
        assertEquals("A.", texts(script).first())
        assertTrue(script.segments.last() is AudioSegment.Speech)
    }

    @Test
    fun part2_answersUseADifferentVoice() {
        val script = AudioScriptBuilder.build(part2, SessionMode.PRACTICE, firstNumber = 7)
        val speech = script.segments.filterIsInstance<AudioSegment.Speech>()
        val question = speech.first()
        assertEquals(0, question.lineIndex)
        assertEquals(VoiceSpec(Accent.UK, VoiceGender.FEMALE), question.voice)
        val answerVoice = speech.last().voice
        assertEquals(VoiceGender.MALE, answerVoice.gender)
        assertNotEquals(Accent.UK, answerVoice.accent)
        assertEquals(1 + 3 * 2, speech.size)
    }

    @Test
    fun part3Exam_readsIntroTranscriptAndNumberedQuestions() {
        val script = AudioScriptBuilder.build(part3, SessionMode.EXAM, firstNumber = 32)
        val t = texts(script)
        assertEquals("Questions 32 through 34 refer to the following conversation and graphic.", t.first())
        assertEquals(listOf("Number 32. Who?", "Number 33. What?", "Number 34. Why?"), t.takeLast(3))
        val lines = script.segments.filterIsInstance<AudioSegment.Speech>().filter { it.lineIndex != null }
        assertEquals(listOf(0, 1, 2), lines.map { it.lineIndex })
        assertEquals(VoiceSpec(Accent.CA, VoiceGender.MALE, variant = 1), lines[2].voice)
        assertEquals(AudioSegment.Pause(AudioScriptBuilder.P3_P4_ANSWER_PAUSE_MS), script.segments.last())
    }

    @Test
    fun readingAndRecordedAudio() {
        val reading = part1.copy(part = 5)
        assertTrue(AudioScriptBuilder.build(reading, SessionMode.EXAM, 101).isEmpty)
        val recorded = part3.copy(audioRef = "audio/p3.mp3")
        val segments = AudioScriptBuilder.build(recorded, SessionMode.PRACTICE, 32).segments
        assertEquals(listOf(AudioSegment.Clip("audio/p3.mp3")), segments)
    }

    @Test
    fun speakerMapping() {
        assertEquals(VoiceGender.MALE, VoiceSpec.forSpeaker("M", Accent.US).gender)
        assertEquals(VoiceGender.FEMALE, VoiceSpec.forSpeaker("W2", Accent.US).gender)
        assertEquals(1, VoiceSpec.forSpeaker("W2", Accent.US).variant)
        assertEquals(VoiceGender.NEUTRAL, VoiceSpec.forSpeaker("Narrator", Accent.US).gender)
    }
}
