package com.khang.toeic.core.designsystem.component

import androidx.annotation.StringRes
import com.khang.toeic.R
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.TestType
import com.khang.toeic.core.scoring.ScoreLevel

@get:StringRes
val ScoreLevel.nameRes: Int
    get() = when (this) {
        ScoreLevel.L0 -> R.string.level_l0
        ScoreLevel.L1 -> R.string.level_l1
        ScoreLevel.L2 -> R.string.level_l2
        ScoreLevel.L3 -> R.string.level_l3
        ScoreLevel.L4 -> R.string.level_l4
        ScoreLevel.L5 -> R.string.level_l5
    }

@get:StringRes
val ScoreLevel.focusRes: Int
    get() = when (this) {
        ScoreLevel.L0 -> R.string.level_focus_l0
        ScoreLevel.L1 -> R.string.level_focus_l1
        ScoreLevel.L2 -> R.string.level_focus_l2
        ScoreLevel.L3 -> R.string.level_focus_l3
        ScoreLevel.L4 -> R.string.level_focus_l4
        ScoreLevel.L5 -> R.string.level_focus_l5
    }

@get:StringRes
val AttemptKind.labelRes: Int
    get() = when (this) {
        AttemptKind.PLACEMENT -> R.string.kind_placement
        AttemptKind.FULL -> R.string.kind_full
        AttemptKind.MINI -> R.string.kind_mini
        AttemptKind.LISTENING -> R.string.kind_listening
        AttemptKind.READING -> R.string.kind_reading
        AttemptKind.PRACTICE -> R.string.kind_practice
        AttemptKind.UNIT -> R.string.kind_unit
        AttemptKind.REVIEW_MISTAKES -> R.string.kind_review_mistakes
    }

@get:StringRes
val TestType.labelRes: Int
    get() = when (this) {
        TestType.PLACEMENT -> R.string.type_placement
        TestType.FULL -> R.string.type_full
        TestType.MINI -> R.string.type_mini
        TestType.LISTENING -> R.string.type_listening
        TestType.READING -> R.string.type_reading
        TestType.SPEAKING -> R.string.type_speaking
        TestType.WRITING -> R.string.type_writing
        TestType.UNIT -> R.string.type_unit
    }

@StringRes
fun partNameRes(part: Int): Int = when (part) {
    1 -> R.string.part_name_1
    2 -> R.string.part_name_2
    3 -> R.string.part_name_3
    4 -> R.string.part_name_4
    5 -> R.string.part_name_5
    6 -> R.string.part_name_6
    else -> R.string.part_name_7
}

/** Readable name of a question's skill tag (spec 7.2); null = unknown tag, show it raw. */
@StringRes
fun skillTagRes(tag: String?): Int? = when (tag) {
    null -> R.string.tag_none
    "grammar.connector", "grammar.conjunction", "grammar.transition", "grammar.correlative" -> R.string.skill_grammar_connector
    "grammar.gerund_infinitive", "grammar.gerund", "grammar.infinitive" -> R.string.skill_grammar_gerund_infinitive
    "grammar.prep_conj", "grammar.preposition", "grammar.prep_collocation" -> R.string.skill_grammar_prep_conj
    "grammar.relative_clause" -> R.string.skill_grammar_relative_clause
    "grammar.verb_tense", "grammar.tense", "grammar.time_adverb" -> R.string.skill_grammar_verb_tense
    "grammar.word_form" -> R.string.skill_grammar_word_form
    "listening.photo_action", "listening.photo_state" -> R.string.skill_listening_photo
    "listening.wh_question", "listening.choice", "listening.choice_question", "listening.negative_question",
    "listening.statement", "listening.offer_request", "listening.yes_no", "listening.tag_question",
    "listening.indirect_question",
    -> R.string.skill_listening_question_type
    "listening.request", "listening.offer", "listening.suggestion" -> R.string.skill_listening_request
    "listening.detail", "listening.paraphrase", "listening.speaker_identity", "listening.speaker",
    "listening.listener", "listening.audience", "listening.location", "listening.reason", "listening.problem",
    "listening.decision",
    -> R.string.skill_listening_detail
    "listening.main_idea", "listening.purpose" -> R.string.skill_listening_main_idea
    "listening.inference", "listening.intention" -> R.string.skill_listening_inference
    "listening.implied_meaning" -> R.string.skill_listening_implied
    "listening.next_action" -> R.string.skill_listening_next_action
    "listening.graphic" -> R.string.skill_listening_graphic
    "reading.detail", "reading.next_action", "reading.reason", "reading.problem", "reading.request",
    "reading.suggestion", "reading.offer", "reading.location", "reading.audience",
    -> R.string.skill_reading_detail
    "reading.purpose", "reading.main_idea" -> R.string.skill_reading_main_idea
    "reading.intention", "reading.inference" -> R.string.skill_reading_inference
    "reading.implied_meaning" -> R.string.skill_reading_implied
    "reading.vocab_in_context", "reading.synonym", "reading.paraphrase" -> R.string.skill_reading_vocab
    "reading.sentence_insertion", "reading.insertion", "reading.insert_sentence" -> R.string.skill_reading_insert_sentence
    "reading.cross_reference" -> R.string.skill_reading_cross_reference
    "reading.not_true" -> R.string.skill_reading_not_true
    else -> when {
        tag.startsWith("vocab.") -> R.string.skill_vocab
        tag.startsWith("grammar.") -> R.string.skill_grammar_other
        else -> null
    }
}

@StringRes
fun trapTagRes(tag: String?): Int? = when (tag) {
    null -> R.string.tag_none
    "repeated_word" -> R.string.trap_repeated_word
    "similar_sound" -> R.string.trap_similar_sound
    "similar_word_different_meaning", "similar_form" -> R.string.trap_similar_word
    "related_object", "related_topic", "mixed_detail" -> R.string.trap_related
    "wrong_action", "wearing_vs_putting_on", "no_people_passive" -> R.string.trap_wrong_action
    "by_vs_until", "missing_preposition", "preposition_vs_conjunction", "to_preposition" -> R.string.trap_grammar
    else -> null
}
