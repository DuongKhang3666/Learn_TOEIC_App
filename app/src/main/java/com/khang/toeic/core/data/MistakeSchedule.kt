package com.khang.toeic.core.data

import java.time.LocalDate
import java.time.ZoneId

/**
 * Spaced review of mistakes: a wrong answer is due again tomorrow; each correct answer on a due
 * day pushes the next review further out (3 days, then 7 days); the [FIXED_AFTER_STREAK]-th
 * correct review marks it fixed.
 */
object MistakeSchedule {
    const val FIXED_AFTER_STREAK = 3
    private val INTERVAL_DAYS = longArrayOf(1, 3, 7)

    fun intervalDays(correctStreak: Int): Long = INTERVAL_DAYS[correctStreak.coerceIn(0, INTERVAL_DAYS.lastIndex)]

    /** Start of the day the question is next due, given its current correct streak. */
    fun nextReviewAt(correctStreak: Int, today: LocalDate, zone: ZoneId): Long =
        today.plusDays(intervalDays(correctStreak)).atStartOfDay(zone).toInstant().toEpochMilli()
}
