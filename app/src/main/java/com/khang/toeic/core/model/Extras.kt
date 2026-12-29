package com.khang.toeic.core.model

import kotlinx.serialization.Serializable

// Extra practice read straight from assets/content (written by tools/content-gen from src/extras):
// confusable words, find-the-error sentences and the in-app guide. Never stored in the database.

@Serializable
data class ExampleLine(val en: String, val vi: String)

@Serializable
data class ConfusableNote(val word: String, val usage: String, val examples: List<ExampleLine>)

/** One fill-in: [sentence] has a single "___"; [answer] is one of the group's words. */
@Serializable
data class ConfusableFill(val sentence: String, val answer: String, val vi: String) {
    val before: String get() = sentence.substringBefore(BLANK)
    val after: String get() = sentence.substringAfter(BLANK)

    companion object {
        const val BLANK = "___"
    }
}

/** A group of words learners mix up (affect / effect…), with how to tell them apart. */
@Serializable
data class Confusable(
    val id: String,
    val level: Int,
    val words: List<String>,
    val summary: String,
    val notes: List<ConfusableNote>,
    val fills: List<ConfusableFill>,
    val grammarId: String? = null,
) {
    val title: String get() = words.joinToString(" / ")
}

/** A sentence with one mistake; [wrong] are the indexes in [tokens] the learner has to tap. */
@Serializable
data class ErrorSentence(
    val id: String,
    val topic: String,
    val topicName: String,
    val grammarId: String,
    val level: Int,
    val tokens: List<String>,
    val wrong: List<Int>,
    val correct: String,
    val vi: String,
    val reason: String,
)

/**
 * A block of the in-app guide: a paragraph, numbered steps, name + text pairs, or buttons that
 * open a screen ([go] = title, subtitle, target key). [only] limits it to "android" or "web".
 */
@Serializable
data class GuideBlock(
    val only: String? = null,
    val p: String? = null,
    val steps: List<String>? = null,
    val list: List<List<String>>? = null,
    val go: List<List<String>>? = null,
)

@Serializable
data class GuideSection(val id: String, val title: String, val sub: String, val blocks: List<GuideBlock>)
