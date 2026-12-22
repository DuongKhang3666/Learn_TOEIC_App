package com.khang.toeic.core.designsystem.component

import android.os.Build
import android.provider.Settings
import android.view.HapticFeedbackConstants
import android.view.View
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView

/** True when the user turned animations off (Developer options / Accessibility "Remove animations"). */
@Composable
fun rememberReducedMotion(): Boolean {
    val context = LocalContext.current
    return remember {
        Settings.Global.getFloat(context.contentResolver, Settings.Global.ANIMATOR_DURATION_SCALE, 1f) == 0f
    }
}

/** Short vibrations for answers; they follow the system "touch feedback" setting. */
class Haptics(private val view: View) {
    fun correct() = perform(if (Build.VERSION.SDK_INT >= 30) HapticFeedbackConstants.CONFIRM else HapticFeedbackConstants.VIRTUAL_KEY)
    fun wrong() = perform(if (Build.VERSION.SDK_INT >= 30) HapticFeedbackConstants.REJECT else HapticFeedbackConstants.LONG_PRESS)
    fun tick() = perform(HapticFeedbackConstants.CLOCK_TICK)
    private fun perform(type: Int) {
        view.performHapticFeedback(type)
    }
}

@Composable
fun rememberHaptics(): Haptics {
    val view = LocalView.current
    return remember(view) { Haptics(view) }
}

/** Vibrates once each time [correct] turns from null into an answer. */
@Composable
fun AnswerHaptics(correct: Boolean?) {
    val haptics = rememberHaptics()
    LaunchedEffect(correct) {
        when (correct) {
            true -> haptics.correct()
            false -> haptics.wrong()
            null -> Unit
        }
    }
}

/** Slightly shrinks while pressed: buttons and cards feel physical. Off with reduced motion. */
@Composable
fun Modifier.pressScale(interaction: MutableInteractionSource, pressed: Float = 0.97f): Modifier {
    val isPressed by interaction.collectIsPressedAsState()
    val reduced = rememberReducedMotion()
    val scale by animateFloatAsState(
        if (isPressed && !reduced) pressed else 1f,
        spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "pressScale",
    )
    return graphicsLayer { scaleX = scale; scaleY = scale }
}

/** Content that slides up from the bottom when [visible] (answer feedback, result panels). */
@Composable
fun ColumnScope.SlideUpPanel(visible: Boolean, content: @Composable () -> Unit) {
    val reduced = rememberReducedMotion()
    AnimatedVisibility(
        visible = visible,
        enter = if (reduced) fadeIn(tween(0)) else slideInVertically(tween(MotionMs.MEDIUM)) { it / 2 } + fadeIn(tween(MotionMs.MEDIUM)),
        exit = if (reduced) fadeOut(tween(0)) else slideOutVertically(tween(MotionMs.SHORT)) { it / 2 } + fadeOut(tween(MotionMs.SHORT)),
    ) { content() }
}

/** Durations shared by every animation, so the app moves at one pace. */
object MotionMs {
    const val SHORT = 150
    const val MEDIUM = 250
    const val LONG = 400
}
