package com.khang.toeic.feature.listening.domain

import java.util.Locale
import kotlin.math.max
import kotlin.math.min

enum class DiffKind { CORRECT, WRONG, MISSING, EXTRA }

/** One aligned position: [expected] is the reference word, [typed] what the learner wrote. */
data class DiffToken(val kind: DiffKind, val expected: String?, val typed: String?)

data class WordDiffResult(val tokens: List<DiffToken>) {
    val expectedCount: Int get() = tokens.count { it.expected != null }
    val correctCount: Int get() = tokens.count { it.kind == DiffKind.CORRECT }
    val missing: List<String> get() = tokens.filter { it.kind == DiffKind.MISSING }.mapNotNull { it.expected }
    val extra: List<String> get() = tokens.filter { it.kind == DiffKind.EXTRA }.mapNotNull { it.typed }
    val wrong: List<Pair<String, String>> get() =
        tokens.filter { it.kind == DiffKind.WRONG }.map { it.expected.orEmpty() to it.typed.orEmpty() }

    /**
     * Share of matched words, 0..1. Extra words count against it, so typing everything you can
     * think of does not score 100 %.
     */
    val accuracy: Float
        get() {
            val denominator = expectedCount + extra.size
            return if (denominator == 0) 1f else correctCount.toFloat() / denominator
        }

    val percent: Int get() = (accuracy * 100).toInt()
}

/**
 * Word diff used by Dictation and Shadowing (spec 6.6): normalise both texts (lowercase, no
 * punctuation, numbers → words, contractions expanded) and align them with a word-level
 * Levenshtein distance. Similar-looking words count as one WRONG word, others as MISSING + EXTRA.
 */
object WordDiff {

    fun diff(expected: String, typed: String): WordDiffResult =
        align(TextNormalizer.words(expected), TextNormalizer.words(typed))

    fun align(a: List<String>, b: List<String>): WordDiffResult {
        val n = a.size
        val m = b.size
        // cost[i][j] = cost of aligning a[i..] with b[j..]; filled backwards so the walk goes forwards.
        val cost = Array(n + 1) { IntArray(m + 1) }
        for (i in n downTo 0) {
            for (j in m downTo 0) {
                cost[i][j] = when {
                    i == n -> (m - j) * GAP
                    j == m -> (n - i) * GAP
                    else -> minOf(
                        cost[i + 1][j + 1] + substitution(a[i], b[j]),
                        cost[i + 1][j] + GAP,
                        cost[i][j + 1] + GAP,
                    )
                }
            }
        }
        val out = mutableListOf<DiffToken>()
        var i = 0
        var j = 0
        while (i < n || j < m) {
            val here = cost[i][j]
            when {
                i < n && j < m && a[i] == b[j] && here == cost[i + 1][j + 1] -> {
                    out += DiffToken(DiffKind.CORRECT, a[i], b[j]); i++; j++
                }
                i < n && j < m && here == cost[i + 1][j + 1] + substitution(a[i], b[j]) &&
                    substitution(a[i], b[j]) < 2 * GAP -> {
                    out += DiffToken(DiffKind.WRONG, a[i], b[j]); i++; j++
                }
                i < n && here == cost[i + 1][j] + GAP -> {
                    out += DiffToken(DiffKind.MISSING, a[i], null); i++
                }
                j < m && here == cost[i][j + 1] + GAP -> {
                    out += DiffToken(DiffKind.EXTRA, null, b[j]); j++
                }
                else -> { // Dissimilar substitution priced like missing + extra.
                    out += DiffToken(DiffKind.MISSING, a[i], null)
                    out += DiffToken(DiffKind.EXTRA, null, b[j]); i++; j++
                }
            }
        }
        return WordDiffResult(out)
    }

    private const val GAP = 2

    /** 0 for equal words, 1 for a likely misspelling, 2 × GAP otherwise (never cheaper than a gap pair). */
    private fun substitution(x: String, y: String): Int = when {
        x == y -> 0
        similar(x, y) -> GAP - 1
        else -> 2 * GAP
    }

    /** Misspelling of the same word: few character edits relative to the length. */
    fun similar(x: String, y: String): Boolean {
        val d = levenshtein(x, y)
        val len = max(x.length, y.length)
        return d <= max(1, len / 3)
    }

    fun levenshtein(x: String, y: String): Int {
        var prev = IntArray(y.length + 1) { it }
        var cur = IntArray(y.length + 1)
        for (i in 1..x.length) {
            cur[0] = i
            for (j in 1..y.length) {
                val c = if (x[i - 1] == y[j - 1]) 0 else 1
                cur[j] = min(min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + c)
            }
            val t = prev; prev = cur; cur = t
        }
        return prev[y.length]
    }
}

/** Text → comparable words. */
object TextNormalizer {

