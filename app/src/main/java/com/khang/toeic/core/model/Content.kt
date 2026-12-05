package com.khang.toeic.core.model

import androidx.annotation.Keep
import kotlinx.serialization.Serializable

/*
 * Learning-content model. These classes are both the domain model and the JSON schema of
 * the bundled content files in assets/content (spec 8.1). Keep field names stable: renaming
 * one breaks existing content files.
 */

/** How a question group may be used, so test-only items never leak into practice. */
@Serializable
enum class ContentUsage { PRACTICE, PLACEMENT, TEST }

/** Where a content item came from. Bundled items are replaced on reseed; imported ones are kept. */
@Serializable
enum class ContentSource { HANDMADE, GENERATED, IMPORTED }

@Serializable
enum class Accent { US, UK, AU, CA }

@Serializable
enum class Skill { LISTENING, READING, SPEAKING, WRITING }

/** One line of a Listening transcript, spoken by one voice. */
@Serializable
data class TranscriptLine(
    /** "M" (man), "W" (woman), or a role name such as "M2". */
    val speaker: String,
    val accent: Accent = Accent.US,
    val text: String,
)

/** One reading text (email, notice, article, chat, form…). Part 6 blanks are marked [[1]]..[[4]]. */
@Serializable
data class Passage(
    val type: String,
    val title: String? = null,
    val text: String,
)

/** A table-like graphic (schedule, price list, chart data) rendered in Compose. */
@Serializable
data class Graphic(
    val title: String? = null,
    val columns: List<String>,
    val rows: List<List<String>>,
)

@Serializable
data class Question(
    val id: String,
    /** Null for Part 1, Part 2 and Part 6 blanks (the question is heard / is the blank). */
    val stem: String? = null,
    /** 3 options for Part 2, 4 for every other part. */
    val options: List<String>,
    /** 0-based index of the correct option. */
    val answer: Int,
    val explanationVi: String,
    /** e.g. grammar.word_form, listening.main_idea, reading.insert_sentence */
    val skillTag: String? = null,
    /** e.g. similar_sound, repeated_word, wrong_tense */
    val trapTag: String? = null,
    val difficulty: Int,
    val keyVocab: List<String> = emptyList(),
)

/**
 * Material shared by one or more questions: a photo (Part 1), a spoken question (Part 2),
 * a conversation/talk (Part 3/4), a single sentence (Part 5) or text(s) (Part 6/7).
 */
@Serializable
data class QuestionGroup(
    val id: String,
    val part: Int,
    val topic: String,
    val difficulty: Int,
    val usage: ContentUsage = ContentUsage.PRACTICE,
    val source: ContentSource = ContentSource.HANDMADE,
    val imageRef: String? = null,
    /** Scene description; used for Part 1 until a photo exists, and for accessibility. */
    val imageDescription: String? = null,
    val passages: List<Passage> = emptyList(),
    val transcript: List<TranscriptLine> = emptyList(),
    val graphic: Graphic? = null,
    val audioRef: String? = null,
    val translationVi: String? = null,
    val questions: List<Question>,
)

@Serializable
data class VocabItem(
    val id: String,
    val word: String,
    val ipaUs: String? = null,
    val ipaUk: String? = null,
    val pos: String,
    val meaningVi: String,
    val definitionEn: String? = null,
    val exampleEn: String? = null,
    val exampleVi: String? = null,
    val collocations: List<String> = emptyList(),
    val wordFamily: List<String> = emptyList(),
    val synonyms: List<String> = emptyList(),
    val topic: String,
    /** Roadmap level 0..5 (spec 5.2). */
    val level: Int,
    val source: ContentSource = ContentSource.HANDMADE,
)

@Serializable
data class GrammarTopic(
    val id: String,
    val title: String,
    val level: Int,
    val order: Int,
    /** Practice questions with this skillTag belong to the topic. */
    val skillTag: String,
    val contentMd: String,
    val source: ContentSource = ContentSource.HANDMADE,
)

@Serializable
// @Keep: used as a navigation route argument, resolved by class name at runtime (R8).
@Keep
enum class SwSkill { SPEAKING, WRITING }

/** One Speaking (Q1–11) or Writing (Q1–8) task. */
@Serializable
data class SwTask(
    val id: String,
    val setId: String,
    val skill: SwSkill,
    val taskNo: Int,
    val prompt: String,
    val imageRef: String? = null,
    val imageDescription: String? = null,
    /** Schedule/table text for Speaking Q8–10, the incoming email for Writing Q6–7. */
    val infoText: String? = null,
    /** Writing Q1–5: the two words that must be used. */
    val requiredWords: List<String> = emptyList(),
    val prepSec: Int,
    val responseSec: Int,
    val sampleAnswer: String,
    val template: String? = null,
    val usefulPhrases: List<String> = emptyList(),
    val difficulty: Int,
    val usage: ContentUsage = ContentUsage.PRACTICE,
    val source: ContentSource = ContentSource.HANDMADE,
)

@Serializable
enum class TestType { PLACEMENT, FULL, MINI, LISTENING, READING, SPEAKING, WRITING, UNIT }

@Serializable
data class TestDefinition(
    val id: String,
    val type: TestType,
    val title: String,
    val durationSec: Int,
    val level: Int? = null,
    /** Ordered ids of question groups (L&R) or sw tasks (S&W). */
    val items: List<String>,
    val source: ContentSource = ContentSource.HANDMADE,
)

@Serializable
data class PracticeSpec(
    val part: Int,
    val count: Int,
    val difficultyMin: Int = 1,
    val difficultyMax: Int = 5,
)

@Serializable
data class RoadmapUnit(
    val id: String,
    val level: Int,
    val order: Int,
    val title: String,
    val description: String,
    val grammarTopicIds: List<String> = emptyList(),
    val vocabTopic: String? = null,
    val practice: List<PracticeSpec> = emptyList(),
    val unitTestId: String? = null,
    val source: ContentSource = ContentSource.HANDMADE,
)

/** assets/content/manifest.json */
@Serializable
data class ContentManifest(
    val version: Int,
    val questionFiles: List<String>,
    val vocabFiles: List<String>,
    val grammarFiles: List<String>,
    val swTaskFiles: List<String>,
    val testFiles: List<String>,
    val roadmapFiles: List<String>,
)

/** Everything parsed from the bundled content, before it goes into the database. */
data class ContentBundle(
    val version: Int,
    val groups: List<QuestionGroup>,
    val vocab: List<VocabItem>,
    val grammar: List<GrammarTopic>,
    val swTasks: List<SwTask>,
    val tests: List<TestDefinition>,
    val roadmap: List<RoadmapUnit>,
)
