package com.khang.toeic.feature.test.review

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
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
import com.khang.toeic.feature.questiontools.QuestionToolsHost
import com.khang.toeic.feature.questiontools.QuestionToolsViewModel
import com.khang.toeic.feature.test.session.GroupMaterial
import com.khang.toeic.feature.test.session.QuestionBlock
import com.khang.toeic.feature.test.session.TranscriptCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReviewScreen(
    onBack: () -> Unit,
    viewModel: ReviewViewModel = hiltViewModel(),
    tools: QuestionToolsViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val bookmarked by tools.bookmarked.collectAsStateWithLifecycle()
    QuestionToolsHost(tools)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.review_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(painterResource(R.drawable.ic_arrow_back), contentDescription = stringResource(R.string.back))
                    }
                },
            )
        },
    ) { padding ->
        val details = state.details
        if (state.loading || details == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            return@Scaffold
        }
        LazyColumn(
            contentPadding = PaddingValues(
                start = 16.dp, end = 16.dp,
                top = padding.calculateTopPadding(), bottom = padding.calculateBottomPadding() + 24.dp,
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize(),
        ) {
            item(key = "filters") {
                Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ReviewFilter.entries.forEach { filter ->
                        val label = when (filter) {
                            ReviewFilter.ALL -> R.string.review_filter_all
                            ReviewFilter.WRONG -> R.string.review_filter_wrong
                            ReviewFilter.FLAGGED -> R.string.review_filter_flagged
                            ReviewFilter.BLANK -> R.string.review_filter_blank
                        }
                        FilterChip(
                            selected = state.filter == filter,
                            onClick = { viewModel.setFilter(filter) },
                            label = { Text("${stringResource(label)} (${state.counts[filter] ?: 0})") },
                        )
                    }
                }
            }
            if (state.pages.isEmpty()) {
                item(key = "empty") { Text(stringResource(R.string.review_empty)) }
            }
            items(state.pages, key = { it.page.group.id }) { reviewPage ->
                val page = reviewPage.page
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        if (page.group.questions.size > 1) {
                            stringResource(R.string.session_questions_range, page.firstNumber, page.lastNumber, page.group.part)
                        } else {
                            stringResource(R.string.session_question_single, page.firstNumber, page.group.part)
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    GroupMaterial(page.group, page.firstNumber, onLookup = tools::lookup)
                    if (page.group.transcript.isNotEmpty() || page.group.translationVi != null) {
                        TranscriptCard(page.group.transcript, page.group.translationVi, null, onLookup = tools::lookup)
                    }
                    reviewPage.questions.forEach { (number, question) ->
                        val answer = details.answers[question.id]
                        QuestionBlock(
                            number = number,
                            question = question,
                            part = page.group.part,
                            selected = answer?.selectedIndex,
                            enabled = false,
                            revealed = true,
                            hideOptionText = false,
                            flagged = answer?.flagged == true,
                            onSelect = {},
                            onToggleFlag = null,
                            bookmarked = question.id in bookmarked,
                            onBookmark = { tools.editBookmark(question.id) },
                            onLookup = tools::lookup,
                        )
                    }
                    HorizontalDivider(Modifier.fillMaxWidth().padding(top = 4.dp))
                }
            }
        }
    }
}
