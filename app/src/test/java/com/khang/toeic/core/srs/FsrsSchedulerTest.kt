package com.khang.toeic.core.srs

import com.khang.toeic.core.model.CardState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class FsrsSchedulerTest {

    private val scheduler = FsrsScheduler(Random(7))
    private val now = 1_800_000_000_000L
    private val day = 86_400_000L

    @Test
    fun newCard_goodStartsLearningSteps() {
        val c = scheduler.review(SrsCard(), Rating.GOOD, now)
        assertEquals(CardState.LEARNING, c.state)
        assertEquals(now + 10 * 60_000L, c.dueAt)
        assertEquals(FsrsScheduler.DEFAULT_WEIGHTS[2], c.stability, 1e-9)
        assertTrue(c.difficulty in 1.0..10.0)
    }

    @Test
    fun newCard_easyGraduatesWithInitialStability() {
        val c = scheduler.review(SrsCard(), Rating.EASY, now)
        assertEquals(CardState.REVIEW, c.state)
        // S0(Easy) = 8.2956 days; fuzz keeps it within ±15 %.
        assertTrue(c.intervalDays in 7.0..10.0)
    }

    @Test
    fun intervalEqualsStabilityAtNinetyPercent() {
        assertEquals(10.0, scheduler.nextIntervalDays(10.0), 1e-6)
        assertEquals(0.9, scheduler.retrievability(10.0, 10.0), 1e-9)
    }

    @Test
    fun reviewGood_growsStability_againRelearns() {
        var c = scheduler.review(SrsCard(), Rating.EASY, now)
        var t = c.dueAt
        val s1 = c.stability
        c = scheduler.review(c, Rating.GOOD, t)
        assertTrue(c.stability > s1)
        assertTrue(c.intervalDays > 8)
        t = c.dueAt
        val lapsed = scheduler.review(c, Rating.AGAIN, t)
        assertEquals(CardState.RELEARNING, lapsed.state)
        assertEquals(1, lapsed.lapses)
        assertTrue(lapsed.stability < c.stability)
        assertEquals(t + 10 * 60_000L, lapsed.dueAt)
        val back = scheduler.review(lapsed, Rating.GOOD, t + 10 * 60_000L)
        assertEquals(CardState.REVIEW, back.state)
    }

    @Test
    fun preview_buttonsAreOrdered() {
        val card = scheduler.review(SrsCard(), Rating.EASY, now)
        val p = scheduler.preview(card, card.dueAt)
        assertTrue(p.getValue(Rating.AGAIN) < p.getValue(Rating.HARD))
        assertTrue(p.getValue(Rating.HARD) <= p.getValue(Rating.GOOD))
        assertTrue(p.getValue(Rating.GOOD) < p.getValue(Rating.EASY))
    }

    @Test
    fun sm2Card_isSeededFromIntervalAndEase() {
        val old = SrsCard(state = CardState.REVIEW, ease = 2.5, intervalDays = 30.0, reps = 6, dueAt = now, lastReviewAt = now - 30 * day)
        val seeded = FsrsScheduler.fromSm2(old)
        assertEquals(30.0, seeded.stability, 0.0)
        assertEquals(5.0, seeded.difficulty, 0.0)
        val next = scheduler.review(old, Rating.GOOD, now)
        assertTrue(next.intervalDays > 30)
    }
}
