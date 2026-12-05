package com.khang.toeic.ui

import androidx.annotation.StringRes
import androidx.compose.ui.test.ComposeTimeoutException
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.printToLog
import androidx.compose.ui.test.SemanticsNodeInteractionCollection
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onLast
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.khang.toeic.MainActivity
import com.khang.toeic.R
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * End-to-end flows on the real app (real DB, bundled content). The orchestrator clears app data
 * before every test, so each one starts at onboarding with a first-run content seed.
 */
@OptIn(ExperimentalTestApi::class)
@RunWith(AndroidJUnit4::class)
class MainFlowsTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private fun str(@StringRes id: Int, vararg args: Any) = rule.activity.getString(id, *args)

    /** Nodes showing [text], or icon buttons described by it. */
    private fun nodes(text: String, substring: Boolean = false): SemanticsNodeInteractionCollection =
        rule.onAllNodes(hasText(text, substring = substring) or hasContentDescription(text, substring = substring))

    private fun waitFor(text: String, substring: Boolean = false, timeoutMs: Long = 30_000) {
        try {
            rule.waitUntil(timeoutMs) { nodes(text, substring).fetchSemanticsNodes().isNotEmpty() }
        } catch (e: ComposeTimeoutException) {
            rule.onRoot().printToLog("MainFlowsTest")
            throw AssertionError("'$text' did not appear", e)
        }
    }

    private fun tap(text: String, substring: Boolean = false) {
        waitFor(text, substring)
        nodes(text, substring).onFirst().performClick()
    }

    private fun exists(text: String, substring: Boolean = false) =
        nodes(text, substring).fetchSemanticsNodes().isNotEmpty()

    private fun skipOnboarding() {
        tap(str(R.string.onboarding_next))
        tap(str(R.string.onboarding_placement_later))
        waitFor(str(R.string.nav_practice))
    }

    @Test
    fun onboardingPlacementShowsResult() {
        waitFor(str(R.string.onboarding_welcome))
        tap(str(R.string.onboarding_next))
        tap(str(R.string.onboarding_placement_start))

        // The emulator may have no English TTS voice: the app then offers to skip the listening part.
        rule.waitUntil(30_000) {
            exists(str(R.string.session_answer_sheet)) || exists(str(R.string.session_tts_skip))
        }
        if (exists(str(R.string.session_tts_skip))) tap(str(R.string.session_tts_skip))

        tap(str(R.string.session_answer_sheet))
        tap(str(R.string.session_submit))
        waitFor(str(R.string.session_submit_title))
        nodes(str(R.string.session_submit)).onLast().performClick()

        waitFor(str(R.string.result_level_now))
        rule.onNodeWithText(str(R.string.result_estimated)).assertExists()

        // The result is the only screen left after onboarding: Back must land on Home, not close the app.
        rule.runOnUiThread { rule.activity.onBackPressedDispatcher.onBackPressed() }
        waitFor(str(R.string.nav_practice))
        assert(!rule.activity.isFinishing) { "Back closed the app" }
    }

    @Test
    fun practicePart5ShowsFeedback() {
        skipOnboarding()
        tap(str(R.string.nav_practice))
        val part5 = str(R.string.part_title, 5, str(R.string.part_name_5))
        waitFor(str(R.string.practice_title))
        rule.onAllNodes(hasScrollAction()).onFirst().performScrollToNode(hasText(part5))
        tap(part5)
        tap(str(R.string.practice_setup_start))

        // Option rows are labelled with their letter; answering reveals the verdict and explanation.
        tap("A")
        waitFor(str(R.string.session_explanation))
        rule.waitUntil(5_000) {
            exists(str(R.string.session_correct)) || exists(str(R.string.session_wrong, "B").dropLast(1), substring = true)
        }
    }

    @Test
    fun learnNewWordsWithFlashcards() {
        skipOnboarding()
        tap(str(R.string.nav_vocab))
        val newPrefix = str(R.string.vocab_new_button, 0).substringBefore("(")
        waitFor(newPrefix, substring = true)
        tap(newPrefix, substring = true)

        // Reveal each card and rate it "Easy" until the session ends.
        val show = str(R.string.vocab_show_answer)
        val easy = str(R.string.rating_easy)
        val done = str(R.string.vocab_study_done)
        repeat(60) {
            if (exists(done)) return@repeat
            rule.waitUntil(15_000) { exists(show) || exists(easy) || exists(done) }
            if (exists(show)) tap(show)
            if (!exists(done)) tap(easy)
            rule.waitForIdle()
        }
        waitFor(done)
        tap(str(R.string.vocab_study_back))
        waitFor(str(R.string.vocab_stat_today))
    }
}
