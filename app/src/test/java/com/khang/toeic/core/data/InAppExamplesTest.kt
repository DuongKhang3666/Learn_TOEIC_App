package com.khang.toeic.core.data

import com.khang.toeic.core.database.dao.StemRow
import org.junit.Assert.assertEquals
import org.junit.Test

class InAppExamplesTest {
    @Test
    fun fillsPart5BlankAndMatchesWholeWordsOnly() {
        val rows = listOf(
            StemRow("The invoice must be ------- by Friday.", listOf("submit", "submitted", "submits", "submitting"), 1),
            StemRow("Please resubmit the form before noon today.", emptyList(), 0),
            StemRow("What will the man do next?", listOf("Submit a report"), 0),
            StemRow("Staff submitted their reports late.", emptyList(), 0),
        )
        assertEquals(
            listOf("Staff submitted their reports late.", "The invoice must be submitted by Friday."),
            InAppExamples.pick("submitted", rows),
        )
        assertEquals(emptyList<String>(), InAppExamples.pick("submit", rows.take(2)))
    }
}
