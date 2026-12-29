package com.khang.toeic.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.khang.toeic.R
import com.khang.toeic.feature.vocab.study.StudyKind
import com.khang.toeic.feature.vocab.study.StudyMode
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.SwSkill
import kotlinx.serialization.Serializable
import kotlin.reflect.KClass

// Type-safe routes for the five bottom-navigation tabs.
@Serializable data object HomeRoute
@Serializable data object PracticeRoute
@Serializable data object ExamRoute
@Serializable data object VocabRoute
@Serializable data object ProfileRoute

// Secondary routes
@Serializable data object DebugDataRoute

/**
 * Taking a test. Start a new attempt with [testId], or resume one with [attemptId].
 * [practice] = practice mode (instant feedback) instead of exam rules.
 */
@Serializable
data class TestSessionRoute(
    val testId: String? = null,
    val attemptId: Long = -1L,
    val practice: Boolean = false,
    /** The placement test started from onboarding: the result screen then leads to Home. */
    val fromOnboarding: Boolean = false,
)

@Serializable data class TestResultRoute(val attemptId: Long, val fromOnboarding: Boolean = false)
@Serializable data class ReviewRoute(val attemptId: Long)
@Serializable data object OnboardingRoute

/** Practice filters for one Part, then a practice attempt. */
@Serializable data class PracticeSetupRoute(val part: Int)
@Serializable data object MistakesRoute
@Serializable data object BookmarksRoute
@Serializable data class QuestionDetailRoute(val questionId: String)
@Serializable data class VocabStudyRoute(val kind: StudyKind, val mode: StudyMode)
@Serializable data class VocabListRoute(val topic: String? = null, val leeches: Boolean = false)
@Serializable data class WordDetailRoute(val vocabId: String)
@Serializable data object GrammarRoute
@Serializable data class GrammarLessonRoute(val topicId: String)
@Serializable data object RoadmapRoute
@Serializable data class UnitRoute(val unitId: String)
@Serializable data object StatsRoute
@Serializable data object SettingsRoute
@Serializable data object CalibrationRoute

/** Listening drills (spec 5.7): pick a group, then dictate or shadow it sentence by sentence. */
@Serializable data class DrillListRoute(val mode: DrillMode)
@Serializable data class DictationRoute(val groupId: String)
@Serializable data class ShadowingRoute(val groupId: String)

// Speaking & Writing (GĐ7)
@Serializable data class SwHubRoute(val skill: SwSkill)
@Serializable data class SpeakingTaskRoute(val taskId: String)
@Serializable data class WritingTaskRoute(val taskId: String)
@Serializable data class SwTestRoute(val testId: String)
@Serializable data class SwReviewRoute(val resultId: Long)

// Extra practice (GĐ14)
@Serializable data object ConfusablesRoute
@Serializable data class ConfusableRoute(val id: String)
@Serializable data object ErrorsRoute
@Serializable data class ErrorSetRoute(val topic: String)
@Serializable data class LessonsRoute(val kind: String)
@Serializable data class VocabQuizRoute(val topic: String, val level: Int, val index: Int, val mode: String)
@Serializable data class BuilderRoute(val topic: String, val level: Int, val index: Int)
@Serializable data object RoleplayListRoute
@Serializable data class RoleplayRoute(val groupId: String)
@Serializable data object MyWordsRoute
@Serializable data object GuideRoute

enum class TopLevelDestination(
    val route: Any,
    val routeClass: KClass<*>,
    @StringRes val labelRes: Int,
    @DrawableRes val iconRes: Int,
) {
    HOME(HomeRoute, HomeRoute::class, R.string.nav_home, R.drawable.ic_home),
    PRACTICE(PracticeRoute, PracticeRoute::class, R.string.nav_practice, R.drawable.ic_practice),
    EXAM(ExamRoute, ExamRoute::class, R.string.nav_exam, R.drawable.ic_exam),
    VOCAB(VocabRoute, VocabRoute::class, R.string.nav_vocab, R.drawable.ic_vocab),
    PROFILE(ProfileRoute, ProfileRoute::class, R.string.nav_profile, R.drawable.ic_profile),
}
