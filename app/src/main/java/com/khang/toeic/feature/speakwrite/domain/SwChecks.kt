package com.khang.toeic.feature.speakwrite.domain

import com.khang.toeic.core.data.WordForms
import com.khang.toeic.feature.listening.domain.TextNormalizer
import com.khang.toeic.feature.listening.domain.WordDiff
import com.khang.toeic.feature.listening.domain.WordDiffResult
import kotlinx.serialization.Serializable
import java.util.Locale
import kotlin.math.roundToInt

/** Local metrics of a spoken answer (spec 6.6), stored as JSON in sw_response.localMetrics. */
@Serializable
data class SpeakingMetrics(
    val words: Int,
    val wordsPerMinute: Int,
    /** Read-aloud only: share of the text read correctly, 0..1. */
    val accuracy: Float? = null,
    val missing: List<String> = emptyList(),
    val wrong: List<String> = emptyList(),
)

/** Local checks of a written answer, stored as JSON in sw_response.localMetrics. */
@Serializable
data class WritingMetrics(
    val words: Int,
    val sentences: Int,
    /** Writing Q1–5 only. */
    val sentenceCheck: SentenceCheck? = null,
)

@Serializable
data class SentenceCheck(
    /** Required word → whether some form of it is in the sentence. */
    val requiredWords: Map<String, Boolean>,
    val hasVerb: Boolean,
    val capitalStart: Boolean,
    val periodEnd: Boolean,
    val singleSentence: Boolean,
) {
    val passed: Boolean get() = requiredWords.values.all { it } && hasVerb && capitalStart && periodEnd && singleSentence
}

object SpeakingAnalyzer {

    fun wordCount(transcript: String): Int = TextNormalizer.words(transcript).size

    fun wordsPerMinute(transcript: String, durationMs: Long): Int {
        if (durationMs <= 0) return 0
        return (wordCount(transcript) * 60_000.0 / durationMs).roundToInt()
    }

    /** Q1–2: compare what was heard with the text to read. */
    fun readAloud(text: String, transcript: String): WordDiffResult = WordDiff.diff(text, transcript)

    fun metrics(transcript: String, durationMs: Long, readAloudText: String?): SpeakingMetrics {
        val diff = readAloudText?.let { readAloud(it, transcript) }
        return SpeakingMetrics(
            words = wordCount(transcript),
            wordsPerMinute = wordsPerMinute(transcript, durationMs),
            accuracy = diff?.accuracy,
            missing = diff?.missing.orEmpty(),
            wrong = diff?.wrong?.map { it.first }.orEmpty(),
        )
    }

    /** Comfortable speaking rate for the test, words per minute. */
    val GOOD_RATE = 110..170
}

object WritingAnalyzer {

    private val WORD = Regex("[A-Za-z]+(?:['’][A-Za-z]+)*")

    fun words(text: String): List<String> = WORD.findAll(text).map { it.value }.toList()

    fun wordCount(text: String): Int = words(text).size

    fun sentenceCount(text: String): Int =
        text.split(Regex("(?<=[.!?])\\s+")).count { it.isNotBlank() && WORD.containsMatchIn(it) }

    fun metrics(text: String, requiredWords: List<String>, isSentenceTask: Boolean): WritingMetrics = WritingMetrics(
        words = wordCount(text),
        sentences = sentenceCount(text),
        sentenceCheck = if (isSentenceTask) checkSentence(text, requiredWords) else null,
    )

    /** Writing Q1–5 (spec 6.6). */
    fun checkSentence(text: String, requiredWords: List<String>): SentenceCheck {
        val trimmed = text.trim()
        val tokens = words(trimmed).map { it.lowercase(Locale.ROOT) }
        return SentenceCheck(
            requiredWords = requiredWords.associateWith { required -> containsForm(tokens, required) },
            hasVerb = hasConjugatedVerb(tokens),
            capitalStart = trimmed.firstOrNull()?.isUpperCase() == true,
            periodEnd = trimmed.endsWith("."),
            singleSentence = trimmed.isNotEmpty() && sentenceCount(trimmed) == 1,
        )
    }

    /** Whether [tokens] contain [required] or an inflected form of it (-s, -ed, -ing, irregular). */
    fun containsForm(tokens: List<String>, required: String): Boolean {
        val target = required.lowercase(Locale.ROOT).trim()
        val parts = target.split(' ').filter { it.isNotEmpty() }
        if (parts.size > 1) {
            // A phrase ("next to"): its words in order, side by side.
            return tokens.windowed(parts.size).any { window -> window.zip(parts).all { (t, p) -> matches(t, p) } }
        }
        return tokens.any { matches(it, target) }
    }

