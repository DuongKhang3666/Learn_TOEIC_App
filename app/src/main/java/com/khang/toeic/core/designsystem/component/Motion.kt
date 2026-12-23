package com.khang.toeic.core.designsystem.component

import androidx.compose.animation.ContentTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

/** Material 3 emphasized easings: things arrive fast and settle, or leave by speeding up. */
object MotionEasing {
    val EmphasizedDecelerate = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
    val EmphasizedAccelerate = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
    val Standard = CubicBezierEasing(0.2f, 0f, 0f, 1f)
}

/**
 * Fills from 0 the first time it is shown, then glides to each new value, so progress reads as
 * progress instead of jumping. Same look as [LinearProgressIndicator].
 */
@Composable
fun AnimatedProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = ProgressIndicatorDefaults.linearColor,
    trackColor: Color = ProgressIndicatorDefaults.linearTrackColor,
    drawStopIndicator: (DrawScope.() -> Unit)? = null,
    durationMs: Int = MotionMs.LONG * 2,
) {
    val reduced = rememberReducedMotion()
    val target = progress.coerceIn(0f, 1f).takeUnless { it.isNaN() } ?: 0f
    val shown = remember { Animatable(if (reduced) target else 0f) }
    LaunchedEffect(target, reduced) {
        if (reduced) shown.snapTo(target) else shown.animateTo(target, tween(durationMs, easing = MotionEasing.Standard))
    }
    if (drawStopIndicator != null) {
        LinearProgressIndicator(
            progress = { shown.value },
            modifier = modifier,
            color = color,
            trackColor = trackColor,
            drawStopIndicator = drawStopIndicator,
        )
    } else {
        LinearProgressIndicator(progress = { shown.value }, modifier = modifier, color = color, trackColor = trackColor)
    }
}

/** A number that counts up from 0 when first shown (scores, totals); instant with reduced motion. */
@Composable
fun animatedCount(target: Int, durationMs: Int = 900): Int {
    val reduced = rememberReducedMotion()
    val value = remember { Animatable(if (reduced) target.toFloat() else 0f) }
    LaunchedEffect(target, reduced) {
        if (reduced) value.snapTo(target.toFloat())
        else value.animateTo(target.toFloat(), tween(durationMs, easing = MotionEasing.EmphasizedDecelerate))
    }
    return value.value.toInt()
}

/**
 * Fades and rises into place once, [index] steps after the screen opens, so a screen builds up
 * top to bottom. Plays only the first time (not when coming back to the screen).
 */
@Composable
fun Modifier.staggeredEnter(index: Int, stepMs: Int = 45): Modifier {
    val reduced = rememberReducedMotion()
    var played by rememberSaveable { mutableStateOf(reduced) }
    val progress = remember { Animatable(if (played) 1f else 0f) }
    val rise = with(LocalDensity.current) { 16.dp.toPx() }
    LaunchedEffect(Unit) {
        if (!played) {
            delay((index * stepMs).toLong())
            progress.animateTo(1f, tween(MotionMs.LONG, easing = MotionEasing.EmphasizedDecelerate))
            played = true
        }
    }
    return graphicsLayer {
        alpha = progress.value
        translationY = (1f - progress.value) * rise
    }
}

/** Shakes sideways once each time [trigger] becomes true (a wrong answer). */
@Composable
fun Modifier.shakeWhen(trigger: Boolean): Modifier {
    val reduced = rememberReducedMotion()
    val offset = remember { Animatable(0f) }
    val amp = with(LocalDensity.current) { 6.dp.toPx() }
    // Only on the change: an answer that was already wrong when the screen opened stays still.
    var before by remember { mutableStateOf(trigger) }
    LaunchedEffect(trigger) {
        val fire = trigger && !before
        before = trigger
        if (fire && !reduced) {
            offset.animateTo(0f, keyframes {
                durationMillis = 360
                -amp at 50
                amp at 120
                -amp * 0.6f at 190
                amp * 0.4f at 260
                0f at 360
            })
        }
    }
    return graphicsLayer { translationX = offset.value }
}

/** Swells briefly and settles each time [trigger] becomes true (the correct answer). */
@Composable
fun Modifier.popWhen(trigger: Boolean, peak: Float = 1.18f): Modifier {
    val reduced = rememberReducedMotion()
    val scale = remember { Animatable(1f) }
    var before by remember { mutableStateOf(trigger) }
    LaunchedEffect(trigger) {
        val fire = trigger && !before
        before = trigger
        if (fire && !reduced) {
            scale.snapTo(peak)
            scale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow))
        }
    }
    return graphicsLayer { scaleX = scale.value; scaleY = scale.value }
}

/**
 * Material "shared axis X": the new content slides in a little from the side it comes from while the
 * old one slides away and fades. [forward] = next item; false = going back.
 */
fun sharedAxisX(forward: Boolean, reduced: Boolean, distancePx: Int): ContentTransform {
    if (reduced) return EnterTransition.None togetherWith ExitTransition.None
    val sign = if (forward) 1 else -1
    val enter = slideInHorizontally(tween(MotionMs.LONG, easing = MotionEasing.EmphasizedDecelerate)) { sign * distancePx } +
        fadeIn(tween(MotionMs.MEDIUM, delayMillis = 60, easing = MotionEasing.EmphasizedDecelerate))
    val exit = slideOutHorizontally(tween(MotionMs.MEDIUM, easing = MotionEasing.EmphasizedAccelerate)) { -sign * distancePx } +
        fadeOut(tween(MotionMs.SHORT, easing = MotionEasing.EmphasizedAccelerate))
    return enter togetherWith exit
}

/** Distance for [sharedAxisX], in pixels (30 dp, as Material suggests). */
@Composable
fun sharedAxisDistance(): Int = with(LocalDensity.current) { 30.dp.roundToPx() }
