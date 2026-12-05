package com.khang.toeic.core.data

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.AttemptStatus
import com.khang.toeic.core.model.SessionMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LeastRecentlyTakenTest {

    private fun done(testId: String, finishedAt: Long) = Attempt(
        id = finishedAt, testId = testId, kind = AttemptKind.PLACEMENT, mode = SessionMode.EXAM, partFilter = null,
        questionIds = emptyList(), startedAt = finishedAt - 1, finishedAt = finishedAt, status = AttemptStatus.DONE,
        elapsedMs = 0, currentIndex = 0, interrupted = false, listeningRaw = null, listeningTotal = null,
        readingRaw = null, readingTotal = null, listeningScaled = null, readingScaled = null, estLow = null, estHigh = null,
    )

    private val forms = listOf("placement_1", "placement_2")

    @Test
    fun firstFormWhenNothingTaken() {
        assertEquals("placement_1", leastRecentlyTaken(forms, emptyList()))
    }

    @Test
    fun untakenFormComesBeforeTakenOnes() {
        assertEquals("placement_2", leastRecentlyTaken(forms, listOf(done("placement_1", 10))))
    }

    @Test
    fun formsAlternateOnRetakes() {
        // Newest first: form 1 was retaken most recently, so form 2 is next.
        val history = listOf(done("placement_1", 30), done("placement_2", 20), done("placement_1", 10))
        assertEquals("placement_2", leastRecentlyTaken(forms, history))
        assertEquals("placement_1", leastRecentlyTaken(forms, listOf(done("placement_2", 40)) + history))
    }

    @Test
    fun attemptsOfOtherTestsAreIgnored() {
        assertEquals("placement_2", leastRecentlyTaken(forms, listOf(done("full_test_1", 50), done("placement_1", 10))))
    }

    @Test
    fun noTestsGiveNull() {
        assertNull(leastRecentlyTaken(emptyList(), listOf(done("placement_1", 10))))
    }
}
