package com.khang.toeic.core.data

import com.khang.toeic.core.database.dao.PaceRow

/**
 * Exam pace for the Reading Parts: 75 minutes for 100 questions split as Part 5 ≈ 10 min / 30 q,
 * Part 6 ≈ 8 min / 16 q, Part 7 ≈ 54 min / 54 q (spec: thống kê tốc độ).
 */
object ReadingPace {
    val TARGET_SEC = mapOf(5 to 20, 6 to 30, 7 to 60)
    const val WEEKS = 6
    private const val MIN_ANSWERS = 5

    data class PartPace(
        val part: Int,
        val targetSec: Int,
        /** Seconds per question this week (or the latest week with answers), null if none. */
        val currentSec: Int?,
        /** Average of the earlier weeks in the window, for the trend arrow. */
        val previousSec: Int?,
        /** Oldest → newest weekly averages (seconds) for the sparkline. */
        val weekly: List<Int>,
    ) {
        val onPace: Boolean get() = currentSec != null && currentSec <= targetSec
    }

    fun summarize(rows: List<PaceRow>): List<PartPace> = TARGET_SEC.map { (part, target) ->
        val weeks = rows.filter { it.part == part && it.answered >= MIN_ANSWERS }.sortedBy { it.week }
        val secs = weeks.map { Math.round(it.avgMs / 1000).toInt() }
        PartPace(
            part = part,
            targetSec = target,
            currentSec = secs.lastOrNull(),
            previousSec = secs.dropLast(1).takeIf { it.isNotEmpty() }?.average()?.let { Math.round(it).toInt() },
            weekly = secs,
        )
    }

    /** Countdown for timed practice of [questionCount] questions of a Reading Part, else null. */
    fun timeLimitMs(part: Int, questionCount: Int): Long? = TARGET_SEC[part]?.let { it * 1000L * questionCount }
}
