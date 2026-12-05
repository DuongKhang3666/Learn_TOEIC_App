package com.khang.toeic.core.model

import androidx.annotation.Keep

/** Kinds of test/practice sessions stored in `attempt` (spec 7.3). */
enum class AttemptKind { PLACEMENT, FULL, MINI, LISTENING, READING, PRACTICE, UNIT, REVIEW_MISTAKES }

/** Attempt kind for an L&R test; null for Speaking/Writing sets, which are not scored this way. */
fun TestType.toAttemptKind(): AttemptKind? = when (this) {
    TestType.PLACEMENT -> AttemptKind.PLACEMENT
    TestType.FULL -> AttemptKind.FULL
    TestType.MINI -> AttemptKind.MINI
    TestType.LISTENING -> AttemptKind.LISTENING
    TestType.READING -> AttemptKind.READING
    TestType.UNIT -> AttemptKind.UNIT
    TestType.SPEAKING, TestType.WRITING -> null
}

/** EXAM: real-test rules (timer, audio once, results at the end). PRACTICE: instant feedback. */
enum class SessionMode { EXAM, PRACTICE }

enum class AttemptStatus { IN_PROGRESS, DONE, INTERRUPTED }

enum class MistakeStatus { OPEN, FIXED }

enum class BookmarkType { QUESTION, VOCAB, GRAMMAR, SW_TASK }

/** SM-2 card states (spec 6.4). */
enum class CardState { NEW, LEARNING, REVIEW, RELEARNING }

enum class CardOrigin { SYSTEM, USER }

enum class UnitStatus { LOCKED, OPEN, DONE }

/** Sentence drills of the Listening section (spec 5.7). */
// @Keep: used as a navigation route argument, resolved by class name at runtime (R8).
@Keep
enum class DrillMode { DICTATION, SHADOWING }

enum class PlanTaskType {
    VOCAB, GRAMMAR, PRACTICE, DICTATION, SHADOWING, SPEAKING, WRITING, MINI_TEST, FULL_TEST, MISTAKES,
}
