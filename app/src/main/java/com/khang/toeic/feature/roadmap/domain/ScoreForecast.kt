package com.khang.toeic.feature.roadmap.domain

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.scoring.LrSection
import com.khang.toeic.core.scoring.ScoreConverter
import com.khang.toeic.core.scoring.ScoreEstimate
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.math.ceil
import kotlin.math.pow
import kotlin.math.roundToInt

/** A finished attempt with an L&R total. */
data class ScoredResult(val kind: AttemptKind, val date: LocalDate, val total: ScoreEstimate)

/** Answers per Part over a period. */
data class PartAccuracy(val part: Int, val answered: Int, val correct: Int) {
    val ratio: Double get() = if (answered == 0) 0.0 else correct.toDouble() / answered
}

/**
 * "Current" estimated score (spec 6.3): weighted average of the latest full/mini test (1.0, −10 % per
 * week of age), the latest placement (0.6) and recent practice accuracy converted per section (0.3).
 */
object CurrentScore {
    private const val TEST_WEIGHT = 1.0
    private const val WEEKLY_DECAY = 0.9
    private const val PLACEMENT_WEIGHT = 0.6
    private const val PRACTICE_WEIGHT = 0.3
    private const val MIN_SECTION_ANSWERS = 10
    private const val PRACTICE_MARGIN = 60

    fun estimate(results: List<ScoredResult>, practice: List<PartAccuracy>, today: LocalDate): ScoreEstimate? {
        val terms = mutableListOf<Pair<Double, ScoreEstimate>>()
        results.filter { it.kind == AttemptKind.FULL || it.kind == AttemptKind.MINI }.maxByOrNull { it.date }?.let {
            val weeks = ChronoUnit.DAYS.between(it.date, today).coerceAtLeast(0) / 7.0
            terms += TEST_WEIGHT * WEEKLY_DECAY.pow(weeks) to it.total
        }
        results.filter { it.kind == AttemptKind.PLACEMENT }.maxByOrNull { it.date }?.let { terms += PLACEMENT_WEIGHT to it.total }
        if (terms.isEmpty()) return null // spec: only once there is a placement or a test
        practiceScore(practice)?.let { terms += PRACTICE_WEIGHT to it }
        val sum = terms.sumOf { it.first }
        fun avg(f: (ScoreEstimate) -> Int) = (terms.sumOf { it.first * f(it.second) } / sum)
        return ScoreEstimate(
            score = ScoreConverter.roundTo5(avg { it.score }),
            low = ScoreConverter.roundTo5(avg { it.low }),
            high = ScoreConverter.roundTo5(avg { it.high }),
        )
    }

    /** Practice accuracy as a total score, when both sections have enough answers. */
    fun practiceScore(practice: List<PartAccuracy>): ScoreEstimate? {
        val listening = practice.filter { it.part <= 4 }
        val reading = practice.filter { it.part >= 5 }
        val lAnswered = listening.sumOf { it.answered }
        val rAnswered = reading.sumOf { it.answered }
        if (lAnswered < MIN_SECTION_ANSWERS || rAnswered < MIN_SECTION_ANSWERS) return null
        val l = ScoreConverter.scaled(LrSection.LISTENING, listening.sumOf { it.correct }, lAnswered).score
        val r = ScoreConverter.scaled(LrSection.READING, reading.sumOf { it.correct }, rAnswered).score
        val total = l + r
        return ScoreEstimate(total, (total - PRACTICE_MARGIN).coerceAtLeast(10), (total + PRACTICE_MARGIN).coerceAtMost(990))
    }
}

sealed interface Forecast {
    data object Reached : Forecast
    data object NotEnoughData : Forecast
    data object NoProgress : Forecast
    data class On(val date: LocalDate, val pointsPerWeek: Int) : Forecast
}

/** Linear trend of scored results over the last [WINDOW_DAYS] → day the target is reached. */
object ScoreTrend {
    const val WINDOW_DAYS = 120L
    private const val MIN_SPAN_DAYS = 7
    private const val MIN_SLOPE_PER_DAY = 0.05

    fun forecast(results: List<ScoredResult>, current: Int?, target: Int, today: LocalDate): Forecast {
        if (current != null && current >= target) return Forecast.Reached
        val points = results.filter { ChronoUnit.DAYS.between(it.date, today) <= WINDOW_DAYS }
            .map { ChronoUnit.DAYS.between(today, it.date).toDouble() to it.total.score.toDouble() }
        if (points.size < 2 || points.maxOf { it.first } - points.minOf { it.first } < MIN_SPAN_DAYS) return Forecast.NotEnoughData
        val mx = points.sumOf { it.first } / points.size
        val my = points.sumOf { it.second } / points.size
        val slope = points.sumOf { (it.first - mx) * (it.second - my) } / points.sumOf { (it.first - mx).pow(2) }
        if (slope < MIN_SLOPE_PER_DAY) return Forecast.NoProgress
        val from = current?.toDouble() ?: (my + slope * (0 - mx))
        val days = ceil((target - from) / slope).toLong().coerceAtLeast(1)
        return Forecast.On(today.plusDays(days), (slope * 7).roundToInt())
    }
}
