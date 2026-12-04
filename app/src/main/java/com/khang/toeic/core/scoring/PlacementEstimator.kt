package com.khang.toeic.core.scoring

import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.ln
import kotlin.math.sqrt

/** One answered item: its difficulty (1–5) and whether it was right. */
data class ItemResponse(val difficulty: Int, val correct: Boolean)

data class AbilityEstimate(val theta: Double, val standardError: Double)

/**
 * One-parameter IRT (Rasch) model used to estimate ability from the placement test (spec 6.2).
 * Item difficulty b = difficulty - 3, so 1 → -2.0 … 5 → +2.0.
 */
object RaschModel {

    const val THETA_MIN = -4.0
    const val THETA_MAX = 4.0

    fun itemDifficulty(difficulty: Int): Double = (difficulty.coerceIn(1, 5) - 3).toDouble()

    fun probability(theta: Double, b: Double): Double = 1.0 / (1.0 + exp(-(theta - b)))

    /**
     * Maximum-likelihood estimate via Newton–Raphson. When every answer is right (or every
     * answer is wrong) the MLE is infinite, so a MAP estimate with a N(0, 1) prior is used.
     */
    fun estimate(responses: List<ItemResponse>): AbilityEstimate {
        require(responses.isNotEmpty()) { "responses must not be empty" }
        val correctCount = responses.count { it.correct }
        val useMap = correctCount == 0 || correctCount == responses.size
        val bs = responses.map { itemDifficulty(it.difficulty) }

        // Start from the logit of the proportion correct, shifted by mean difficulty.
        val p = ((correctCount + 0.5) / (responses.size + 1.0))
        var theta = (ln(p / (1 - p)) + bs.average()).coerceIn(THETA_MIN, THETA_MAX)

        repeat(MAX_ITERATIONS) {
            var gradient = 0.0
            var information = 0.0
            responses.forEachIndexed { i, r ->
                val prob = probability(theta, bs[i])
                gradient += (if (r.correct) 1.0 else 0.0) - prob
                information += prob * (1 - prob)
            }
            if (useMap) {
                gradient -= theta / PRIOR_VARIANCE
                information += 1.0 / PRIOR_VARIANCE
            }
            val step = gradient / information
            theta = (theta + step).coerceIn(THETA_MIN, THETA_MAX)
            if (abs(step) < TOLERANCE) return@repeat
        }

        var information = responses.indices.sumOf { i ->
            val prob = probability(theta, bs[i])
            prob * (1 - prob)
        }
        if (useMap) information += 1.0 / PRIOR_VARIANCE
        return AbilityEstimate(theta, 1.0 / sqrt(information))
    }

    private const val MAX_ITERATIONS = 50
    private const val TOLERANCE = 1e-6
    private const val PRIOR_VARIANCE = 1.0
}

/** Turns a Rasch ability into a scaled section score with a range (spec 6.2). */
object PlacementEstimator {

    /** θ → scaled score anchors, the same for Listening and Reading for now. */
    val THETA_TABLE: List<Pair<Double, Double>> = listOf(
        -3.0 to 5.0, -2.0 to 60.0, -1.0 to 160.0, 0.0 to 275.0,
        1.0 to 380.0, 2.0 to 455.0, 3.0 to 495.0,
    )

    fun estimateSection(responses: List<ItemResponse>): ScoreEstimate? {
        if (responses.isEmpty()) return null
        val ability = RaschModel.estimate(responses)
        val score = thetaToScore(ability.theta)
        val low = thetaToScore(ability.theta - ability.standardError)
        val high = thetaToScore(ability.theta + ability.standardError)
        return ScoreEstimate(score, minOf(low, score), maxOf(high, score))
    }

    fun thetaToScore(theta: Double): Int = ScoreConverter.clampSection(
        ScoreConverter.roundTo5(ScoreConverter.interpolate(THETA_TABLE, theta)),
    )
}