    private fun matches(token: String, base: String): Boolean =
        token == base || base in WordForms.candidates(token) || IRREGULAR[base]?.contains(token) == true

    /**
     * Heuristic: an auxiliary or modal, an irregular past form, a word ending in -ed, or a word
     * after a subject pronoun ("they sit") counts as a conjugated verb.
     */
    fun hasConjugatedVerb(tokens: List<String>): Boolean {
        if (tokens.any { it in AUXILIARIES || it in IRREGULAR_PAST }) return true
        if (tokens.any { it.length > 3 && it.endsWith("ed") }) return true
        if (tokens.any { t -> AUX_CONTRACTIONS.any { t.endsWith(it) } }) return true
        return tokens.zipWithNext().any { (a, b) ->
            (a in SUBJECTS && b !in NOT_VERBS) ||
                // "the man rides": an -s word after something that is not a determiner.
                (b.length > 3 && b.endsWith("s") && !b.endsWith("ss") && a !in DETERMINERS && b !in NOT_VERBS)
        }
    }

    private val AUXILIARIES = setOf(
        "am", "is", "are", "was", "were", "be", "been", "has", "have", "had", "do", "does", "did",
        "will", "would", "can", "could", "shall", "should", "may", "might", "must",
    )
    private val AUX_CONTRACTIONS = listOf("'s", "’s", "'re", "’re", "'m", "’m", "'ve", "’ve", "'ll", "’ll", "'d", "’d")
    private val SUBJECTS = setOf("i", "you", "he", "she", "it", "we", "they", "people", "everyone", "someone")
    private val DETERMINERS = setOf(
        "the", "a", "an", "some", "many", "several", "few", "two", "three", "four", "five", "these", "those",
        "his", "her", "their", "our", "my", "your", "its", "of", "in", "on", "at", "with", "and", "for", "by", "all",
    )
    private val NOT_VERBS = setOf("and", "or", "but", "the", "a", "an", "to", "in", "on", "at", "with", "who", "that", "all", "also")

    /** Irregular verbs likely in picture sentences: base → other forms. */
    val IRREGULAR: Map<String, Set<String>> = mapOf(
        "be" to setOf("am", "is", "are", "was", "were", "been", "being"),
        "ride" to setOf("rode", "ridden"),
        "sit" to setOf("sat"),
        "shake" to setOf("shook", "shaken"),
        "stand" to setOf("stood"),
        "take" to setOf("took", "taken"),
        "give" to setOf("gave", "given"),
        "write" to setOf("wrote", "written"),
        "speak" to setOf("spoke", "spoken"),
        "drive" to setOf("drove", "driven"),
        "eat" to setOf("ate", "eaten"),
        "hold" to setOf("held"),
        "buy" to setOf("bought"),
        "bring" to setOf("brought"),
        "make" to setOf("made"),
        "put" to setOf("put"),
        "read" to setOf("read"),
        "leave" to setOf("left"),
        "meet" to setOf("met"),
        "pay" to setOf("paid"),
        "go" to setOf("went", "gone", "goes"),
        "do" to setOf("did", "done", "does"),
        "have" to setOf("has", "had"),
        "see" to setOf("saw", "seen"),
        "wear" to setOf("wore", "worn"),
        "carry" to setOf("carried", "carries"),
        "fly" to setOf("flew", "flown", "flies"),
        "lie" to setOf("lay", "lain", "lying"),
        "run" to setOf("ran"),
        "sell" to setOf("sold"),
        "tell" to setOf("told"),
        "think" to setOf("thought"),
        "teach" to setOf("taught"),
        "find" to setOf("found"),
        "get" to setOf("got", "gotten"),
        "keep" to setOf("kept"),
        "send" to setOf("sent"),
        "spend" to setOf("spent"),
        "build" to setOf("built"),
        "lead" to setOf("led"),
        "feel" to setOf("felt"),
        "begin" to setOf("began", "begun"),
        "choose" to setOf("chose", "chosen"),
        "come" to setOf("came"),
        "become" to setOf("became"),
        "grow" to setOf("grew", "grown"),
        "show" to setOf("showed", "shown"),
        "hang" to setOf("hung"),
        "set" to setOf("set"),
        "cut" to setOf("cut"),
    )

    private val IRREGULAR_PAST: Set<String> =
        IRREGULAR.filterKeys { it != "be" && it != "have" && it != "do" }.values.flatten()
            .filter { it !in setOf("put", "read", "set", "cut", "left", "lying", "goes", "flies", "carries") }.toSet()
}
