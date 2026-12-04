package com.khang.toeic.feature.question

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.designsystem.component.partNameRes
import com.khang.toeic.feature.questiontools.QuestionToolsHost
import com.khang.toeic.feature.questiontools.QuestionToolsViewModel
import com.khang.toeic.feature.test.session.GroupMaterial
import com.khang.toeic.feature.test.session.QuestionBlock
import com.khang.toeic.feature.test.session.TranscriptCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuestionDetailScreen(
    onBack: () -> Unit,
    viewModel: QuestionDetailViewModel = hiltViewModel(),
    tools: QuestionToolsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val bookmarked by tools.bookmarked.collectAsStateWithLifecycle()
    val group = state.group
    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.back))
                    }
                },
                title = {
                    Text(
                        group?.let { stringResource(R.string.part_title, it.part, stringResource(partNameRes(it.part))) }
                            ?: stringResource(R.string.question_detail_title),
                    )
                },
            )
        },
    ) { padding ->
        if (group == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                if (state.loading) CircularProgressIndicator() else Text(stringResource(R.string.question_not_found))
            }
            return@Scaffold
        }
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = padding.calculateTopPadding() + 8.dp,
                bottom = padding.calculateBottomPadding() + 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            item { Text(stringResource(R.string.lookup_tap_hint), style = MaterialTheme.typography.bodySmall) }
            item { GroupMaterial(group, firstNumber = 1, onLookup = tools::lookup) }
            if (group.transcript.isNotEmpty() || (group.part >= 5 && group.translationVi != null)) {
                item { TranscriptCard(group.transcript, group.translationVi, null, onLookup = tools::lookup) }
            }
            group.questions.forEachIndexed { i, question ->
                item(key = question.id) {
                    QuestionBlock(
                        number = i + 1,
                        question = question,
                        part = group.part,
                        selected = null,
                        enabled = false,
                        revealed = true,
                        hideOptionText = false,
                        flagged = false,
                        onSelect = {},
                        onToggleFlag = null,
                        showVerdict = false,
                        bookmarked = question.id in bookmarked,
                        onBookmark = { tools.editBookmark(question.id) },
                        onLookup = tools::lookup,
                    )
                }
            }
        }
    }
    QuestionToolsHost(tools)
}
