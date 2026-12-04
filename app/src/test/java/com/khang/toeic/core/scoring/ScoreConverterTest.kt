package com.khang.toeic.core.scoring

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ScoreConverterTest {

    @Test
    fun anchorsMatchTable() {
        assertEquals(5, ScoreConverter.scaled(LrSection.LISTENING, 0, 100).score)
        assertEquals(250, ScoreConverter.scaled(LrSection.LISTENING, 50, 100).score)
        assertEquals(495, ScoreConverter.scaled(LrSection.LISTENING, 100, 100).score)
        assertEquals(495, ScoreConverter.scaled(LrSection.LISTENING, 96, 100).score)
        assertEquals(215, ScoreConverter.scaled(LrSection.READING, 50, 100).score)
        assertEquals(495, ScoreConverter.scaled(LrSection.READING, 100, 100).score)
    }

    @Test
    fun scoresAreMonotonicMultiplesOfFive() {
        for (section in LrSection.entries) {
            var previous = 0
            for (correct in 0..100) {
                val score = ScoreConverter.scaled(section, correct, 100).score
                assertTrue(score >= previous)
                assertEquals(0, score % 5)
                previous = score
            }
        }
    }

    @Test
    fun shortTestsHaveWiderRangeClampedToSection() {
        val full = ScoreConverter.scaled(LrSection.READING, 60, 100)
        assertEquals(full.score, full.low)
        assertEquals(full.score, full.high)

        val short = ScoreConverter.scaled(LrSection.LISTENING, 10, 20)
        assertEquals(short.score - 50, short.low)
        assertEquals(short.score + 50, short.high)

        val top = ScoreConverter.scaled(LrSection.LISTENING, 20, 20)
        assertEquals(495, top.high)
        val bottom = ScoreConverter.scaled(LrSection.LISTENING, 0, 20)
        assertEquals(5, bottom.low)
    }

    @Test
    fun levelsCoverWholeRange() {
        assertEquals(ScoreLevel.L0, ScoreLevel.forTotal(10))
        assertEquals(ScoreLevel.L0, ScoreLevel.forTotal(250))
        assertEquals(ScoreLevel.L1, ScoreLevel.forTotal(255))
        assertEquals(ScoreLevel.L2, ScoreLevel.forTotal(600))
        assertEquals(ScoreLevel.L3, ScoreLevel.forTotal(605))
        assertEquals(ScoreLevel.L4, ScoreLevel.forTotal(900))
        assertEquals(ScoreLevel.L5, ScoreLevel.forTotal(990))
        assertEquals(ScoreLevel.L0, ScoreLevel.forTotal(0))
    }
}