    fun words(text: String): List<String> {
        var s = text.lowercase(Locale.ROOT)
            .replace('’', '\'').replace('‘', '\'')
            .replace('—', ' ').replace('–', ' ')
        s = s.replace(PERCENT) { " ${it.groupValues[1]} percent " }
        s = s.replace(MONEY) { m ->
            val unit = if (m.groupValues[1] == "$") "dollars" else "pounds"
            " ${m.groupValues[2]} $unit "
        }
        s = s.replace(TIME) { m ->
            val h = NumberWords.cardinal(m.groupValues[1].toLong())
            val min = m.groupValues[2].toInt()
            when {
                min == 0 -> " $h o'clock "
                min < 10 -> " $h oh ${NumberWords.cardinal(min.toLong())} "
                else -> " $h ${NumberWords.cardinal(min.toLong())} "
            }
        }
        s = s.replace(ORDINAL) { " ${NumberWords.ordinal(it.groupValues[1].replace(",", "").toLong())} " }
        s = s.replace(DECIMAL) { m ->
            val digits = m.groupValues[2].map { NumberWords.cardinal((it - '0').toLong()) }.joinToString(" ")
            " ${NumberWords.cardinal(m.groupValues[1].toLong())} point $digits "
        }
        s = s.replace(NUMBER) { " ${NumberWords.cardinal(it.value.replace(",", "").toLong())} " }
        // Hyphens and slashes separate words ("e-mail", "twenty-five"); periods inside
        // abbreviations vanish ("a.m." → "am"); other punctuation becomes a space.
        s = s.replace('-', ' ').replace('/', ' ').replace(".", "")
        s = s.replace(NON_WORD, " ")
        return s.split(' ')
            .map { it.trim('\'') }
            .filter { it.isNotEmpty() }
            .flatMap { expand(it) }
    }

    private fun expand(word: String): List<String> {
        CONTRACTIONS[word]?.let { return it.split(' ') }
        return when {
            word.endsWith("n't") -> listOf(word.dropLast(3), "not")
            word.endsWith("'re") -> listOf(word.dropLast(3), "are")
            word.endsWith("'ve") -> listOf(word.dropLast(3), "have")
            word.endsWith("'ll") -> listOf(word.dropLast(3), "will")
            word.endsWith("'d") -> listOf(word.dropLast(2), "would")
            word.endsWith("'m") -> listOf(word.dropLast(2), "am")
            // "it's", "that's", "he's": "is" (could be "has", but both sides expand the same way).
            word.endsWith("'s") && word.dropLast(2) in S_IS -> listOf(word.dropLast(2), "is")
            else -> listOf(word)
        }
    }

    private val CONTRACTIONS = mapOf(
        "won't" to "will not",
        "can't" to "can not",
        "cannot" to "can not",
        "shan't" to "shall not",
        "let's" to "let us",
        "ok" to "okay",
    )
    private val S_IS = setOf("it", "that", "he", "she", "there", "here", "what", "where", "who", "how", "when", "why")

    private val PERCENT = Regex("""(\d+(?:\.\d+)?)\s*%""")
    private val MONEY = Regex("""([$£])\s*(\d[\d,]*(?:\.\d+)?)""")
    private val TIME = Regex("""\b(\d{1,2}):(\d{2})\b""")
    private val ORDINAL = Regex("""\b(\d[\d,]*)(?:st|nd|rd|th)\b""")
    private val DECIMAL = Regex("""\b(\d+)\.(\d+)\b""")
    private val NUMBER = Regex("""\d{1,3}(?:,\d{3})+|\d+""")
    private val NON_WORD = Regex("""[^a-z0-9']+""")
}

/** English number words (cardinal and ordinal), up to the billions. */
object NumberWords {
    private val ONES = listOf(
        "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "ten",
        "eleven", "twelve", "thirteen", "fourteen", "fifteen", "sixteen", "seventeen", "eighteen", "nineteen",
    )
    private val TENS = listOf("", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy", "eighty", "ninety")
    private val SCALES = listOf(1_000_000_000L to "billion", 1_000_000L to "million", 1_000L to "thousand")

    /** 125 → "one hundred twenty five" (space separated, no "and"). */
    fun cardinal(n: Long): String {
        if (n < 0) return "minus ${cardinal(-n)}"
        if (n < 20) return ONES[n.toInt()]
        val parts = mutableListOf<String>()
        var rest = n
        for ((value, name) in SCALES) {
            if (rest >= value) {
                parts += cardinal(rest / value) + " " + name
                rest %= value
            }
        }
        if (rest >= 100) {
            parts += ONES[(rest / 100).toInt()] + " hundred"
            rest %= 100
        }
        if (rest > 0) {
            parts += if (rest < 20) ONES[rest.toInt()] else listOfNotNull(
                TENS[(rest / 10).toInt()],
                ONES[(rest % 10).toInt()].takeIf { rest % 10 != 0L },
            ).joinToString(" ")
        }
        return parts.joinToString(" ")
    }

    fun ordinal(n: Long): String {
        val words = cardinal(n).split(' ')
        val last = words.last()
        val ord = IRREGULAR[last] ?: if (last.endsWith("y")) last.dropLast(1) + "ieth" else last + "th"
        return (words.dropLast(1) + ord).joinToString(" ")
    }

    private val IRREGULAR = mapOf(
        "one" to "first", "two" to "second", "three" to "third", "five" to "fifth",
        "eight" to "eighth", "nine" to "ninth", "twelve" to "twelfth",
    )
}
