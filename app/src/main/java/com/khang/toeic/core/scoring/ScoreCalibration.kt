package com.khang.toeic.core.scoring

import java.time.LocalDate
import kotlin.math.abs
import kotlin.math.roundToInt
import kotlin.math.sqrt

enum class RealScoreSource { OFFICIAL_EXAM, ETS_BOOK, OTHER }

/** A score the learner got outside the app (real exam or an official ETS practice book). */
data class RealScore(
    val date: LocalDate,
    val listening: Int,
    val reading: Int,
    val source: RealScoreSource,
) {
    val total: Int get() = listening + reading

    fun encode() = "$date|$listening|$reading|${source.name}"

    companion object {
        fun decode(line: String): RealScore? = runCatching {
            val p = line.split('|')
            RealScore(
                LocalDate.parse(p[0]),
                p[1].toInt().coerceIn(ScoreConverter.SECTION_MIN, ScoreConverter.SECTION_MAX),
                p[2].toInt().coerceIn(ScoreConverter.SECTION_MIN, ScoreConverter.SECTION_MAX),
                RealScoreSource.entries.firstOrNull { it.name == p.getOrNull(3) } ?: RealScoreSource.OTHER,
            )
        }.getOrNull()
    }
}

/** App estimate (section scores) of a test taken on [date]. */
data class AppSectionScores(val date: LocalDate, val listening: Int?, val reading: Int?)

/** One real score matched with the closest app estimate. */
data class CalibrationPair(val real: RealScore, val app: AppSectionScores)

/** corrected = intercept + slope · appScore, with a ± [margin] error band. */
data class SectionCorrection(val intercept: Double, val slope: Double, val margin: Int, val pairs: Int) {
    fun apply(score: Int): Int = ScoreConverter.roundTo5(intercept + slope * score)
        .coerceIn(ScoreConverter.SECTION_MIN, ScoreConverter.SECTION_MAX)

    /** Mean shift at a typical score, for display ("app thấp hơn thật ~30 điểm"). */
    fun shiftAt(score: Int): Int = apply(score) - score
}

data class Calibration(val listening: SectionCorrection?, val reading: SectionCorrection?, val pairs: List<CalibrationPair>) {
    val active: Boolean get() = listening != null || reading != null

    fun listening(score: Int) = listening?.apply(score) ?: score
    fun reading(score: Int) = reading?.apply(score) ?: score

    /** Corrected total from section scores (a missing section counts as 5, like [TestScore]). */
    fun total(listeningScaled: Int?, readingScaled: Int?, fallback: ScoreEstimate): ScoreEstimate {
        if (!active) return fallback
        val l = listeningScaled?.let(::listening) ?: ScoreConverter.SECTION_MIN
        val r = readingScaled?.let(::reading) ?: ScoreConverter.SECTION_MIN
        val score = l + r
        val margin = (if (listeningScaled != null) listening?.margin ?: halfWidth(fallback) else 0) +
            (if (readingScaled != null) reading?.margin ?: halfWidth(fallback) else 0)
        return ScoreEstimate(score, (score - margin).coerceAtLeast(10), (score + margin).coerceAtMost(990))
    }

    private fun halfWidth(e: ScoreEstimate) = (e.high - e.low) / 4

    companion object {
        val NONE = Calibration(null, null, emptyList())
    }
}

/**
 * Fits the app's estimates to real scores (weakness #4). Each real score is paired with the app
 * test finished closest in time (at most [MAX_GAP_DAYS] away). One pair → a plain shift; two or
 * more → least-squares line with a bounded slope. The margin is the residual RMS (never below
 * [MIN_MARGIN]); with a single pair it stays wide.
 */
object ScoreCalibrator {
    const val MAX_GAP_DAYS = 30L
    const val MIN_MARGIN = 25
    const val SINGLE_PAIR_MARGIN = 50
    private const val MIN_SLOPE = 0.7
    private const val MAX_SLOPE = 1.3
    private const val MIN_SPREAD = 40.0

    fun pair(real: List<RealScore>, app: List<AppSectionScores>): List<CalibrationPair> = real.mapNotNull { r ->
        app.filter { abs(r.date.toEpochDay() - it.date.toEpochDay()) <= MAX_GAP_DAYS }
            .minByOrNull { abs(r.date.toEpochDay() - it.date.toEpochDay()) }
            ?.let { CalibrationPair(r, it) }
    }

    fun calibrate(real: List<RealScore>, app: List<AppSectionScores>): Calibration {
        val pairs = pair(real, app)
        val l = fit(pairs.mapNotNull { p -> p.app.listening?.let { it.toDouble() to p.real.listening.toDouble() } })
        val r = fit(pairs.mapNotNull { p -> p.app.reading?.let { it.toDouble() to p.real.reading.toDouble() } })
        return Calibration(l, r, pairs)
    }

    /** [points] are (app, real). */
    fun fit(points: List<Pair<Double, Double>>): SectionCorrection? {
        if (points.isEmpty()) return null
        val n = points.size
        val mx = points.sumOf { it.first } / n
        val my = points.sumOf { it.second } / n
        if (n == 1) return SectionCorrection(my - mx, 1.0, SINGLE_PAIR_MARGIN, 1)
        val sxx = points.sumOf { (it.first - mx) * (it.first - mx) }
        val sxy = points.sumOf { (it.first - mx) * (it.second - my) }
        // Too little spread in app scores to trust a slope: keep a shift.
        val slope = if (sqrt(sxx / n) < MIN_SPREAD / 2) 1.0 else (sxy / sxx).coerceIn(MIN_SLOPE, MAX_SLOPE)
        val intercept = my - slope * mx
        val rms = sqrt(points.sumOf { val e = it.second - (intercept + slope * it.first); e * e } / n)
        // Few points underestimate the error: widen by sqrt(n / (n - 1)).
        val margin = (rms * sqrt(n / (n - 1.0))).roundToInt().coerceAtLeast(MIN_MARGIN)
        return SectionCorrection(intercept, slope, margin, n)
    }
}
