package com.khang.toeic.feature.vocab.study

import androidx.annotation.Keep
import com.khang.toeic.core.model.VocabItem
import kotlin.random.Random

@Keep
enum class StudyKind { REVIEW, NEW }

/** What the user picked in the hub; MIXED rotates the quiz exercises. */
@Keep
enum class StudyMode { FLIP, MEANING, LISTEN, FILL, TYPE, MIXED }

/** TYPE = see the Vietnamese meaning, type the English word (active recall, spelling for Writing). */
enum class Exercise { FLIP, MEANING, LISTEN, FILL, TYPE }

object StudyExercises {
    const val BLANK = "_____"

    /** The example sentence with the word (or an inflected form: launched, agendas…) blanked out. */
    fun cloze(item: VocabItem): String? {
        val example = item.exampleEn ?: return null
        val pattern = Regex("\\b" + Regex.escape(item.word) + "[a-z]*\\b", RegexOption.IGNORE_CASE)
        if (!pattern.containsMatchIn(example)) return null
        return pattern.replace(example, BLANK)
    }

    /**
     * Three other words to use as wrong options, same part of speech first; distinct by
     * [key] so no two options read the same.
     */
    fun distractors(item: VocabItem, pool: List<VocabItem>, random: Random, key: (VocabItem) -> String): List<VocabItem> {
        val others = pool.filter { it.id != item.id && key(it).isNotBlank() && !key(it).equals(key(item), ignoreCase = true) }
        val (samePos, rest) = others.shuffled(random).partition { it.pos == item.pos }
        return (samePos + rest).distinctBy { key(it).lowercase() }.take(3)
    }

    /** Typed answers ignore case, surrounding spaces and repeated inner spaces. */
    fun matches(typed: String, word: String): Boolean =
        normalize(typed) == normalize(word)

    private fun normalize(s: String) = s.trim().lowercase().replace(Regex("\\s+"), " ")

    /** The exercise for one card: new words are always introduced on a flip card. */
    fun exerciseFor(mode: StudyMode, isNew: Boolean, index: Int, canListen: Boolean, item: VocabItem): Exercise {
        if (isNew) return Exercise.FLIP
        val wanted = when (mode) {
            StudyMode.FLIP -> Exercise.FLIP
            StudyMode.MEANING -> Exercise.MEANING
            StudyMode.LISTEN -> Exercise.LISTEN
            StudyMode.FILL -> Exercise.FILL
            StudyMode.TYPE -> Exercise.TYPE
            StudyMode.MIXED -> MIXED_ORDER[index % MIXED_ORDER.size]
        }
        return when {
            wanted == Exercise.LISTEN && !canListen -> Exercise.MEANING
            wanted == Exercise.FILL && cloze(item) == null -> Exercise.MEANING
            else -> wanted
        }
    }

    /** "b _ _ _ _ t" for budget: first letter and length, spaces kept for phrases. */
    fun hint(word: String): String =
        word.mapIndexed { i, c -> if (i == 0 || !c.isLetter()) c.toString() else "_" }.joinToString(" ")

    private val MIXED_ORDER = listOf(Exercise.MEANING, Exercise.FILL, Exercise.LISTEN, Exercise.TYPE, Exercise.FLIP)
}
