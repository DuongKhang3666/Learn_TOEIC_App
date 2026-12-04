package com.khang.toeic.feature.roadmap

import com.khang.toeic.feature.roadmap.domain.Streak
import com.khang.toeic.feature.roadmap.domain.StreakInfo
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate

class StreakTest {
    private val today = LocalDate.of(2026, 12, 4)
    private fun days(vararg ago: Long) = ago.map { today.minusDays(it) }.toSet()

    @Test
    fun countsBackFromToday() = assertEquals(StreakInfo(3, 3, true), Streak.compute(days(0, 1, 2), today))

    @Test
    fun todayNotYetActiveKeepsYesterdaysStreak() = assertEquals(StreakInfo(2, 2, false), Streak.compute(days(1, 2), today))

    @Test
    fun gapBreaksStreakButLongestIsKept() =
        assertEquals(StreakInfo(1, 4, true), Streak.compute(days(0, 5, 6, 7, 8), today))

    @Test
    fun empty() = assertEquals(StreakInfo(0, 0, false), Streak.compute(emptySet(), today))
}
