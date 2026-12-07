package com.khang.toeic.core.data

import com.khang.toeic.core.database.dao.StemRow

/** Example sentences for a flashcard taken from the app's own questions (Part 5 blanks filled in). */
object InAppExamples {
    private const val BLANK = "-------"

    fun pick(word: String, rows: List<StemRow>, max: Int = 3): List<String> {
        val w = word.trim()
        if (w.isEmpty()) return emptyList()
        val pattern = Regex("(?<![\\p{L}])" + Regex.escape(w) + "(?![\\p{L}])", RegexOption.IGNORE_CASE)
        return rows.asSequence()
            .mapNotNull { row ->
                val stem = row.stem ?: return@mapNotNull null
                val filled = if (BLANK in stem) stem.replace(BLANK, row.options.getOrNull(row.answer) ?: return@mapNotNull null) else stem
                filled.trim().takeIf { it.endsWith('.') || it.endsWith('?') || it.endsWith('!') }
            }
            .filter { pattern.containsMatchIn(it) && it.length in 20..220 }
            .distinct()
            .sortedBy { it.length }
            .take(max)
            .toList()
    }
}
