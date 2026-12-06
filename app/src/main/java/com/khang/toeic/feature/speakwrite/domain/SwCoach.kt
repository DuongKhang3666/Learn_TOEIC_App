package com.khang.toeic.feature.speakwrite.domain

import com.khang.toeic.core.model.SwTask
import java.util.Locale
import kotlin.math.max
import kotlin.math.roundToInt

/** How a remark should be shown. */
enum class Tone { GOOD, TIP, PROBLEM }

/**
 * One rule-based remark on an answer (weakness #5). The UI turns each into a Vietnamese sentence;
 * the data stays here so it can be tested and exported.
 */
sealed interface Remark {
    val tone: Tone

    data class Length(val words: Int, val min: Int, val max: Int?, override val tone: Tone) : Remark
    data class SentenceLength(val average: Int, val longest: Int, override val tone: Tone) : Remark
    data class Repeated(val words: List<Pair<String, Int>>) : Remark { override val tone = Tone.TIP }
    data class Linking(val used: List<String>, val target: Int, override val tone: Tone) : Remark
    data class Phrases(val used: Int, val total: Int, override val tone: Tone) : Remark
    data class Spelling(val words: List<String>) : Remark { override val tone = if (words.isEmpty()) Tone.GOOD else Tone.PROBLEM }
    data class SpellingUnavailable(val dummy: Unit = Unit) : Remark { override val tone = Tone.TIP }
    data class Greeting(val greeting: Boolean, val closing: Boolean) : Remark {
        override val tone = if (greeting && closing) Tone.GOOD else Tone.PROBLEM
    }
    data class Questions(val asked: Int, val required: Int) : Remark { override val tone = if (asked >= required) Tone.GOOD else Tone.PROBLEM }
    data class Paragraphs(val count: Int, val min: Int) : Remark { override val tone = if (count >= min) Tone.GOOD else Tone.TIP }
    data class Example(val present: Boolean) : Remark { override val tone = if (present) Tone.GOOD else Tone.TIP }
    data class Rate(val wordsPerMinute: Int, override val tone: Tone) : Remark
    data class Silence(val percent: Int, override val tone: Tone) : Remark
    data class Fillers(val found: List<Pair<String, Int>>) : Remark { override val tone = if (found.sumOf { it.second } <= 2) Tone.GOOD else Tone.TIP }
    data class Keywords(val covered: Int, val total: Int, val missing: List<String>, override val tone: Tone) : Remark
}

private val WORD = Regex("[A-Za-z]+(?:['’][A-Za-z]+)*")
private fun tokens(text: String) = WORD.findAll(text).map { it.value.lowercase(Locale.ROOT).replace('’', '\'') }.toList()
private fun sentences(text: String) = text.split(Regex("(?<=[.!?])\\s+|\\n+")).map { it.trim() }.filter { WORD.containsMatchIn(it) }
private fun containsPhrase(lower: String, phrase: String) = Regex("\\b${Regex.escape(phrase.lowercase(Locale.ROOT))}\\b").containsMatchIn(lower)

object SwCoach {

    val LINKING_WORDS = listOf(
        "however", "therefore", "in addition", "additionally", "moreover", "furthermore", "for example", "for instance",
        "first", "firstly", "second", "secondly", "finally", "in conclusion", "as a result", "because", "although",
        "on the other hand", "in my opinion", "also", "besides", "consequently", "while", "since", "so that",
        "to sum up", "overall", "in contrast", "instead", "otherwise", "then", "after that", "as well as",
    )
    val FILLERS = listOf("um", "uh", "er", "erm", "hmm", "like", "you know", "i mean", "actually", "basically", "kind of", "sort of")
    private val GREETINGS = listOf("dear", "hello", "hi", "good morning", "good afternoon", "to whom it may concern")
    private val CLOSINGS = listOf("regards", "sincerely", "best", "thank you", "thanks", "yours", "cheers")
    private val NUMBERS = mapOf("one" to 1, "two" to 2, "three" to 3, "four" to 4, "1" to 1, "2" to 2, "3" to 3, "4" to 4)

    val STOPWORDS: Set<String> = """
        a an the and or but if then so to of in on at by for with from up down out over under about into onto as is am are
        was were be been being have has had do does did will would can could shall should may might must i you he she it we
        they me him her us them my your his its our their mine yours this that these those there here what which who whom
        whose when where why how all any both each few more most other some such no nor not only own same than too very just
        also s t don't i'm it's that's there's let's we'll i'll you'll they're we're i've you're isn't aren't wasn't can't
        won't would've could've get got go going one two three really think well good great like know want need make
        many much lot lots because would like thing things way people time
    """.split(Regex("\\s+")).filter { it.isNotBlank() }.toSet()

    // ------------------------------------------------------------------ writing

