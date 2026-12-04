package com.khang.toeic.feature.debug

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.khang.toeic.core.content.ContentSeeder
import com.khang.toeic.core.content.SeedState
import com.khang.toeic.core.data.ContentInfoRepository
import com.khang.toeic.core.data.GrammarRepository
import com.khang.toeic.core.data.QuestionRepository
import com.khang.toeic.core.data.RoadmapRepository
import com.khang.toeic.core.data.SwTaskRepository
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.data.VocabRepository
import com.khang.toeic.core.database.dao.PartCount
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.VocabItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ContentSummary(
    val version: Int? = null,
    val questionsByPart: List<PartCount> = emptyList(),
    val vocabCount: Int = 0,
    val grammarCount: Int = 0,
    val speakingCount: Int = 0,
    val writingCount: Int = 0,
    val unitCount: Int = 0,
    val tests: List<TestDefinition> = emptyList(),
)

/** Debug-only screen to check that bundled content was seeded correctly (spec GĐ1). */
@OptIn(ExperimentalCoroutinesApi::class, FlowPreview::class)
@HiltViewModel
class DebugDataViewModel @Inject constructor(
    private val seeder: ContentSeeder,
    contentInfo: ContentInfoRepository,
    private val questions: QuestionRepository,
    private val vocab: VocabRepository,
    grammar: GrammarRepository,
    swTasks: SwTaskRepository,
    roadmap: RoadmapRepository,
    tests: TestRepository,
) : ViewModel() {

    val seedState: StateFlow<SeedState> = seeder.state

    private val counts = combine(
        contentInfo.observeContentVersion(),
        questions.observeQuestionCountByPart(),
        vocab.observeCount(),
        grammar.observeTopics().map { it.size },
        roadmap.observeUnits().map { it.size },
    ) { version, byPart, vocabCount, grammarCount, unitCount ->
        ContentSummary(version, byPart, vocabCount, grammarCount, unitCount = unitCount)
    }

    val summary: StateFlow<ContentSummary> = combine(
        counts,
        swTasks.observeCount(SwSkill.SPEAKING),
        swTasks.observeCount(SwSkill.WRITING),
        tests.observeAllTests(),
    ) { base, speaking, writing, testList ->
        base.copy(speakingCount = speaking, writingCount = writing, tests = testList)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ContentSummary())

    val searchQuery = MutableStateFlow("")

    val searchResults: StateFlow<List<VocabItem>> = searchQuery
        .debounce(200)
        .flatMapLatest { q -> flow { emit(if (q.isBlank()) emptyList() else vocab.search(q, 20)) } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val selectedPart = MutableStateFlow(1)

    val partPreview: StateFlow<List<QuestionGroup>> = selectedPart
        .flatMapLatest { questions.observeGroupsByPart(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun reseed() {
        viewModelScope.launch { seeder.ensureSeeded(force = true) }
    }
}
