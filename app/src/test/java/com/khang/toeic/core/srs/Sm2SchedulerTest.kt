package com.khang.toeic.core.srs

import com.khang.toeic.core.model.CardState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class Sm2SchedulerTest {

    private val now = 1_000_000_000L
    private val minute = 60_000L
    private val day = 24 * 60 * minute
    /** No fuzz: Random that always returns 0.5 → factor 1. */
    private val scheduler = Sm2Scheduler(object : Random() {
        override fun nextBits(bitCount: Int) = 0
        override fun nextDouble() = 0.5
    })

    @Test
    fun newCardWalksLearningStepsThenGraduates() {
        var card = SrsCard()
        card = scheduler.review(card, Rating.GOOD, now)
        assertEquals(CardState.LEARNING, card.state)
        assertEquals(now + 10 * minute, card.dueAt) // step 2 = 10 min
        card = scheduler.review(card, Rating.GOOD, now)
        assertEquals(CardState.REVIEW, card.state)
        assertEquals(1.0, card.intervalDays, 1e-9)
        assertEquals(now + day, card.dueAt)
        assertEquals(2, card.reps)
    }

    @Test
    fun againRestartsLearningAndEasyGraduatesWith4Days() {
        val again = scheduler.review(SrsCard(), Rating.AGAIN, now)
        assertEquals(now + minute, again.dueAt)
        val easy = scheduler.review(SrsCard(), Rating.EASY, now)
        assertEquals(CardState.REVIEW, easy.state)
        assertEquals(4.0, easy.intervalDays, 1e-9)
    }

    @Test
    fun reviewRatingsFollowSpec() {
        val card = SrsCard(state = CardState.REVIEW, ease = 2.5, intervalDays = 10.0)
        val hard = scheduler.review(card, Rating.HARD, now)
        assertEquals(12.0, hard.intervalDays, 1e-9)
        assertEquals(2.35, hard.ease, 1e-9)
        val good = scheduler.review(card, Rating.GOOD, now)
        assertEquals(25.0, good.intervalDays, 1e-9)
        assertTrue(good.isMature)
        val easy = scheduler.review(card, Rating.EASY, now)
        assertEquals(32.5, easy.intervalDays, 1e-9)
        assertEquals(2.65, easy.ease, 1e-9)
    }

    @Test
    fun lapseHalvesIntervalAndRelearns() {
        val card = SrsCard(state = CardState.REVIEW, ease = 1.4, intervalDays = 10.0, lapses = 1)
        val lapsed = scheduler.review(card, Rating.AGAIN, now)
        assertEquals(CardState.RELEARNING, lapsed.state)
        assertEquals(2, lapsed.lapses)
        assertEquals(1.3, lapsed.ease, 1e-9) // clamped
        assertEquals(5.0, lapsed.intervalDays, 1e-9)
        assertEquals(now + 10 * minute, lapsed.dueAt)
        val back = scheduler.review(lapsed, Rating.GOOD, now)
        assertEquals(CardState.REVIEW, back.state)
        assertEquals(now + 5 * day, back.dueAt)
    }

    @Test
    fun fuzzStaysWithinFivePercent() {
        val fuzzy = Sm2Scheduler(Random(42))
        val card = SrsCard(state = CardState.REVIEW, ease = 2.5, intervalDays = 20.0)
        repeat(200) {
            val i = fuzzy.review(card, Rating.GOOD, now).intervalDays
            assertTrue("$i", i in 47.5..52.5)
        }
    }

    @Test
    fun simulatedMonthWithAlwaysGoodBecomesMature() {
        var card = SrsCard()
        var t = now
        var reviews = 0
        while (!card.isMature) {
            card = scheduler.review(card, Rating.GOOD, t)
            t = card.dueAt
            reviews++
        }
        // 1 min, 10 min, 1 d, 2.5 d, 6.25 d, 15.6 d, 39 d → mature after 6 reviews
        assertEquals(6, reviews)
    }

    @Test
    fun previewGivesDelaysPerButton() {
        val p = scheduler.preview(SrsCard(), now)
        assertEquals(minute, p[Rating.AGAIN])
        assertEquals(10 * minute, p[Rating.GOOD])
        assertEquals(4 * day, p[Rating.EASY])
    }
}