    /**
     * @param misspelled words the device spell checker flagged, or null when it was unavailable.
     */
    fun reviewWriting(text: String, task: SwTask, type: SwTaskType, misspelled: List<String>?): List<Remark> {
        val words = tokens(text)
        if (words.isEmpty()) return emptyList()
        val lower = text.lowercase(Locale.ROOT)
        val out = mutableListOf<Remark>()
        out += if (misspelled == null) Remark.SpellingUnavailable() else Remark.Spelling(misspelled.distinct())
        if (type == SwTaskType.WRITE_SENTENCE) return out

        val (min, maxWords) = if (type == SwTaskType.RESPOND_EMAIL) 100 to 200 else 300 to null
        out += Remark.Length(
            words.size, min, maxWords,
            when {
                words.size < min * 0.7 -> Tone.PROBLEM
                words.size < min || (maxWords != null && words.size > maxWords * 1.3) -> Tone.TIP
                else -> Tone.GOOD
            },
        )
        val lengths = sentences(text).map { tokens(it).size }
        if (lengths.isNotEmpty()) {
            val avg = lengths.average().roundToInt()
            val longest = lengths.max()
            out += Remark.SentenceLength(avg, longest, if (avg in 10..25 && longest <= 40) Tone.GOOD else Tone.TIP)
        }
        repeated(words, threshold = max(3, words.size / 40))?.let { out += it }
        val linkTarget = if (type == SwTaskType.RESPOND_EMAIL) 3 else 5
        val linking = LINKING_WORDS.filter { containsPhrase(lower, it) }
        out += Remark.Linking(linking, linkTarget, if (linking.size >= linkTarget) Tone.GOOD else Tone.TIP)
        if (task.usefulPhrases.isNotEmpty()) {
            val used = task.usefulPhrases.count { phraseUsed(lower, it) }
            out += Remark.Phrases(used, task.usefulPhrases.size, if (used >= 2 || used == task.usefulPhrases.size) Tone.GOOD else Tone.TIP)
        }
        if (type == SwTaskType.RESPOND_EMAIL) {
            val first = lower.trim().lines().firstOrNull().orEmpty()
            val tail = lower.trim().lines().takeLast(3).joinToString(" ")
            out += Remark.Greeting(GREETINGS.any { first.startsWith(it) }, CLOSINGS.any { containsPhrase(tail, it) })
            requiredQuestions(task.prompt)?.let { out += Remark.Questions(text.count { it == '?' }, it) }
        } else {
            val paragraphs = text.split(Regex("\\n\\s*\\n|\\n")).count { WORD.containsMatchIn(it) }
            out += Remark.Paragraphs(paragraphs, 4)
            out += Remark.Example(containsPhrase(lower, "for example") || containsPhrase(lower, "for instance") || containsPhrase(lower, "such as"))
        }
        return out
    }

    /** "ask two questions" / "ask TWO questions" in the prompt → 2. */
    fun requiredQuestions(prompt: String): Int? =
        Regex("(\\w+)\\s+questions?", RegexOption.IGNORE_CASE).findAll(prompt)
            .firstNotNullOfOrNull { NUMBERS[it.groupValues[1].lowercase(Locale.ROOT)] }

    /** Useful phrases often contain placeholders ("I'm writing to …"): match the part before them. */
    private fun phraseUsed(lower: String, phrase: String): Boolean {
        val core = phrase.lowercase(Locale.ROOT).replace('’', '\'')
            .split('…', '/', '(', '[', '+').first().replace("...", "").trim().trimEnd(',', '.')
        return core.length >= 3 && lower.replace('’', '\'').contains(core)
    }

    private fun repeated(words: List<String>, threshold: Int): Remark.Repeated? {
        val counts = words.filter { it.length >= 4 && it !in STOPWORDS }.groupingBy { it }.eachCount()
            .filter { it.value >= threshold }.entries.sortedByDescending { it.value }.take(3).map { it.key to it.value }
        return counts.takeIf { it.isNotEmpty() }?.let { Remark.Repeated(it) }
    }

    // ------------------------------------------------------------------ speaking

    fun reviewSpeaking(transcript: String, durationMs: Long, task: SwTask, type: SwTaskType): List<Remark> {
        val words = tokens(transcript)
        if (words.isEmpty()) return emptyList()
        val out = mutableListOf<Remark>()
        val wpm = if (durationMs > 0) (words.size * 60_000.0 / durationMs).roundToInt() else 0
        out += Remark.Rate(wpm, if (wpm in SpeakingAnalyzer.GOOD_RATE) Tone.GOOD else if (wpm < 80 || wpm > 200) Tone.PROBLEM else Tone.TIP)
        if (type != SwTaskType.READ_ALOUD && durationMs > 0) {
            // Transcripts carry no timing: estimate silence from the words a fluent speaker (150 wpm) needs.
            val speakingMs = words.size / NATURAL_WPM * 60_000.0
            val silence = ((1 - speakingMs / durationMs) * 100).roundToInt().coerceIn(0, 100)
            out += Remark.Silence(silence, if (silence <= 30) Tone.GOOD else if (silence <= 50) Tone.TIP else Tone.PROBLEM)
        }
        val lower = " ${words.joinToString(" ")} "
        val fillers = FILLERS.map { f -> f to Regex("(?<= )${Regex.escape(f)}(?= )").findAll(lower).count() }.filter { it.second > 0 }
        out += Remark.Fillers(fillers)
        if (type != SwTaskType.READ_ALOUD) {
            val keys = keywords(task.sampleAnswer)
            if (keys.isNotEmpty()) {
                val said = words.toSet()
                val missing = keys.filter { k -> said.none { it == k || WritingAnalyzer.containsForm(listOf(it), k) } }
                val covered = keys.size - missing.size
                val share = covered.toFloat() / keys.size
                out += Remark.Keywords(covered, keys.size, missing.take(6), if (share >= 0.5f) Tone.GOOD else if (share >= 0.25f) Tone.TIP else Tone.PROBLEM)
            }
            repeated(words, threshold = max(4, words.size / 25))?.let { out += it }
        }
        return out
    }

    /** Content words of a sample answer, most frequent first (at most [limit]). */
    fun keywords(sample: String, limit: Int = 12): List<String> =
        tokens(sample).filter { it.length >= 4 && it !in STOPWORDS && '\'' !in it }
            .groupingBy { it }.eachCount().entries
            .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenByDescending { it.key.length })
            .take(limit).map { it.key }

    private const val NATURAL_WPM = 150.0
}
