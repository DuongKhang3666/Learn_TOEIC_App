package com.khang.toeic.feature.speakwrite.domain

import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.scoring.ScoreConverter
import kotlin.math.roundToInt

/** Task type of a Speaking (Q1–11) or Writing (Q1–8) question, by its number (spec 5.8 / 5.9). */
enum class SwTaskType(val skill: SwSkill, val maxScore: Int) {
    READ_ALOUD(SwSkill.SPEAKING, 3),
    DESCRIBE_PICTURE(SwSkill.SPEAKING, 3),
    RESPOND_QUESTIONS(SwSkill.SPEAKING, 3),
    RESPOND_INFO(SwSkill.SPEAKING, 3),
    EXPRESS_OPINION(SwSkill.SPEAKING, 5),
    WRITE_SENTENCE(SwSkill.WRITING, 3),
    RESPOND_EMAIL(SwSkill.WRITING, 4),
    OPINION_ESSAY(SwSkill.WRITING, 5),
    ;

    companion object {
        fun of(skill: SwSkill, taskNo: Int): SwTaskType = when (skill) {
            SwSkill.SPEAKING -> when (taskNo) {
                in 1..2 -> READ_ALOUD
                in 3..4 -> DESCRIBE_PICTURE
                in 5..7 -> RESPOND_QUESTIONS
                in 8..10 -> RESPOND_INFO
                else -> EXPRESS_OPINION
            }
            SwSkill.WRITING -> when (taskNo) {
                in 1..5 -> WRITE_SENTENCE
                in 6..7 -> RESPOND_EMAIL
                else -> OPINION_ESSAY
            }
        }
    }
}

/**
 * Self-scoring by rubric checklist: the learner ticks the criteria the answer meets and the
 * suggested score is that share of the task's maximum (they may still pick another level).
 */
object SwRubric {
    /** Number of checklist criteria per task type; the texts live in strings.xml. */
    fun criteriaCount(type: SwTaskType): Int = 4

    fun suggestedScore(type: SwTaskType, checked: Int): Int {
        val n = criteriaCount(type)
        return (checked.coerceIn(0, n) * type.maxScore.toFloat() / n).roundToInt()
    }
}

/**
 * Raw → scaled conversion for Speaking and Writing (spec 6.7). Not official: the UI says
 * "ước tính". Scores are reported in steps of 10 like the real test.
 */
object SwScoreConverter {
    const val SPEAKING_RAW_MAX = 35 // 10 tasks × 3 + Q11 × 5
    const val WRITING_RAW_MAX = 28 // 5 × 3 + 2 × 4 + Q8 × 5
    const val SCALED_MAX = 200

    val SPEAKING_TABLE: List<Pair<Double, Double>> = listOf(
        0 to 0, 10 to 60, 20 to 120, 28 to 160, 32 to 180, 35 to 200,
    ).map { it.first.toDouble() to it.second.toDouble() }

    val WRITING_TABLE: List<Pair<Double, Double>> = listOf(
        0 to 0, 8 to 60, 15 to 110, 21 to 150, 25 to 180, 28 to 200,
    ).map { it.first.toDouble() to it.second.toDouble() }

    fun rawMax(skill: SwSkill): Int = if (skill == SwSkill.SPEAKING) SPEAKING_RAW_MAX else WRITING_RAW_MAX

    fun scaled(skill: SwSkill, raw: Int): Int {
        val table = if (skill == SwSkill.SPEAKING) SPEAKING_TABLE else WRITING_TABLE
        val value = ScoreConverter.interpolate(table, raw.coerceIn(0, rawMax(skill)).toDouble())
        return ((value / 10.0).roundToInt() * 10).coerceIn(0, SCALED_MAX)
    }
}

/** Timing of a task outside the full test. */
object SwTiming {
    /** Writing Q1–5 share 8 minutes in the test; practising one alone gets a fifth of it. */
    fun practiceSeconds(skill: SwSkill, taskNo: Int, responseSec: Int): Int =
        if (skill == SwSkill.WRITING && taskNo <= 5) (responseSec / 5).coerceAtLeast(60) else responseSec

    /**
     * Sections of the Writing test: Q1–5 together, then Q6, Q7 and Q8 each on its own. Every
     * section has the time of its first task (Q1–5 store the shared 8 minutes).
     */
    fun writingSections(taskNos: List<Int>): List<List<Int>> {
        val sentences = taskNos.filter { it <= 5 }
        val rest = taskNos.filter { it > 5 }.map { listOf(it) }
        return (if (sentences.isEmpty()) emptyList() else listOf(sentences)) + rest
    }
}
