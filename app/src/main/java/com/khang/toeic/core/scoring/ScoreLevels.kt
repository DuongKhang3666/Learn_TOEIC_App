package com.khang.toeic.core.scoring

/** Roadmap milestones by total L&R score (spec 5.2). */
enum class ScoreLevel(val index: Int, val min: Int, val max: Int) {
    L0(0, 10, 250),
    L1(1, 255, 450),
    L2(2, 455, 600),
    L3(3, 605, 750),
    L4(4, 755, 900),
    L5(5, 905, 990),
    ;

    companion object {
        fun forTotal(total: Int): ScoreLevel =
            entries.lastOrNull { total >= it.min } ?: L0
    }
}
