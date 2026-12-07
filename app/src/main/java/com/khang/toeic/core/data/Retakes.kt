package com.khang.toeic.core.data

/**
 * Taking the same test again measures memory, not level: only the first finished attempt of each
 * test counts for the score estimate, the forecast and calibration.
 */
object Retakes {
    fun firstAttempts(finished: List<Attempt>): List<Attempt> {
        val seen = HashSet<String>()
        return finished.sortedBy { it.finishedAt ?: it.startedAt }
            .filter { a -> a.testId == null || seen.add(a.testId) }
    }

    fun isRetake(attempt: Attempt, finished: List<Attempt>): Boolean =
        attempt.testId != null && finished.any {
            it.id != attempt.id && it.testId == attempt.testId &&
                (it.finishedAt ?: it.startedAt) < (attempt.finishedAt ?: attempt.startedAt)
        }
}
