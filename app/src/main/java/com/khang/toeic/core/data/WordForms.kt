package com.khang.toeic.core.data

import java.util.Locale

/** Very small English lemmatizer for tap-to-lookup: "companies" → "company", "planned" → "plan". */
object WordForms {

    fun candidates(raw: String): List<String> {
        val word = raw.trim().lowercase(Locale.ROOT)
            .trim { !it.isLetter() }
            .removeSuffix("'s").removeSuffix("’s")
        if (word.isEmpty()) return emptyList()
        val out = linkedSetOf(word)
        fun add(s: String) {
            if (s.length >= 2) out += s
        }
        when {
            word.endsWith("ies") -> add(word.dropLast(3) + "y")
            word.endsWith("ves") -> {
                add(word.dropLast(3) + "f")
                add(word.dropLast(3) + "fe")
            }
            word.endsWith("es") -> {
                add(word.dropLast(2))
                add(word.dropLast(1))
            }
            word.endsWith("s") && !word.endsWith("ss") -> add(word.dropLast(1))
        }
        if (word.endsWith("ied")) add(word.dropLast(3) + "y")
        if (word.endsWith("ed")) {
            val stem = word.dropLast(2)
            add(stem)
            add(word.dropLast(1)) // used → use
            if (stem.length >= 3 && stem.last() == stem[stem.length - 2]) add(stem.dropLast(1)) // planned → plan
        }
        if (word.endsWith("ing")) {
            val stem = word.dropLast(3)
            add(stem)
            add(stem + "e") // making → make
            if (stem.length >= 3 && stem.last() == stem[stem.length - 2]) add(stem.dropLast(1)) // running → run
        }
        if (word.endsWith("ly")) add(word.dropLast(2))
        return out.toList()
    }
}
