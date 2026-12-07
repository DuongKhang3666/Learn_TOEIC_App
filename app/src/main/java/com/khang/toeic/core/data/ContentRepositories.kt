package com.khang.toeic.core.data

import com.khang.toeic.core.content.toModel
import com.khang.toeic.core.database.dao.ContentDao
import com.khang.toeic.core.database.dao.GrammarDao
import com.khang.toeic.core.database.dao.PartCount
import com.khang.toeic.core.database.dao.QuestionDao
import com.khang.toeic.core.database.dao.RoadmapDao
import com.khang.toeic.core.database.dao.SwTaskDao
import com.khang.toeic.core.database.dao.TestDao
import com.khang.toeic.core.database.dao.TopicCount
import com.khang.toeic.core.database.dao.VocabDao
import com.khang.toeic.core.model.GrammarTopic
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.RoadmapUnit
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.core.model.TestDefinition
import com.khang.toeic.core.model.TestType
import com.khang.toeic.core.model.VocabItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

// ------------------------------------------------------------------ Questions

interface QuestionRepository {
    /** Up to [max] complete sentences from in-app questions that use [word]. */
    suspend fun examplesFor(word: String, max: Int = 3): List<String>

    fun observeGroupsByPart(part: Int): Flow<List<QuestionGroup>>
    fun observeQuestionCountByPart(): Flow<List<PartCount>>
    suspend fun getPracticeGroups(part: Int): List<QuestionGroup>
    suspend fun getGroup(id: String): QuestionGroup?

    /** Returns groups in the same order as [ids]; unknown ids are skipped. */
    suspend fun getGroups(ids: List<String>): List<QuestionGroup>

    /**
     * Groups containing [questionIds], ordered by first appearance and trimmed to those
     * questions (an attempt may use only part of a group, e.g. re-doing mistakes).
     */
    suspend fun getGroupsForQuestions(questionIds: List<String>): List<QuestionGroup>
}

class DefaultQuestionRepository @Inject constructor(
    private val dao: QuestionDao,
) : QuestionRepository {
    override suspend fun examplesFor(word: String, max: Int): List<String> =
        InAppExamples.pick(word, dao.findStemsMentioning(word.trim()), max)

    override fun observeGroupsByPart(part: Int) =
        dao.observeGroupsByPart(part).map { list -> list.map { it.toModel() } }

    override fun observeQuestionCountByPart() = dao.observeQuestionCountByPart()

    override suspend fun getPracticeGroups(part: Int) = dao.getPracticeGroups(part).map { it.toModel() }

    override suspend fun getGroup(id: String) = dao.getGroup(id)?.toModel()

    override suspend fun getGroups(ids: List<String>): List<QuestionGroup> {
        if (ids.isEmpty()) return emptyList()
        val byId = ids.chunked(SQLITE_MAX_VARS)
            .flatMap { dao.getGroups(it) }
            .associate { it.group.id to it.toModel() }
        return ids.mapNotNull { byId[it] }
    }

    override suspend fun getGroupsForQuestions(questionIds: List<String>): List<QuestionGroup> {
        if (questionIds.isEmpty()) return emptyList()
        val groupOf = questionIds.chunked(SQLITE_MAX_VARS)
            .flatMap { dao.getGroupRefs(it) }
            .associate { it.id to it.groupId }
        return getGroups(questionIds.mapNotNull { groupOf[it] }.distinct()).restrictTo(questionIds)
    }
}

// ------------------------------------------------------------------ Vocabulary

interface VocabRepository {
    fun observeCount(): Flow<Int>
    fun observeTopics(): Flow<List<TopicCount>>
    fun observeByTopic(topic: String): Flow<List<VocabItem>>
    suspend fun search(query: String, limit: Int = 50): List<VocabItem>
    suspend fun findByWord(word: String): VocabItem?

    /** Tap-to-lookup: tries the word as written, then simple base forms (plural, -ed, -ing…). */
    suspend fun lookup(word: String): VocabItem?
    suspend fun getById(id: String): VocabItem?
}

class DefaultVocabRepository @Inject constructor(
    private val dao: VocabDao,
) : VocabRepository {
    override fun observeCount() = dao.observeCount()
    override fun observeTopics() = dao.observeTopics()
    override fun observeByTopic(topic: String) =
        dao.observeByTopic(topic).map { list -> list.map { it.toModel() } }

    override suspend fun search(query: String, limit: Int): List<VocabItem> {
        val fts = VocabSearch.toFtsQuery(query) ?: return emptyList()
        return dao.search(fts, limit).map { it.toModel() }
    }

    override suspend fun findByWord(word: String) = dao.findByWord(word.trim())?.toModel()

    override suspend fun lookup(word: String): VocabItem? =
        WordForms.candidates(word).firstNotNullOfOrNull { dao.findByWord(it) }?.toModel()
    override suspend fun getById(id: String) = dao.getById(id)?.toModel()
}

