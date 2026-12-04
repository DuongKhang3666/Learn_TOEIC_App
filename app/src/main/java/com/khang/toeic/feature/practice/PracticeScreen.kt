package com.khang.toeic.feature.practice

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.PlaceholderScreen

@Composable
fun PracticeScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.practice_title),
        description = stringResource(R.string.practice_desc),
        modifier = modifier,
    )
}
