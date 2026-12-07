package com.khang.toeic.core.data

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.ZoneOffset

class MistakeScheduleTest {
    private val day = LocalDate.of(2026, 12, 8)

    @Test
    fun intervalsGrowThenStay() {
        assertEquals(listOf(1L, 3L, 7L, 7L), (0..3).map(MistakeSchedule::intervalDays))
    }

    @Test
    fun nextReviewIsStartOfDueDay() {
        val expected = LocalDate.of(2026, 12, 11).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        assertEquals(expected, MistakeSchedule.nextReviewAt(1, day, ZoneOffset.UTC))
    }
}
