package com.khang.toeic.feature.roadmap

import com.khang.toeic.core.model.RoadmapUnit
import com.khang.toeic.core.model.UnitStatus
import com.khang.toeic.feature.roadmap.domain.RoadmapLogic
import com.khang.toeic.feature.roadmap.domain.UnitResult
import org.junit.Assert.assertEquals
import org.junit.Test

class RoadmapLogicTest {

    private fun unit(id: String, level: Int, order: Int, test: String? = null) =
        RoadmapUnit(id = id, level = level, order = order, title = id, description = "", unitTestId = test)

    private val units = listOf(
        unit("a", 0, 1),
        unit("b", 1, 1, test = "b_test"),
        unit("c", 1, 2),
        unit("d", 2, 1),
    )

    private fun statuses(results: List<UnitResult> = emptyList(), opened: Set<String> = emptySet(), level: Int = 1) =
        RoadmapLogic.states(units, opened, results, level).associate { it.unit.id to it.status }

    @Test
    fun lowerLevelsAndFirstUnitOfCurrentLevelAreOpen() {
        assertEquals(
            mapOf("a" to UnitStatus.OPEN, "b" to UnitStatus.OPEN, "c" to UnitStatus.LOCKED, "d" to UnitStatus.LOCKED),
            statuses(),
        )
    }

    @Test
    fun passingTheUnitTestOpensTheNextUnit() {
        val s = statuses(listOf(UnitResult("b_test", 7, 10)))
        assertEquals(UnitStatus.DONE, s["b"])
        assertEquals(UnitStatus.OPEN, s["c"])
        assertEquals(UnitStatus.LOCKED, s["d"])
    }

    @Test
    fun belowPassMarkStaysOpenAndBestAttemptCounts() {
        assertEquals(UnitStatus.OPEN, statuses(listOf(UnitResult("b_test", 6, 10)))["b"])
        val states = RoadmapLogic.states(units, emptySet(), listOf(UnitResult("b_test", 3, 10), UnitResult("b", 9, 10)), 1)
        assertEquals(90, states.first { it.unit.id == "b" }.bestPercent)
    }

    @Test
    fun manualUnlockAndLevelProgress() {
        val states = RoadmapLogic.states(units, setOf("d"), listOf(UnitResult("a", 4, 4)), 1)
        assertEquals(UnitStatus.OPEN, states.first { it.unit.id == "d" }.status)
        val levels = RoadmapLogic.levels(states)
        assertEquals(6, levels.size)
        assertEquals(100, levels[0].percent)
        assertEquals(0, levels[1].percent)
        assertEquals("b", RoadmapLogic.nextUnit(states, 1)?.unit?.id)
    }

    @Test
    fun levelAboveAllUnitsFallsBackToFirstUnit() {
        assertEquals(UnitStatus.OPEN, statuses(level = 0)["a"])
        assertEquals(UnitStatus.LOCKED, statuses(level = 0)["b"])
    }
}
