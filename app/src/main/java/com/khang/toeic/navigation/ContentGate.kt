package com.khang.toeic.navigation

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import com.khang.toeic.core.designsystem.component.MotionMs
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khang.toeic.R
import com.khang.toeic.core.content.SeedState

/** Shows a loading or error screen until bundled content is in the database (spec GĐ1). */
@Composable
fun ContentGate(
    state: SeedState,
    onRetry: () -> Unit,
    content: @Composable () -> Unit,
) {
    // The first-run loading screen fades into the app instead of cutting to it.
    Crossfade(
        targetState = state,
        animationSpec = tween(MotionMs.LONG),
        label = "contentGate",
    ) { shown ->
        when (shown) {
            is SeedState.Ready -> content()
            is SeedState.Failed -> SeedErrorScreen(shown, onRetry)
            SeedState.Idle, SeedState.Running -> SeedLoadingScreen()
        }
    }
}

@Composable
private fun SeedLoadingScreen() {
    Surface(modifier = Modifier.fillMaxSize()) {
        Box(contentAlignment = Alignment.Center) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                CircularProgressIndicator()
                Text(stringResource(R.string.seed_loading), style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}

@Composable
private fun SeedErrorScreen(state: SeedState.Failed, onRetry: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(stringResource(R.string.seed_error_title), style = MaterialTheme.typography.headlineSmall)
            Text(state.message, style = MaterialTheme.typography.bodyLarge)
            state.errors.take(MAX_ERRORS_SHOWN).forEach {
                Text("• $it", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
            }
            Button(onClick = onRetry) { Text(stringResource(R.string.action_retry)) }
        }
    }
}

private const val MAX_ERRORS_SHOWN = 30
