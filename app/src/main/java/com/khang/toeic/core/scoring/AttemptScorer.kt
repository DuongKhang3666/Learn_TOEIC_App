package com.khang.toeic.core.scoring

import com.khang.toeic.core.model.QuestionGroup

data class PartStat(val part: Int, val correct: Int, val total: Int) {
    val accuracy: Double get() = if (total == 0) 0.0 else correct.toDouble() / total
}

data class SectionResult(
    val correct: Int,
    val total: Int,
    val estimate: ScoreEstimate,
)

/** Everything shown on the result screen for one L&R attempt. */
data class TestScore(
    val listening: SectionResult?,
    val reading: SectionResult?,
    val parts: List<PartStat>,
    /**
     * Parts that need extra practice (spec 6.2 step 5): noticeably weaker than the attempt's
     * average, or simply low on their own (so a one-Part practice can still be weak).
     */
    val weakParts: List<Int>,
) {
    /** Total range; a missing section counts as its minimum so the total stays comparable. */
    val total: ScoreEstimate?
        get() {
            if (listening == null && reading == null) return null
            val l = listening?.estimate ?: ScoreEstimate(5, 5, 5)
            val r = reading?.estimate ?: ScoreEstimate(5, 5, 5)
            return ScoreEstimate(l.score + r.score, l.low + r.low, l.high + r.high)
        }

    val isFullLr: Boolean get() = listening != null && reading != null
}

enum class ScoringMethod {
    /** Placement test: Rasch ability estimate weighted by item difficulty. */
    IRT,

    /** Mini/full/section tests: proportion correct through the conversion table. */
    TABLE,
}

/** Scores a finished L&R attempt from its question groups and the chosen answers. */
object AttemptScorer {

    fun score(
        groups: List<QuestionGroup>,
        answers: Map<String, Int?>,
        method: ScoringMethod,
    ): TestScore {
        val items = groups.flatMap { g -> g.questions.map { q -> Triple(g.part, q, answers[q.id] == q.answer) } }

        fun section(listening: Boolean): SectionResult? {
            val sectionItems = items.filter { (part, _, _) -> (part <= 4) == listening }
            if (sectionItems.isEmpty()) return null
            val correct = sectionItems.count { it.third }
            val estimate = when (method) {
                ScoringMethod.IRT -> PlacementEstimator.estimateSection(
                    sectionItems.map { (_, q, ok) -> ItemResponse(q.difficulty, ok) },
                )!!
                ScoringMethod.TABLE -> ScoreConverter.scaled(
                    if (listening) LrSection.LISTENING else LrSection.READING,
                    correct,
                    sectionItems.size,
                )
            }
            return SectionResult(correct, sectionItems.size, estimate)
        }

        val parts = items.groupBy { it.first }.toSortedMap().map { (part, list) ->
            PartStat(part, list.count { it.third }, list.size)
        }
        val overall = if (items.isEmpty()) 0.0 else items.count { it.third }.toDouble() / items.size
        val weak = parts.filter {
            it.total >= MIN_ITEMS_FOR_WEAKNESS && (it.accuracy < overall - WEAKNESS_GAP || it.accuracy < WEAK_ACCURACY)
        }.map { it.part }

        return TestScore(section(listening = true), section(listening = false), parts, weak)
    }

    private const val WEAKNESS_GAP = 0.15
    private const val MIN_ITEMS_FOR_WEAKNESS = 2

    /** Below this accuracy a Part is weak whatever the others look like. */
    private const val WEAK_ACCURACY = 0.6
}
