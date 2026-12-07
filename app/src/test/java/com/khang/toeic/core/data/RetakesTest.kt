package com.khang.toeic.core.data

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.AttemptStatus
import com.khang.toeic.core.model.SessionMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RetakesTest {
    private fun attempt(id: Long, testId: String?, finishedAt: Long) = Attempt(
        id = id, testId = testId, kind = AttemptKind.FULL, mode = SessionMode.EXAM, partFilter = null,
        questionIds = emptyList(), startedAt = finishedAt - 1, finishedAt = finishedAt, status = AttemptStatus.DONE,
        elapsedMs = 0, currentIndex = 0, interrupted = false, listeningRaw = null, listeningTotal = null,
        readingRaw = null, readingTotal = null, listeningScaled = null, readingScaled = null, estLow = null, estHigh = null,
    )

    @Test
    fun onlyFirstAttemptPerTestCounts() {
        val first = attempt(1, "full_1", 100)
        val retake = attempt(3, "full_1", 300)
        val other = attempt(2, "full_2", 200)
        val list = listOf(retake, other, first)
        assertEquals(listOf(1L, 2L), Retakes.firstAttempts(list).map { it.id })
        assertTrue(Retakes.isRetake(retake, list))
        assertFalse(Retakes.isRetake(first, list))
    }
}
