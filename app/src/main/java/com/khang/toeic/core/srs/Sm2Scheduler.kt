package com.khang.toeic.core.srs

import com.khang.toeic.core.model.CardState
import kotlin.math.max
import kotlin.math.roundToLong
import kotlin.random.Random

/** Answer buttons (values match `vocab_review_log.rating`). */
enum class Rating(val value: Int) { AGAIN(1), HARD(2), GOOD(3), EASY(4) }

/** Scheduling state of one card, independent of Room. */
data class SrsCard(
    val state: CardState = CardState.NEW,
    val ease: Double = Sm2Scheduler.START_EASE,
    val intervalDays: Double = 0.0,
    /** Index into the learning steps while LEARNING / RELEARNING. */
    val step: Int = 0,
    val reps: Int = 0,
    val lapses: Int = 0,
    val dueAt: Long = 0,
    val lastReviewAt: Long? = null,
    /** FSRS memory state (0 = not yet known, e.g. a card last scheduled by SM-2). */
    val stability: Double = 0.0,
    val difficulty: Double = 0.0,
) {
    /** Spec 6.4: a word is "known" once its interval reaches 21 days. */
    val isMature: Boolean get() = intervalDays >= Sm2Scheduler.MATURE_DAYS
}

/** A spaced-repetition algorithm. */
interface Scheduler {
    fun review(card: SrsCard, rating: Rating, now: Long): SrsCard

    /** What each button would do, for labels like "10 ph" / "4 ngày". */
    fun preview(card: SrsCard, now: Long): Map<Rating, Long>
}

/**
 * SM-2, Anki flavour (spec 6.4). Replaced by [FsrsScheduler]; kept for its ease constant and tests.
 *
 * - Learning steps 1 min → 10 min; Good after the last step graduates with 1 day, Easy with 4 days.
 * - Review: Again → RELEARNING (10 min), lapses+1, ease −0.2, interval × 0.5 (≥ 1 day);
 *   Hard → × 1.2, ease −0.15; Good → × ease; Easy → × ease × 1.3, ease +0.15. Ease ≥ 1.3.
 * - ±5 % fuzz on intervals ≥ 3 days.
 */
class Sm2Scheduler(private val random: Random = Random.Default) : Scheduler {

    override fun review(card: SrsCard, rating: Rating, now: Long): SrsCard {
        val next = when (card.state) {
            CardState.NEW, CardState.LEARNING -> learning(card, rating, now, LEARNING_STEPS_MIN)
            CardState.RELEARNING -> relearning(card, rating, now)
            CardState.REVIEW -> reviewing(card, rating, now)
        }
        return next.copy(reps = card.reps + 1, lastReviewAt = now)
    }

    override fun preview(card: SrsCard, now: Long): Map<Rating, Long> =
        Rating.entries.associateWith { review(card, it, now).dueAt - now }

    private fun learning(card: SrsCard, rating: Rating, now: Long, steps: List<Int>): SrsCard {
        val learningCard = card.copy(state = CardState.LEARNING)
        return when (rating) {
            Rating.AGAIN -> learningCard.copy(step = 0, dueAt = now + minutes(steps[0]))
            Rating.HARD -> learningCard.copy(dueAt = now + minutes(steps[card.step.coerceIn(steps.indices)]))
            Rating.GOOD -> {
                val nextStep = card.step + 1
                if (nextStep < steps.size) {
                    learningCard.copy(step = nextStep, dueAt = now + minutes(steps[nextStep]))
                } else {
                    graduate(card, GRADUATING_DAYS, now)
                }
            }
            Rating.EASY -> graduate(card, EASY_DAYS, now)
        }
    }

    private fun graduate(card: SrsCard, days: Double, now: Long) =
        card.copy(state = CardState.REVIEW, step = 0, intervalDays = days, dueAt = now + days(days))

    private fun relearning(card: SrsCard, rating: Rating, now: Long): SrsCard = when (rating) {
        Rating.AGAIN -> card.copy(step = 0, dueAt = now + minutes(RELEARNING_STEP_MIN))
        // The interval was already shortened when the card lapsed.
        Rating.HARD, Rating.GOOD -> card.copy(state = CardState.REVIEW, step = 0, dueAt = now + days(card.intervalDays))
        Rating.EASY -> {
            val interval = card.intervalDays + 1
            card.copy(state = CardState.REVIEW, step = 0, intervalDays = interval, dueAt = now + days(interval))
        }
    }

    private fun reviewing(card: SrsCard, rating: Rating, now: Long): SrsCard {
        val interval = max(card.intervalDays, 1.0)
        return when (rating) {
            Rating.AGAIN -> card.copy(
                state = CardState.RELEARNING,
                step = 0,
                lapses = card.lapses + 1,
                ease = clampEase(card.ease - 0.2),
                intervalDays = max(1.0, interval * 0.5),
                dueAt = now + minutes(RELEARNING_STEP_MIN),
            )
            Rating.HARD -> scheduled(card, fuzz(interval * 1.2), clampEase(card.ease - 0.15), now)
            Rating.GOOD -> scheduled(card, fuzz(max(interval * card.ease, interval + 1)), card.ease, now)
            Rating.EASY -> scheduled(
                card,
                fuzz(max(interval * card.ease * 1.3, interval + 2)),
                clampEase(card.ease + 0.15),
                now,
            )
        }
    }

    private fun scheduled(card: SrsCard, interval: Double, ease: Double, now: Long) =
        card.copy(intervalDays = interval, ease = ease, dueAt = now + days(interval))

    private fun fuzz(days: Double): Double =
        if (days < 3) days else days * (1 + (random.nextDouble() * 2 - 1) * FUZZ)

    private fun clampEase(ease: Double) = max(MIN_EASE, ease)

    companion object {
        const val START_EASE = 2.5
        const val MIN_EASE = 1.3
        const val MATURE_DAYS = 21.0
        const val GRADUATING_DAYS = 1.0
        const val EASY_DAYS = 4.0
        const val RELEARNING_STEP_MIN = 10
        const val FUZZ = 0.05
        val LEARNING_STEPS_MIN = listOf(1, 10)

        private const val MINUTE_MS = 60_000L
        private const val DAY_MS = 24 * 60 * MINUTE_MS

        fun minutes(m: Int): Long = m * MINUTE_MS
        fun days(d: Double): Long = (d * DAY_MS).roundToLong()
    }
}
