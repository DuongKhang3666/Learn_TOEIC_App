package com.khang.toeic.feature.roadmap.domain

import java.time.LocalDate

data class StreakInfo(val current: Int, val longest: Int, val activeToday: Boolean)

/**
 * A day counts when the learner finished ≥ 1 plan task or studied ≥ 10 minutes (spec 5.11).
 * Today not being active yet does not break the streak until the day is over.
 */
object Streak {
    const val MIN_STUDY_MS = 10 * 60_000L

    fun compute(activeDays: Set<LocalDate>, today: LocalDate): StreakInfo {
        val activeToday = today in activeDays
        var day = if (activeToday) today else today.minusDays(1)
        var current = 0
        while (day in activeDays) {
            current++
            day = day.minusDays(1)
        }
        var longest = 0
        var run = 0
        var previous: LocalDate? = null
        activeDays.sorted().forEach { d ->
            run = if (previous != null && previous!!.plusDays(1) == d) run + 1 else 1
            longest = maxOf(longest, run)
            previous = d
        }
        return StreakInfo(current, maxOf(longest, current), activeToday)
    }
}
