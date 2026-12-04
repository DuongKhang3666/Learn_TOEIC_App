package com.khang.toeic.feature.listening.domain

import com.khang.toeic.core.audio.VoiceGender
import com.khang.toeic.core.audio.VoiceSpec
import com.khang.toeic.core.model.Accent
import com.khang.toeic.core.model.QuestionGroup

/** One sentence to dictate or shadow, with the voice that reads it. */
data class DrillSentence(val text: String, val voice: VoiceSpec, val speaker: String? = null)

/**
 * Turns a Listening group (Parts 1–4) into short sentences (spec 5.7): Part 1 = the four
 * statements, Part 2 = the question then the three responses, Parts 3–4 = the transcript cut
 * into sentences, each keeping its speaker's voice.
 */
object DrillSentences {

    fun of(group: QuestionGroup, narratorAccent: Accent = Accent.US): List<DrillSentence> = when (group.part) {
        1 -> {
            val voice = VoiceSpec(narratorAccent, VoiceGender.FEMALE)
            group.questions.firstOrNull()?.options.orEmpty().map { DrillSentence(it, voice) }
        }
        2 -> {
            val asked = group.transcript.flatMap { line ->
                SentenceSplitter.split(line.text).map { DrillSentence(it, VoiceSpec.forSpeaker(line.speaker, line.accent), line.speaker) }
            }
            val askerGender = asked.lastOrNull()?.voice?.gender ?: VoiceGender.FEMALE
            val responder = VoiceSpec(
                narratorAccent,
                if (askerGender == VoiceGender.MALE) VoiceGender.FEMALE else VoiceGender.MALE,
            )
            asked + group.questions.firstOrNull()?.options.orEmpty().map { DrillSentence(it, responder) }
        }
        3, 4 -> group.transcript.flatMap { line ->
            val voice = VoiceSpec.forSpeaker(line.speaker, line.accent)
            SentenceSplitter.split(line.text).map { DrillSentence(it, voice, line.speaker) }
        }
        else -> emptyList()
    }

    /** "The report is due." → "T__ r_____ i_ d__." — first letters kept as a hint. */
    fun firstLetterHint(sentence: String): String = buildString {
        var atWordStart = true
        for (c in sentence) {
            if (c.isLetterOrDigit()) {
                append(if (atWordStart) c else '_')
                atWordStart = false
            } else {
                append(c)
                // An apostrophe keeps the word going ("don't" → "d__'_").
                atWordStart = c != '\''
            }
        }
    }
}

/** Splits a paragraph into sentences without breaking on "Mr.", "Dr.", "a.m."… */
object SentenceSplitter {

    private val ABBREVIATIONS = setOf(
        "mr", "mrs", "ms", "dr", "st", "jr", "sr", "co", "inc", "ltd", "corp", "dept", "vs", "etc",
        "jan", "feb", "mar", "apr", "jun", "jul", "aug", "sep", "sept", "oct", "nov", "dec",
    )

    fun split(text: String): List<String> {
        val out = mutableListOf<String>()
        val current = StringBuilder()
        var i = 0
        while (i < text.length) {
            val c = text[i]
            current.append(c)
            if (c == '.' || c == '!' || c == '?') {
                // Swallow closing quotes / repeated marks that belong to this sentence.
                while (i + 1 < text.length && text[i + 1] in "\"')!?") {
                    i++
                    current.append(text[i])
                }
                val next = text.getOrNull(i + 1)
                val nextStart = text.drop(i + 1).trimStart().firstOrNull()
                if ((next == null || next.isWhitespace()) && (nextStart == null || nextStart.isUpperCase() || nextStart.isDigit() || nextStart == '"') &&
                    !(c == '.' && endsWithAbbreviation(current))
                ) {
                    current.toString().trim().takeIf { it.isNotEmpty() }?.let(out::add)
                    current.clear()
                }
            }
            i++
        }
        current.toString().trim().takeIf { it.isNotEmpty() }?.let(out::add)
        return out
    }

    /** "… Mr." before "Smith" is not the end of a sentence. ("a.m." only splits before a capital.) */
    private fun endsWithAbbreviation(sentence: CharSequence): Boolean {
        val word = sentence.trimEnd('.').takeLastWhile { it.isLetter() }.toString().lowercase()
        return word in ABBREVIATIONS
    }
}
