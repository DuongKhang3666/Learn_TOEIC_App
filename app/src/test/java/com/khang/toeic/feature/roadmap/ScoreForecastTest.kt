package com.khang.toeic.feature.roadmap

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.scoring.ScoreEstimate
import com.khang.toeic.feature.roadmap.domain.CurrentScore
import com.khang.toeic.feature.roadmap.domain.Forecast
import com.khang.toeic.feature.roadmap.domain.PartAccuracy
import com.khang.toeic.feature.roadmap.domain.ScoreTrend
import com.khang.toeic.feature.roadmap.domain.ScoredResult
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class ScoreForecastTest {
    private val today = LocalDate.of(2026, 12, 4)
    private fun est(s: Int) = ScoreEstimate(s, s - 50, s + 50)
    private fun result(kind: AttemptKind, daysAgo: Long, score: Int) = ScoredResult(kind, today.minusDays(daysAgo), est(score))

    @Test
    fun noPlacementOrTestMeansNoEstimate() {
        val practice = listOf(PartAccuracy(1, 20, 15), PartAccuracy(5, 20, 15))
        assertNull(CurrentScore.estimate(emptyList(), practice, today))
    }

    @Test
    fun placementOnlyIsItsOwnScore() {
        assertEquals(500, CurrentScore.estimate(listOf(result(AttemptKind.PLACEMENT, 3, 500)), emptyList(), today)?.score)
    }

    @Test
    fun freshTestWeighsMoreThanPlacement() {
        // (1.0 × 700 + 0.6 × 500) / 1.6 = 625
        val score = CurrentScore.estimate(
            listOf(result(AttemptKind.PLACEMENT, 30, 500), result(AttemptKind.MINI, 0, 700)),
            emptyList(),
            today,
        )?.score
        assertEquals(625, score)
    }

    @Test
    fun olderTestDecays() {
        val fresh = CurrentScore.estimate(listOf(result(AttemptKind.PLACEMENT, 30, 500), result(AttemptKind.MINI, 0, 700)), emptyList(), today)!!
        val old = CurrentScore.estimate(listOf(result(AttemptKind.PLACEMENT, 30, 500), result(AttemptKind.MINI, 70, 700)), emptyList(), today)!!
        assertTrue(old.score < fresh.score)
    }

    @Test
    fun practiceNeedsBothSections() {
        assertNull(CurrentScore.practiceScore(listOf(PartAccuracy(1, 50, 40))))
        assertTrue(CurrentScore.practiceScore(listOf(PartAccuracy(1, 10, 8), PartAccuracy(5, 10, 8))) != null)
    }

    @Test
    fun forecastStates() {
        assertEquals(Forecast.Reached, ScoreTrend.forecast(emptyList(), 700, 650, today))
        assertEquals(Forecast.NotEnoughData, ScoreTrend.forecast(listOf(result(AttemptKind.MINI, 0, 500)), 500, 650, today))
        val flat = listOf(result(AttemptKind.PLACEMENT, 30, 500), result(AttemptKind.MINI, 0, 495))
        assertEquals(Forecast.NoProgress, ScoreTrend.forecast(flat, 495, 650, today))
    }

    @Test
    fun linearTrendGivesDate() {
        // +70 points over 28 days = 2.5/day → 100 points to go = 40 days.
        val results = listOf(result(AttemptKind.PLACEMENT, 28, 480), result(AttemptKind.MINI, 0, 550))
        val f = ScoreTrend.forecast(results, 550, 650, today) as Forecast.On
        assertEquals(today.plusDays(40), f.date)
        assertEquals(18, f.pointsPerWeek)
    }
}
