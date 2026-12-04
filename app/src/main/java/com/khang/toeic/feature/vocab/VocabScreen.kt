package com.khang.toeic.feature.vocab

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.PlaceholderScreen

@Composable
fun VocabScreen(modifier: Modifier = Modifier) {
    PlaceholderScreen(
        title = stringResource(R.string.vocab_title),
        description = stringResource(R.string.vocab_desc),
        modifier = modifier,
    )
}
