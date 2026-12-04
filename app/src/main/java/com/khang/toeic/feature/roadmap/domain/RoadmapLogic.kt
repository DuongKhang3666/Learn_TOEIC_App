package com.khang.toeic.feature.roadmap.domain

import com.khang.toeic.core.model.RoadmapUnit
import com.khang.toeic.core.model.UnitStatus

/** A finished unit test: [key] is the attempt's testId (the unit's test id, or the unit id). */
data class UnitResult(val key: String, val correct: Int, val total: Int) {
    val percent: Int get() = if (total == 0) 0 else Math.round(correct * 100f / total)
}

data class UnitState(val unit: RoadmapUnit, val status: UnitStatus, val bestPercent: Int?)

data class LevelState(val level: Int, val units: List<UnitState>) {
    val done: Int get() = units.count { it.status == UnitStatus.DONE }
    val percent: Int get() = if (units.isEmpty()) 0 else done * 100 / units.size
}

/**
 * Unlock rules (spec 5.2): a unit is DONE once its unit test scores ≥ 70 %; the next unit then
 * opens. Units below the learner's current level are open (review), as is the first unit of the
 * current level. A unit the user unlocked by hand stays open.
 */
object RoadmapLogic {
    const val PASS_PERCENT = 70

    fun states(
        units: List<RoadmapUnit>,
        manuallyOpened: Set<String>,
        results: List<UnitResult>,
        currentLevel: Int,
    ): List<UnitState> {
        val sorted = units.sortedWith(compareBy({ it.level }, { it.order }))
        val firstOfCurrent = sorted.firstOrNull { it.level >= currentLevel }?.id ?: sorted.firstOrNull()?.id
        val out = mutableListOf<UnitState>()
        sorted.forEach { unit ->
            val best = results.filter { it.key == unit.id || it.key == unit.unitTestId }.maxOfOrNull { it.percent }
            val previousDone = out.lastOrNull()?.status == UnitStatus.DONE
            val status = when {
                best != null && best >= PASS_PERCENT -> UnitStatus.DONE
                unit.id in manuallyOpened -> UnitStatus.OPEN
                unit.level < currentLevel || unit.id == firstOfCurrent || previousDone -> UnitStatus.OPEN
                else -> UnitStatus.LOCKED
            }
            out += UnitState(unit, status, best)
        }
        return out
    }

    fun levels(states: List<UnitState>): List<LevelState> =
        (0..5).map { level -> LevelState(level, states.filter { it.unit.level == level }) }

    /** The unit to continue with: first open, not yet done unit from the current level on. */
    fun nextUnit(states: List<UnitState>, currentLevel: Int): UnitState? =
        states.firstOrNull { it.status == UnitStatus.OPEN && it.unit.level >= currentLevel }
            ?: states.firstOrNull { it.status == UnitStatus.OPEN }
}
