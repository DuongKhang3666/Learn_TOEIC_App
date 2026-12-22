package com.khang.toeic.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import com.khang.toeic.core.designsystem.component.MotionMs
import com.khang.toeic.core.designsystem.component.rememberReducedMotion
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.Lifecycle
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.feature.bookmarks.BookmarksScreen
import com.khang.toeic.feature.listening.DictationScreen
import com.khang.toeic.feature.listening.DrillListScreen
import com.khang.toeic.feature.listening.ShadowingScreen
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.feature.speakwrite.SpeakingTaskScreen
import com.khang.toeic.feature.speakwrite.SwHubScreen
import com.khang.toeic.feature.speakwrite.SwReviewScreen
import com.khang.toeic.feature.speakwrite.SwTestScreen
import com.khang.toeic.feature.speakwrite.WritingTaskScreen
import com.khang.toeic.feature.debug.DebugDataScreen
import com.khang.toeic.feature.grammar.GrammarLessonScreen
import com.khang.toeic.feature.grammar.GrammarListScreen
import com.khang.toeic.feature.home.HomeScreen
import com.khang.toeic.feature.onboarding.OnboardingScreen
import com.khang.toeic.feature.mistakes.MistakesScreen
import com.khang.toeic.feature.practice.PracticeScreen
import com.khang.toeic.feature.practice.PracticeSetupScreen
import com.khang.toeic.feature.question.QuestionDetailScreen
import com.khang.toeic.feature.settings.ProfileScreen
import com.khang.toeic.feature.settings.CalibrationScreen
import com.khang.toeic.feature.settings.SettingsScreen
import com.khang.toeic.feature.test.ExamHubScreen
import com.khang.toeic.feature.test.result.TestResultScreen
import com.khang.toeic.feature.test.review.ReviewScreen
import com.khang.toeic.feature.test.session.TestSessionScreen
import com.khang.toeic.feature.vocab.VocabScreen
import com.khang.toeic.feature.roadmap.RoadmapScreen
import com.khang.toeic.feature.roadmap.UnitScreen
import com.khang.toeic.feature.stats.StatsScreen
import com.khang.toeic.feature.vocab.detail.WordDetailScreen
import com.khang.toeic.feature.vocab.list.VocabListScreen
import com.khang.toeic.feature.vocab.study.StudyMode
import com.khang.toeic.feature.vocab.study.VocabStudyScreen

/** Full-screen flows without the bottom navigation bar. */
private val FULL_SCREEN_ROUTES = listOf(
    TestSessionRoute::class,
    TestResultRoute::class,
    ReviewRoute::class,
    OnboardingRoute::class,
    PracticeSetupRoute::class,
    MistakesRoute::class,
    BookmarksRoute::class,
    QuestionDetailRoute::class,
    VocabStudyRoute::class,
    VocabListRoute::class,
    WordDetailRoute::class,
    GrammarRoute::class,
    GrammarLessonRoute::class,
    RoadmapRoute::class,
    UnitRoute::class,
    StatsRoute::class,
    SettingsRoute::class,
    CalibrationRoute::class,
    DrillListRoute::class,
    DictationRoute::class,
    ShadowingRoute::class,
    SwHubRoute::class,
    SpeakingTaskRoute::class,
    WritingTaskRoute::class,
    SwTestRoute::class,
    SwReviewRoute::class,
)

private fun NavDestination?.isFullScreen(): Boolean =
    this != null && FULL_SCREEN_ROUTES.any { hasRoute(it) }

