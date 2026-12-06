package com.khang.toeic.core.scoring

import com.khang.toeic.feature.settings.RealScoreInput
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ScoreCalibratorTest {

    private val d0 = LocalDate.of(2026, 6, 1)
    private fun real(days: Long, l: Int, r: Int) = RealScore(d0.plusDays(days), l, r, RealScoreSource.OFFICIAL_EXAM)
    private fun app(days: Long, l: Int?, r: Int?) = AppSectionScores(d0.plusDays(days), l, r)

    @Test
    fun noRealScores_noCalibration() {
        val cal = ScoreCalibrator.calibrate(emptyList(), listOf(app(0, 300, 300)))
        assertFalse(cal.active)
        assertEquals(ScoreEstimate(600, 550, 650), cal.total(300, 300, ScoreEstimate(600, 550, 650)))
    }

    @Test
    fun pairsWithClosestTestWithin30Days() {
        val pairs = ScoreCalibrator.pair(
            listOf(real(10, 350, 300), real(100, 400, 400)),
            listOf(app(0, 300, 280), app(14, 320, 290), app(60, 330, 300)),
        )
        assertEquals(1, pairs.size)
        assertEquals(d0.plusDays(14), pairs.single().app.date)
    }

    @Test
    fun singlePair_isPlainShiftWithWideMargin() {
        val cal = ScoreCalibrator.calibrate(listOf(real(3, 350, 300)), listOf(app(0, 300, 320)))
        assertEquals(350, cal.listening(300))
        assertEquals(400, cal.listening(350))
        assertEquals(280, cal.reading(300))
        assertEquals(ScoreCalibrator.SINGLE_PAIR_MARGIN, cal.listening!!.margin)
        assertEquals(ScoreEstimate(650, 550, 750), cal.total(300, 320, ScoreEstimate(620, 560, 680)))
    }

    @Test
    fun severalPairs_fitLine() {
        // real = 1.2 · app − 40 exactly
        val c = ScoreCalibrator.fit(listOf(200.0 to 200.0, 300.0 to 320.0, 400.0 to 440.0))!!
        assertEquals(1.2, c.slope, 1e-9)
        assertEquals(-40.0, c.intercept, 1e-9)
        assertEquals(ScoreCalibrator.MIN_MARGIN, c.margin)
        assertEquals(3, c.pairs)
    }

    @Test
    fun slopeIsBounded_andMarginReflectsResiduals() {
        val c = ScoreCalibrator.fit(listOf(200.0 to 100.0, 400.0 to 495.0))!!
        assertEquals(1.3, c.slope, 1e-9)
        assertTrue(c.margin > ScoreCalibrator.MIN_MARGIN)
    }

    @Test
    fun narrowSpread_keepsSlopeOne() {
        val c = ScoreCalibrator.fit(listOf(300.0 to 340.0, 310.0 to 360.0))!!
        assertEquals(1.0, c.slope, 1e-9)
        assertEquals(45.0, c.intercept, 1e-9)
    }

    @Test
    fun correctedScoresStayInRange() {
        val c = SectionCorrection(100.0, 1.0, 30, 2)
        assertEquals(495, c.apply(480))
    }

    @Test
    fun missingSectionUsesOnlyKnownMargin() {
        val cal = ScoreCalibrator.calibrate(listOf(real(0, 300, 300)), listOf(app(0, 250, null)))
        assertNull(cal.reading)
        assertEquals(ScoreEstimate(305, 255, 355), cal.total(250, null, ScoreEstimate(255, 200, 300)))
    }

    @Test
    fun realScore_encodeDecodeRoundTrip() {
        val s = RealScore(d0, 385, 330, RealScoreSource.ETS_BOOK)
        assertEquals(s, RealScore.decode(s.encode()))
        assertNull(RealScore.decode("garbage"))
        assertEquals(RealScoreSource.OTHER, RealScore.decode("2026-01-01|100|100|X")!!.source)
    }

    @Test
    fun input_validation() {
        assertTrue(RealScoreInput.parse("2026-06-01", "385", "330", d0).valid)
        assertNull(RealScoreInput.parse("2026-06-02", "385", "330", d0).date) // future
        assertNull(RealScoreInput.parse("2026-06-01", "387", "330", d0).listening) // not a multiple of 5
        assertNull(RealScoreInput.parse("2026-06-01", "385", "500", d0).reading)
    }
}