/** Builds safe FTS4 MATCH expressions from free text typed by the user. */
object VocabSearch {
    /** "hợp đồng" -> "hợp* đồng*"; returns null when nothing searchable remains. */
    fun toFtsQuery(input: String): String? {
        val tokens = input.lowercase()
            .split(Regex("\\s+"))
            .map { token -> token.filter { it.isLetterOrDigit() } }
            .filter { it.isNotEmpty() }
        if (tokens.isEmpty()) return null
        return tokens.joinToString(" ") { "$it*" }
    }
}

// ------------------------------------------------------------------ Grammar, S&W, tests, roadmap

interface GrammarRepository {
    fun observeTopics(): Flow<List<GrammarTopic>>
    suspend fun getTopic(id: String): GrammarTopic?
}

class DefaultGrammarRepository @Inject constructor(
    private val dao: GrammarDao,
) : GrammarRepository {
    override fun observeTopics() = dao.observeAll().map { list -> list.map { it.toModel() } }
    override suspend fun getTopic(id: String) = dao.getById(id)?.toModel()
}

interface SwTaskRepository {
    fun observeBySkill(skill: SwSkill): Flow<List<SwTask>>
    fun observeCount(skill: SwSkill): Flow<Int>
    suspend fun getByTaskRange(skill: SwSkill, fromNo: Int, toNo: Int): List<SwTask>
    suspend fun getTask(id: String): SwTask?

    /** Returns tasks in the same order as [ids]. */
    suspend fun getTasks(ids: List<String>): List<SwTask>
}

class DefaultSwTaskRepository @Inject constructor(
    private val dao: SwTaskDao,
) : SwTaskRepository {
    override fun observeBySkill(skill: SwSkill) =
        dao.observeBySkill(skill).map { list -> list.map { it.toModel() } }

    override fun observeCount(skill: SwSkill) = dao.observeCount(skill)

    override suspend fun getByTaskRange(skill: SwSkill, fromNo: Int, toNo: Int) =
        dao.getByTaskRange(skill, fromNo, toNo).map { it.toModel() }

    override suspend fun getTask(id: String) = dao.getById(id)?.toModel()

    override suspend fun getTasks(ids: List<String>): List<SwTask> {
        val byId = dao.getByIds(ids).associate { it.id to it.toModel() }
        return ids.mapNotNull { byId[it] }
    }
}

interface TestRepository {
    fun observeAllTests(): Flow<List<TestDefinition>>
    fun observeTestsByType(type: TestType): Flow<List<TestDefinition>>
    suspend fun getTest(id: String): TestDefinition?
}

class DefaultTestRepository @Inject constructor(
    private val dao: TestDao,
) : TestRepository {
    // List views don't need item ids; they are loaded with getTest().
    override fun observeAllTests() = dao.observeAllTests().map { list ->
        list.map { TestDefinition(it.id, it.type, it.title, it.durationSec, it.level, emptyList(), it.source) }
    }

    override fun observeTestsByType(type: TestType) = dao.observeTestsByType(type).map { list ->
        list.map { TestDefinition(it.id, it.type, it.title, it.durationSec, it.level, emptyList(), it.source) }
    }

    override suspend fun getTest(id: String) = dao.getTestWithItems(id)?.toModel()
}

interface RoadmapRepository {
    fun observeUnits(): Flow<List<RoadmapUnit>>
    suspend fun getUnit(id: String): RoadmapUnit?
}

class DefaultRoadmapRepository @Inject constructor(
    private val dao: RoadmapDao,
) : RoadmapRepository {
    override fun observeUnits() = dao.observeAll().map { list -> list.map { it.toModel() } }
    override suspend fun getUnit(id: String) = dao.getById(id)?.toModel()
}

interface ContentInfoRepository {
    /** Installed content version, or null before the first seed. */
    fun observeContentVersion(): Flow<Int?>
}

class DefaultContentInfoRepository @Inject constructor(
    private val dao: ContentDao,
) : ContentInfoRepository {
    override fun observeContentVersion() =
        dao.observeMeta(ContentDao.KEY_CONTENT_VERSION).map { it?.toIntOrNull() }
}

/** SQLite's default limit on bound parameters per statement. */
private const val SQLITE_MAX_VARS = 900

/**
 * Keeps only the questions in [questionIds] (groups left empty are dropped). Part 6 groups are
 * kept whole because their blanks [[k]] are numbered by position in the group.
 */
fun List<QuestionGroup>.restrictTo(questionIds: Collection<String>): List<QuestionGroup> {
    val wanted = questionIds.toSet()
    return mapNotNull { group ->
        if (group.part == 6 && group.questions.any { it.id in wanted }) return@mapNotNull group
        val kept = group.questions.filter { it.id in wanted }
        if (kept.isEmpty()) null else group.copy(questions = kept)
    }
}
