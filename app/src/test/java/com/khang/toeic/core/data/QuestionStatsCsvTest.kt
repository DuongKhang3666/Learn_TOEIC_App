package com.khang.toeic.core.data

import com.khang.toeic.core.database.dao.QuestionStatRow
import org.junit.Assert.assertEquals
import org.junit.Test

class QuestionStatsCsvTest {
    @Test
    fun buildsHeaderAndRows() {
        val csv = QuestionStatsCsv.build(
            listOf(QuestionStatRow("f3_p3_01_q1", "f3_p3_01", 3, 3, "paraphrase", 2, 4, 3, false, 12_345, 0, 1, 3, 0)),
        ).lines()
        assertEquals(QuestionStatsCsv.HEADER, csv[0])
        assertEquals("f3_p3_01_q1,f3_p3_01,3,3,paraphrase,C,4,3,0.75,0,12.3,0,1,3,0", csv[1])
    }
}
