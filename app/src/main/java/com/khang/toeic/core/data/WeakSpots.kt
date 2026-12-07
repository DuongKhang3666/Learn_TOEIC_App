package com.khang.toeic.core.data

import com.khang.toeic.core.database.dao.SkillAccuracy

/** A skill or trap the learner gets wrong often (Thống kê → Điểm yếu). */
data class WeakSpot(val kind: Kind, val tag: String, val answered: Int, val percent: Int) {
    enum class Kind { SKILL, TRAP }

    fun matches(skillTag: String?, trapTag: String?): Boolean =
        if (kind == Kind.SKILL) skillTag == tag else trapTag == tag
}

object WeakSpots {
    const val MIN_ANSWERED = 6
    const val WEAK_BELOW_PERCENT = 80
    const val LIMIT = 5

    /** Lowest-accuracy skills and traps with enough answers, worst first. */
    fun pick(skills: Collection<SkillAccuracy>, traps: Collection<SkillAccuracy>, limit: Int = LIMIT): List<WeakSpot> =
        (skills.map { WeakSpot(WeakSpot.Kind.SKILL, it.skillTag, it.answered, it.percent) } +
            traps.map { WeakSpot(WeakSpot.Kind.TRAP, it.skillTag, it.answered, it.percent) })
            .filter { it.answered >= MIN_ANSWERED && it.percent < WEAK_BELOW_PERCENT }
            .sortedWith(compareBy<WeakSpot> { it.percent }.thenByDescending { it.answered })
            .take(limit)
}