@Composable
fun ToeicAppRoot(startDestination: Any) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination
    // Hide the bar until the first destination is known, so onboarding never flashes it.
    val showBottomBar = currentDestination != null && !currentDestination.isFullScreen()

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    TopLevelDestination.entries.forEach { destination ->
                        val selected = currentDestination?.hierarchy
                            ?.any { it.hasRoute(destination.routeClass) } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = { navController.navigateToTab(destination.route) },
                            icon = { Icon(painterResource(destination.iconRes), contentDescription = null) },
                            label = { NavLabel(stringResource(destination.labelRes)) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        // Screens slide in a little and fade (forward), and back out the same way; none with reduced motion.
        val reduced = rememberReducedMotion()
        val shift = { full: Int -> full / 12 }
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            enterTransition = {
                if (reduced) EnterTransition.None
                else fadeIn(tween(MotionMs.MEDIUM)) + slideInHorizontally(tween(MotionMs.MEDIUM), shift)
            },
            exitTransition = { if (reduced) ExitTransition.None else fadeOut(tween(MotionMs.SHORT)) },
            popEnterTransition = { if (reduced) EnterTransition.None else fadeIn(tween(MotionMs.MEDIUM)) },
            popExitTransition = {
                if (reduced) ExitTransition.None
                else fadeOut(tween(MotionMs.SHORT)) + slideOutHorizontally(tween(MotionMs.MEDIUM), shift)
            },
        ) {
            composable<HomeRoute> {
                HomeScreen(
                    onStartTest = { navController.navigate(TestSessionRoute(testId = it)) },
                    onResume = { navController.navigate(TestSessionRoute(attemptId = it)) },
                    onOpenResult = { navController.navigate(TestResultRoute(it)) },
                    onOpenMistakes = { navController.navigate(MistakesRoute) },
                    onStudyVocab = { navController.navigate(VocabStudyRoute(it, StudyMode.FLIP)) },
                    onOpenRoadmap = { navController.navigate(RoadmapRoute) },
                    onOpenStats = { navController.navigate(StatsRoute) },
                    onOpenDrills = { navController.navigate(DrillListRoute(it)) },
                    onOpenSw = { navController.navigate(SwHubRoute(it)) },
                )
            }
            composable<DrillListRoute> {
                DrillListScreen(
                    onBack = { navController.popIfResumed() },
                    onOpen = { groupId, mode ->
                        navController.navigate(if (mode == DrillMode.DICTATION) DictationRoute(groupId) else ShadowingRoute(groupId))
                    },
                )
            }
            composable<DictationRoute> { DictationScreen(onBack = { navController.popIfResumed() }) }
            composable<ShadowingRoute> { ShadowingScreen(onBack = { navController.popIfResumed() }) }
            composable<SwHubRoute> {
                SwHubScreen(
                    onBack = { navController.popIfResumed() },
                    onOpenTask = { skill, taskId ->
                        navController.navigate(if (skill == SwSkill.SPEAKING) SpeakingTaskRoute(taskId) else WritingTaskRoute(taskId))
                    },
                    onStartTest = { navController.navigate(SwTestRoute(it)) },
                    onOpenResult = { navController.navigate(SwReviewRoute(it)) },
                )
            }
            composable<SpeakingTaskRoute> { SpeakingTaskScreen(onBack = { navController.popIfResumed() }) }
            composable<WritingTaskRoute> { WritingTaskScreen(onBack = { navController.popIfResumed() }) }
            composable<SwTestRoute> {
                SwTestScreen(
                    onBack = { navController.popIfResumed() },
                    onFinished = { id ->
                        navController.navigate(SwReviewRoute(id)) {
                            popUpTo<SwTestRoute> { inclusive = true }
                        }
                    },
                )
            }
            composable<SwReviewRoute> { SwReviewScreen(onBack = { navController.popIfResumed() }) }
            composable<RoadmapRoute> {
                RoadmapScreen(
                    onBack = { navController.popIfResumed() },
                    onOpenUnit = { navController.navigate(UnitRoute(it)) },
                )
            }
            composable<UnitRoute> {
                UnitScreen(
                    onBack = { navController.popIfResumed() },
                    onOpenGrammar = { navController.navigate(GrammarLessonRoute(it)) },
                    onOpenVocab = { navController.navigate(VocabListRoute(it)) },
                    onOpenAttempt = { navController.navigate(TestSessionRoute(attemptId = it)) },
                    onOpenTest = { navController.navigate(TestSessionRoute(testId = it)) },
                )
            }
            composable<StatsRoute> {
                StatsScreen(
                    onBack = { navController.popIfResumed() },
                    onStarted = { navController.navigate(TestSessionRoute(attemptId = it)) },
                )
            }
            composable<SettingsRoute> {
                SettingsScreen(onBack = { navController.popIfResumed() }, onOpenCalibration = { navController.navigate(CalibrationRoute) })
            }
            composable<CalibrationRoute> { CalibrationScreen(onBack = { navController.popIfResumed() }) }
            composable<PracticeRoute> {
                PracticeScreen(
                    onOpenPart = { navController.navigate(PracticeSetupRoute(it)) },
                    onOpenMistakes = { navController.navigate(MistakesRoute) },
                    onOpenBookmarks = { navController.navigate(BookmarksRoute) },
                    onOpenGrammar = { navController.navigate(GrammarRoute) },
                    onOpenDrills = { navController.navigate(DrillListRoute(it)) },
                    onOpenSw = { navController.navigate(SwHubRoute(it)) },
                    onResume = { navController.navigate(TestSessionRoute(attemptId = it)) },
                )
            }
            composable<PracticeSetupRoute> {
                PracticeSetupScreen(
                    onBack = { navController.popIfResumed() },
                    onStarted = { navController.navigate(TestSessionRoute(attemptId = it)) },
                )
            }
            composable<MistakesRoute> {
                MistakesScreen(
                    onBack = { navController.popIfResumed() },
                    onOpenQuestion = { navController.navigate(QuestionDetailRoute(it)) },
                    onStarted = { navController.navigate(TestSessionRoute(attemptId = it)) },
                )
            }
            composable<BookmarksRoute> {
                BookmarksScreen(
                    onBack = { navController.popIfResumed() },
                    onOpenQuestion = { navController.navigate(QuestionDetailRoute(it)) },
                    onStarted = { navController.navigate(TestSessionRoute(attemptId = it)) },
                )
            }
            composable<QuestionDetailRoute> { QuestionDetailScreen(onBack = { navController.popIfResumed() }) }
            composable<ExamRoute> {
                ExamHubScreen(
                    onStartTest = { id, practice -> navController.navigate(TestSessionRoute(testId = id, practice = practice)) },
                    onStartSwTest = { navController.navigate(SwTestRoute(it)) },
                    onResume = { navController.navigate(TestSessionRoute(attemptId = it)) },
                    onOpenResult = { navController.navigate(TestResultRoute(it)) },
                )
            }
            composable<VocabRoute> {
                VocabScreen(
                    onStudy = { kind, mode -> navController.navigate(VocabStudyRoute(kind, mode)) },
                    onOpenList = { navController.navigate(VocabListRoute(it)) },
                    onOpenLeeches = { navController.navigate(VocabListRoute(leeches = true)) },
                )
            }
            composable<VocabStudyRoute> { VocabStudyScreen(onBack = { navController.popIfResumed() }) }
            composable<VocabListRoute> {
                VocabListScreen(
                    onBack = { navController.popIfResumed() },
                    onOpenWord = { navController.navigate(WordDetailRoute(it)) },
                )
            }
            composable<GrammarRoute> {
                GrammarListScreen(
                    onBack = { navController.popIfResumed() },
                    onOpenTopic = { navController.navigate(GrammarLessonRoute(it)) },
                )
            }
            composable<GrammarLessonRoute> {
                GrammarLessonScreen(
                    onBack = { navController.popIfResumed() },
                    onStarted = { navController.navigate(TestSessionRoute(attemptId = it)) },
                )
            }
            composable<WordDetailRoute> { WordDetailScreen(onBack = { navController.popIfResumed() }) }
            composable<ProfileRoute> {
                ProfileScreen(
                    onOpenDebugData = { navController.navigate(DebugDataRoute) },
                    onOpenStats = { navController.navigate(StatsRoute) },
                    onOpenRoadmap = { navController.navigate(RoadmapRoute) },
                    onOpenSettings = { navController.navigate(SettingsRoute) },
                )
            }
            composable<DebugDataRoute> { DebugDataScreen() }

            composable<OnboardingRoute> {
                OnboardingScreen(
                    onStartPlacement = { testId ->
                        navController.navigate(TestSessionRoute(testId = testId, fromOnboarding = true)) {
                            popUpTo<OnboardingRoute> { inclusive = true }
                        }
                    },
                    onSkip = { navController.navigateToHomeClearingStack() },
                )
            }
            composable<TestSessionRoute> { entry ->
                val route = entry.toRoute<TestSessionRoute>()
                TestSessionScreen(
                    onExit = navController::popOrGoHome,
                    onFinished = { attemptId ->
                        navController.navigate(TestResultRoute(attemptId, route.fromOnboarding)) {
                            popUpTo<TestSessionRoute> { inclusive = true }
                        }
                    },
                )
            }
            composable<TestResultRoute> {
                // After the onboarding placement the result is the only entry: system Back goes Home
                // instead of closing the app.
                BackHandler(enabled = navController.previousBackStackEntry == null) {
                    navController.navigateToHomeClearingStack()
                }
                TestResultScreen(
                    onReview = { navController.navigate(ReviewRoute(it)) },
                    onDone = {
                        if (!navController.popBackStack<HomeRoute>(inclusive = false)) {
                            navController.navigateToHomeClearingStack()
                        }
                    },
                )
            }
            composable<ReviewRoute> { ReviewScreen(onBack = { navController.popIfResumed() }) }
        }
    }
}

