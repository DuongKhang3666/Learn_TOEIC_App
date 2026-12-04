package com.khang.toeic.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.PlaceholderScreen

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.home_title),
        description = stringResource(R.string.home_desc),
        modifier = modifier,
    )
}
