package com.khang.toeic.core.audio

import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SessionMode
import kotlin.math.abs

enum class VoiceGender { MALE, FEMALE, NEUTRAL }

/** Which voice should read a line: accent + gender, and [variant] to tell M and M2 apart. */
data class VoiceSpec(val accent: Accent, val gender: VoiceGender, val variant: Int = 0) {
    companion object {
        /** "M", "W", "M2", "W2"… → voice; anything else is a neutral narrator voice. */
        fun forSpeaker(speaker: String, accent: Accent): VoiceSpec {
            val gender = when (speaker.firstOrNull()?.uppercaseChar()) {
                'M' -> VoiceGender.MALE
                'W', 'F' -> VoiceGender.FEMALE
                else -> VoiceGender.NEUTRAL
            }
            val variant = speaker.drop(1).toIntOrNull()?.minus(1)?.coerceAtLeast(0) ?: 0
            return VoiceSpec(accent, gender, variant)
        }
    }
}

sealed interface AudioSegment {
    /** Text read by TTS. [lineIndex] points at the transcript line, to highlight it. */
    data class Speech(val text: String, val voice: VoiceSpec, val lineIndex: Int? = null) : AudioSegment

    /** Silence, e.g. answer time in exam mode. */
    data class Pause(val ms: Long) : AudioSegment

    /** A recorded audio file under assets/ (used instead of TTS when a group has audioRef). */
    data class Clip(val assetPath: String) : AudioSegment
}

data class AudioScript(val segments: List<AudioSegment>) {
    val isEmpty: Boolean get() = segments.isEmpty()

    companion object {
        val EMPTY = AudioScript(emptyList())
    }
}

/**
 * Builds what is heard for one Listening group (spec 5.3). EXAM mode adds the test-book
 * directions ("Number 7.", "Questions 32 through 34…") and answer pauses like the real test;
 * PRACTICE mode plays only the material so it can be replayed quickly.
 */
object AudioScriptBuilder {

    const val P1_P2_ANSWER_PAUSE_MS = 5_000L
    const val P3_P4_ANSWER_PAUSE_MS = 8_000L
    const val LINE_GAP_MS = 400L
    const val OPTION_GAP_MS = 600L
    private val LETTERS = listOf("A", "B", "C", "D")

    /**
     * @param firstNumber question number of the group's first question (1-based, as printed).
     * @param narratorAccent accent for directions and for Part 1 statements.
     */
    fun build(
        group: QuestionGroup,
        mode: SessionMode,
        firstNumber: Int,
        narratorAccent: Accent = Accent.US,
    ): AudioScript {
        if (group.part !in 1..4) return AudioScript.EMPTY
        val exam = mode == SessionMode.EXAM
        val narrator = VoiceSpec(narratorAccent, VoiceGender.NEUTRAL)
        val out = mutableListOf<AudioSegment>()

        group.audioRef?.let { ref ->
            if (exam) out += intro(group, firstNumber, narrator)
            out += AudioSegment.Clip(ref)
            if (exam) out += answerPauses(group, firstNumber, narrator)
            return AudioScript(out)
        }

        when (group.part) {
            1 -> {
                if (exam) {
                    out += AudioSegment.Speech(
                        "Number $firstNumber. Look at the picture marked number $firstNumber in your test book.",
                        narrator,
                    )
                    out += AudioSegment.Pause(OPTION_GAP_MS)
                }
                val voice = VoiceSpec(narratorAccent, if (seed(group) % 2 == 0) VoiceGender.FEMALE else VoiceGender.MALE)
                out += options(group.questions.first().options, voice)
                if (exam) out += AudioSegment.Pause(P1_P2_ANSWER_PAUSE_MS)
            }

            2 -> {
                if (exam) {
                    out += AudioSegment.Speech("Number $firstNumber.", narrator)
                    out += AudioSegment.Pause(LINE_GAP_MS)
                }
                var questionVoice = narrator
                group.transcript.forEachIndexed { i, line ->
                    questionVoice = VoiceSpec.forSpeaker(line.speaker, line.accent)
                    out += AudioSegment.Speech(line.text, questionVoice, lineIndex = i)
                    out += AudioSegment.Pause(LINE_GAP_MS)
                }
                out += AudioSegment.Pause(OPTION_GAP_MS - LINE_GAP_MS)
                out += options(group.questions.first().options, responderFor(questionVoice, group))
                if (exam) out += AudioSegment.Pause(P1_P2_ANSWER_PAUSE_MS)
            }

            else -> {
                if (exam) out += intro(group, firstNumber, narrator)
                group.transcript.forEachIndexed { i, line ->
                    if (i > 0) out += AudioSegment.Pause(LINE_GAP_MS)
                    out += AudioSegment.Speech(line.text, VoiceSpec.forSpeaker(line.speaker, line.accent), lineIndex = i)
                }
                if (exam) out += answerPauses(group, firstNumber, narrator)
            }
        }
        return AudioScript(out)
    }

    private fun intro(group: QuestionGroup, firstNumber: Int, narrator: VoiceSpec): List<AudioSegment> {
        if (group.part <= 2) return listOf(AudioSegment.Speech("Number $firstNumber.", narrator))
        val last = firstNumber + group.questions.size - 1
        val kind = if (group.part == 3) "conversation" else "talk"
        val graphic = if (group.graphic != null) " and graphic" else ""
        return listOf(
            AudioSegment.Speech("Questions $firstNumber through $last refer to the following $kind$graphic.", narrator),
            AudioSegment.Pause(OPTION_GAP_MS),
        )
    }

    private fun answerPauses(group: QuestionGroup, firstNumber: Int, narrator: VoiceSpec): List<AudioSegment> {
        if (group.part <= 2) return listOf(AudioSegment.Pause(P1_P2_ANSWER_PAUSE_MS))
        val out = mutableListOf<AudioSegment>(AudioSegment.Pause(OPTION_GAP_MS))
        group.questions.forEachIndexed { i, q ->
            val text = listOfNotNull("Number ${firstNumber + i}.", q.stem).joinToString(" ")
            out += AudioSegment.Speech(text, narrator)
            out += AudioSegment.Pause(P3_P4_ANSWER_PAUSE_MS)
        }
        return out
    }

    private fun options(options: List<String>, voice: VoiceSpec): List<AudioSegment> = buildList {
        options.forEachIndexed { i, text ->
            add(AudioSegment.Speech("${LETTERS[i]}.", voice))
            add(AudioSegment.Speech(text, voice))
            if (i < options.lastIndex) add(AudioSegment.Pause(OPTION_GAP_MS))
        }
    }

    /** Part 2 answers are read by a different voice: opposite gender and, usually, accent. */
    private fun responderFor(questionVoice: VoiceSpec, group: QuestionGroup): VoiceSpec {
        val gender = if (questionVoice.gender == VoiceGender.MALE) VoiceGender.FEMALE else VoiceGender.MALE
        val accents = Accent.entries
        val accent = accents[(accents.indexOf(questionVoice.accent) + 1 + seed(group) % (accents.size - 1)) % accents.size]
        return VoiceSpec(accent, gender)
    }

    /** Stable per-group number so the same group always sounds the same. */
    private fun seed(group: QuestionGroup): Int = abs(group.id.hashCode())
}
