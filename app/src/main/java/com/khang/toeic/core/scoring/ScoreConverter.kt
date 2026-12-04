package com.khang.toeic.core.scoring

import kotlin.math.roundToInt

enum class LrSection { LISTENING, READING }

/** A scaled score with the uncertainty range shown as "≈ 485 (440–530)". */
data class ScoreEstimate(val score: Int, val low: Int, val high: Int)

/**
 * Raw → scaled conversion for Listening/Reading (spec 6.1). ETS does not publish an official
 * table, so these anchors are an approximation and the UI must always say "ước tính".
 */
object ScoreConverter {

    const val SECTION_MIN = 5
    const val SECTION_MAX = 495

    /** (percent correct, scaled score) anchors, interpolated linearly. */
    val LISTENING_TABLE: List<Pair<Double, Double>> = listOf(
        0 to 5, 10 to 30, 20 to 85, 30 to 140, 40 to 195, 50 to 250,
        60 to 305, 70 to 365, 80 to 420, 90 to 470, 95 to 495, 100 to 495,
    ).map { it.first.toDouble() to it.second.toDouble() }

    val READING_TABLE: List<Pair<Double, Double>> = listOf(
        0 to 5, 10 to 15, 20 to 60, 30 to 115, 40 to 165, 50 to 215,
        60 to 270, 70 to 325, 80 to 385, 90 to 440, 95 to 475, 100 to 495,
    ).map { it.first.toDouble() to it.second.toDouble() }

    fun scaled(section: LrSection, correct: Int, total: Int): ScoreEstimate {
        require(total > 0) { "total must be > 0" }
        val c = correct.coerceIn(0, total)
        val percent = c * 100.0 / total
        val table = if (section == LrSection.LISTENING) LISTENING_TABLE else READING_TABLE
        val score = clampSection(roundTo5(interpolate(table, percent)))
        val margin = marginFor(total)
        return ScoreEstimate(score, clampSection(score - margin), clampSection(score + margin))
    }

    /** Shorter tests are less reliable: ±30 for ~50 questions, ±50 for ≤25 (spec 6.1). */
    fun marginFor(total: Int): Int = when {
        total >= 100 -> 0
        total >= 50 -> 30
        total > 25 -> 40
        else -> 50
    }

    fun interpolate(points: List<Pair<Double, Double>>, x: Double): Double {
        if (x <= points.first().first) return points.first().second
        if (x >= points.last().first) return points.last().second
        val i = points.indexOfFirst { it.first >= x }
        val (x0, y0) = points[i - 1]
        val (x1, y1) = points[i]
        return y0 + (y1 - y0) * (x - x0) / (x1 - x0)
    }

    fun roundTo5(value: Double): Int = (value / 5.0).roundToInt() * 5

    fun clampSection(value: Int): Int = value.coerceIn(SECTION_MIN, SECTION_MAX)
}
