package com.khang.toeic.core.srs

import com.khang.toeic.core.model.CardState
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToLong
import kotlin.random.Random

/**
 * FSRS-6 (Free Spaced Repetition Scheduler), the algorithm Anki ships since 25.07, with the
 * generic default parameters (21 weights; w20 is the trainable forgetting-curve decay).
 *
 * - Memory state: stability S (days until recall probability falls to 90 %) and difficulty D (1–10).
 * - New cards go through learning steps 1 min → 10 min; a lapse relearns at 10 min.
 * - Same-day reviews use the short-term stability formula (FSRS-6: S^-w19 term).
 * - Intervals target [desiredRetention] and get Anki's fuzz ranges once they reach 2.5 days.
 *
 * Cards scheduled by the old SM-2 scheduler have S = 0: [fromSm2] seeds S from the interval and
 * D from the ease before the first FSRS review.
 */
class FsrsScheduler(
    private val random: Random = Random.Default,
    private val desiredRetention: Double = DESIRED_RETENTION,
) : Scheduler {

    /** The target recall these intervals aim for. */
    val retention: Double get() = desiredRetention

    private val w = DEFAULT_WEIGHTS
    private val decay = -w[20]
    private val factor = 0.9.pow(1 / decay) - 1

    fun retrievability(elapsedDays: Double, stability: Double): Double =
        if (stability <= 0) 0.0 else (1 + factor * elapsedDays / stability).pow(decay)

    /** Interval (days, unfuzzed) at which recall probability drops to [desiredRetention]. */
    fun nextIntervalDays(stability: Double): Double =
        (stability / factor * (desiredRetention.pow(1 / decay) - 1)).coerceIn(1.0, MAX_INTERVAL_DAYS)

    override fun review(card: SrsCard, rating: Rating, now: Long): SrsCard {
        val g = rating.value
        val seeded = fromSm2(card)
        val elapsed = seeded.lastReviewAt?.let { (now - it).coerceAtLeast(0) / DAY_MS.toDouble() } ?: 0.0

        var s: Double
        var d: Double
        if (seeded.state == CardState.NEW || seeded.stability <= 0) {
            s = initStability(g)
            d = initDifficulty(g)
        } else {
            val r = retrievability(elapsed, seeded.stability)
            d = nextDifficulty(seeded.difficulty, g)
            s = when {
                elapsed < 1.0 -> shortTermStability(seeded.stability, g)
                rating == Rating.AGAIN -> forgetStability(seeded.difficulty, seeded.stability, r)
                else -> recallStability(seeded.difficulty, seeded.stability, r, g)
            }
        }
        s = s.coerceIn(MIN_STABILITY, MAX_INTERVAL_DAYS)

        val base = seeded.copy(stability = s, difficulty = d, reps = card.reps + 1, lastReviewAt = now)
        return when (seeded.state) {
            CardState.NEW, CardState.LEARNING -> steps(base.copy(state = CardState.LEARNING), rating, now, LEARNING_STEPS_MIN)
            CardState.RELEARNING -> steps(base, rating, now, RELEARNING_STEPS_MIN)
            CardState.REVIEW -> if (rating == Rating.AGAIN) {
                base.copy(
                    state = CardState.RELEARNING,
                    step = 0,
                    lapses = card.lapses + 1,
                    intervalDays = max(1.0, nextIntervalDays(s)),
                    dueAt = now + RELEARNING_STEPS_MIN[0] * MINUTE_MS,
                )
            } else {
                scheduleReview(base, now)
            }
        }
    }

    override fun preview(card: SrsCard, now: Long): Map<Rating, Long> =
        Rating.entries.associateWith { review(card, it, now).dueAt - now }

    private fun steps(card: SrsCard, rating: Rating, now: Long, steps: List<Int>): SrsCard = when (rating) {
        Rating.AGAIN -> card.copy(step = 0, dueAt = now + steps[0] * MINUTE_MS)
        Rating.HARD -> {
            // Anki: halfway between this step and the next (or 1.5 × the only step).
            val cur = steps[card.step.coerceIn(steps.indices)]
            val next = steps.getOrNull(card.step + 1) ?: (cur * 3 / 2)
            card.copy(dueAt = now + (cur + next) / 2 * MINUTE_MS)
        }
        Rating.GOOD -> {
            val nextStep = card.step + 1
            if (nextStep < steps.size) card.copy(step = nextStep, dueAt = now + steps[nextStep] * MINUTE_MS) else scheduleReview(card, now)
        }
        Rating.EASY -> scheduleReview(card, now)
    }

    private fun scheduleReview(card: SrsCard, now: Long): SrsCard {
        val days = fuzz(nextIntervalDays(card.stability).roundToLong().toDouble().coerceAtLeast(1.0))
        return card.copy(state = CardState.REVIEW, step = 0, intervalDays = days, dueAt = now + (days * DAY_MS).roundToLong())
    }

    private fun initStability(g: Int) = max(w[g - 1], MIN_STABILITY)

    private fun initDifficulty(g: Int, clamp: Boolean = true): Double {
        val d = w[4] - exp(w[5] * (g - 1)) + 1
        return if (clamp) d.coerceIn(1.0, 10.0) else d
    }

    private fun nextDifficulty(d: Double, g: Int): Double {
        val delta = -w[6] * (g - 3)
        val damped = d + delta * (10 - d) / 9
        return (w[7] * initDifficulty(4, clamp = false) + (1 - w[7]) * damped).coerceIn(1.0, 10.0)
    }

    private fun recallStability(d: Double, s: Double, r: Double, g: Int): Double {
        val hard = if (g == 2) w[15] else 1.0
        val easy = if (g == 4) w[16] else 1.0
        return s * (1 + exp(w[8]) * (11 - d) * s.pow(-w[9]) * (exp((1 - r) * w[10]) - 1) * hard * easy)
    }

    private fun forgetStability(d: Double, s: Double, r: Double): Double {
        val longTerm = w[11] * d.pow(-w[12]) * ((s + 1).pow(w[13]) - 1) * exp((1 - r) * w[14])
        return min(longTerm, s / exp(w[17] * w[18]))
    }

    private fun shortTermStability(s: Double, g: Int): Double {
        var inc = exp(w[17] * (g - 3 + w[18])) * s.pow(-w[19])
        if (g >= 3) inc = max(inc, 1.0)
        return s * inc
    }

    /** Anki's fuzz: ±15 % up to 7 days, then ±10 % up to 20 days, then ±5 %. */
    private fun fuzz(days: Double): Double {
        if (days < 2.5) return days
        var delta = 1.0
        for ((start, end, f) in FUZZ_RANGES) delta += f * max(min(days, end) - start, 0.0)
        val lo = max(2.0, (days - delta).roundToLong().toDouble())
        val hi = min(MAX_INTERVAL_DAYS, (days + delta).roundToLong().toDouble())
        return (lo + random.nextDouble() * (hi - lo + 1)).toLong().toDouble().coerceIn(lo, hi)
    }

    companion object {
        /** FSRS-6 default parameters (py-fsrs 6 / Anki 25.07). */
        val DEFAULT_WEIGHTS = doubleArrayOf(
            0.212, 1.2931, 2.3065, 8.2956, 6.4133, 0.8334, 3.0194, 0.001, 1.8722, 0.1666, 0.796,
            1.4835, 0.0614, 0.2629, 1.6483, 0.6014, 1.8729, 0.5425, 0.0912, 0.0658, 0.1542,
        )
        const val DESIRED_RETENTION = 0.9
        const val MAX_INTERVAL_DAYS = 36500.0
        const val MIN_STABILITY = 0.001
        val LEARNING_STEPS_MIN = listOf(1, 10)
        val RELEARNING_STEPS_MIN = listOf(10)
        private val FUZZ_RANGES = listOf(Triple(2.5, 7.0, 0.15), Triple(7.0, 20.0, 0.1), Triple(20.0, Double.MAX_VALUE, 0.05))
        private const val MINUTE_MS = 60_000L
        private const val DAY_MS = 24 * 60 * MINUTE_MS

        /**
         * A card last scheduled by SM-2 has no memory state yet: stability ≈ its interval (SM-2
         * aims at ~90 % recall, the same target), difficulty from the ease (2.5 → 5, 1.3 → 9.8).
         */
        fun fromSm2(card: SrsCard): SrsCard {
            if (card.stability > 0 || card.state == CardState.NEW) return card
            val s = max(card.intervalDays, if (card.state == CardState.REVIEW) 1.0 else 0.5)
            val d = (5 + (Sm2Scheduler.START_EASE - card.ease) * 4).coerceIn(1.0, 10.0)
            return card.copy(stability = s, difficulty = d)
        }
    }
}
