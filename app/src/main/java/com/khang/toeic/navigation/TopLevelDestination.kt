package com.khang.toeic.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.khang.toeic.R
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
