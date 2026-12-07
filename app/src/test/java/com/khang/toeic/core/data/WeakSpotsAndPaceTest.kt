package com.khang.toeic.core.data

import com.khang.toeic.core.database.dao.PaceRow
import com.khang.toeic.core.database.dao.SkillAccuracy
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WeakSpotsAndPaceTest {

    @Test
    fun weakSpots_worstFirst_skipsFewAnswersAndStrongTags() {
        val skills = listOf(
            SkillAccuracy("grammar.tense", 10, 4), // 40 %
            SkillAccuracy("grammar.prep", 3, 0), // too few answers
            SkillAccuracy("vocab.noun", 20, 19), // strong
        )
        val traps = listOf(SkillAccuracy("person_absent", 8, 4)) // 50 %
        val spots = WeakSpots.pick(skills, traps)
        assertEquals(listOf("grammar.tense", "person_absent"), spots.map { it.tag })
        assertTrue(spots[1].matches(skillTag = "x", trapTag = "person_absent"))
    }

    @Test
    fun pace_latestWeekVsEarlier_andTimedLimit() {
        val rows = listOf(
            PaceRow(5, 100, 30_000.0, 10),
            PaceRow(5, 101, 26_000.0, 10),
            PaceRow(5, 102, 18_000.0, 12),
            PaceRow(7, 102, 70_000.0, 2), // too few answers
        )
        val pace = ReadingPace.summarize(rows).associateBy { it.part }
        assertEquals(18, pace.getValue(5).currentSec)
        assertEquals(28, pace.getValue(5).previousSec)
        assertTrue(pace.getValue(5).onPace)
        assertNull(pace.getValue(7).currentSec)
        assertEquals(200_000L, ReadingPace.timeLimitMs(5, 10))
        assertNull(ReadingPace.timeLimitMs(3, 10))
    }
}
