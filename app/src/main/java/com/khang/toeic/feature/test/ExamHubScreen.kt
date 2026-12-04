package com.khang.toeic.feature.test

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.PlaceholderScreen

@Composable
fun ExamHubScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.exam_title),
        description = stringResource(R.string.exam_desc),
        modifier = modifier,
    )
}