private fun NavHostController.navigateToTab(route: Any) {
    navigate(route) {
        // Home is the root of the tabs (the start destination may be onboarding, already popped).
        popUpTo<HomeRoute> { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

/**
 * Back from a screen's own back button. Ignored while a transition is running, so a double tap
 * cannot pop two screens at once and leave the tab blank.
 */
private fun NavHostController.popIfResumed() {
    if (currentBackStackEntry?.lifecycle?.currentState == Lifecycle.State.RESUMED) popBackStack()
}

/** Back to the previous screen, or Home when this screen is the only one left (after onboarding). */
private fun NavHostController.popOrGoHome() {
    if (previousBackStackEntry != null) popBackStack() else navigateToHomeClearingStack()
}

/** After onboarding the start destination (onboarding) is gone: make Home the only entry. */
private fun NavHostController.navigateToHomeClearingStack() {
    navigate(HomeRoute) {
        popUpTo(graph.id) { inclusive = true }
        launchSingleTop = true
    }
}

/** Bottom bar labels stay on one line: the text size setting is capped here (5 tabs, narrow screens). */
@Composable
private fun NavLabel(text: String) {
    val density = LocalDensity.current
    CompositionLocalProvider(LocalDensity provides Density(density.density, density.fontScale.coerceAtMost(NAV_MAX_FONT_SCALE))) {
        Text(text, maxLines = 1, softWrap = false, overflow = TextOverflow.Ellipsis)
    }
}

private const val NAV_MAX_FONT_SCALE = 1.15f
