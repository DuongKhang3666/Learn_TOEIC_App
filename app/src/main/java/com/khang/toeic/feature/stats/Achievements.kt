package com.khang.toeic.feature.stats

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.khang.toeic.R

/** XP level: level l needs 50·l·(l−1) XP in total (1 → 0, 2 → 100, 3 → 300, 4 → 600…). */
data class XpLevel(val level: Int, val xp: Int) {
    val floor: Int get() = forLevel(level)
    val ceiling: Int get() = forLevel(level + 1)
    val toNext: Int get() = ceiling - xp
    val progress: Float get() = if (ceiling == floor) 1f else (xp - floor).toFloat() / (ceiling - floor)

    @get:StringRes
    val titleRes: Int get() = TITLES.last { level >= it.first }.second

    companion object {
        fun forLevel(level: Int): Int = 50 * level * (level - 1)

        fun of(xp: Int): XpLevel {
            var l = 1
            while (forLevel(l + 1) <= xp) l++
            return XpLevel(l, xp.coerceAtLeast(0))
        }

        private val TITLES = listOf(
            1 to R.string.xp_title_1,
            3 to R.string.xp_title_3,
            5 to R.string.xp_title_5,
            8 to R.string.xp_title_8,
            12 to R.string.xp_title_12,
            16 to R.string.xp_title_16,
            20 to R.string.xp_title_20,
        )
    }
}

/** What badges are measured on. */
data class AchievementInput(
    val knownWords: Int = 0,
    val longestStreak: Int = 0,
    val fullTests: Int = 0,
    val questions: Int = 0,
    val setsPassed: Int = 0,
    val unitsDone: Int = 0,
    val xp: Int = 0,
    val bestScore: Int = 0,
)

enum class BadgeKind(@DrawableRes val icon: Int, @StringRes val label: Int, val measure: (AchievementInput) -> Int) {
    WORDS(R.drawable.ic_vocab, R.string.badge_words, { it.knownWords }),
    STREAK(R.drawable.ic_fire, R.string.badge_streak, { it.longestStreak }),
    TESTS(R.drawable.ic_exam, R.string.badge_tests, { it.fullTests }),
    QUESTIONS(R.drawable.ic_check, R.string.badge_questions, { it.questions }),
    SETS(R.drawable.ic_quiz, R.string.badge_sets, { it.setsPassed }),
    UNITS(R.drawable.ic_route, R.string.badge_units, { it.unitsDone }),
    XP(R.drawable.ic_trophy, R.string.badge_xp, { it.xp }),
    SCORE(R.drawable.ic_chart, R.string.badge_score, { it.bestScore }),
}

data class Badge(val kind: BadgeKind, val goal: Int, val value: Int) {
    val unlocked: Boolean get() = value >= goal
    val progress: Float get() = (value.toFloat() / goal).coerceIn(0f, 1f)
}

object Achievements {
    val GOALS: Map<BadgeKind, List<Int>> = mapOf(
        BadgeKind.WORDS to listOf(10, 100, 300, 1000, 2000),
        BadgeKind.STREAK to listOf(3, 7, 30, 100),
        BadgeKind.TESTS to listOf(1, 5, 20),
        BadgeKind.QUESTIONS to listOf(100, 1000, 5000),
        BadgeKind.SETS to listOf(1, 10, 50, 150),
        BadgeKind.UNITS to listOf(1, 10, 22),
        BadgeKind.XP to listOf(1000, 10000),
        BadgeKind.SCORE to listOf(500, 700, 900),
    )

    fun badges(input: AchievementInput): List<Badge> =
        BadgeKind.entries.flatMap { kind -> GOALS[kind].orEmpty().map { Badge(kind, it, kind.measure(input)) } }
}

/** Advice on the measured recall of learnt cards against the target (spec GĐ14 #6). */
enum class RetentionAdvice { TOO_FEW, LOW, OK, HIGH }

object RetentionCheck {
    const val MIN_REVIEWS = 30

    fun advice(remembered: Int, reviewed: Int, target: Float): RetentionAdvice {
        if (reviewed < MIN_REVIEWS) return RetentionAdvice.TOO_FEW
        val rate = remembered.toFloat() / reviewed
        return when {
            rate < target - 0.05f -> RetentionAdvice.LOW
            rate > target + 0.05f -> RetentionAdvice.HIGH
            else -> RetentionAdvice.OK
        }
    }
}
