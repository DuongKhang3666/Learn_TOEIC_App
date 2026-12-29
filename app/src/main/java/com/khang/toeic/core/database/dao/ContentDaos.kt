package com.khang.toeic.core.database.dao

import androidx.room.Dao
import androidx.room.Embedded
import androidx.room.Query
import androidx.room.Relation
import androidx.room.Transaction
import androidx.room.Upsert
import com.khang.toeic.core.database.entity.ContentMetaEntity
import com.khang.toeic.core.database.entity.GrammarTopicEntity
import com.khang.toeic.core.database.entity.QuestionEntity
import com.khang.toeic.core.database.entity.QuestionGroupEntity
import com.khang.toeic.core.database.entity.RoadmapUnitEntity
import com.khang.toeic.core.database.entity.SwTaskEntity
import com.khang.toeic.core.database.entity.TestEntity
import com.khang.toeic.core.database.entity.TestItemEntity
import com.khang.toeic.core.database.entity.VocabEntity
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.TestType
import kotlinx.coroutines.flow.Flow

data class GroupWithQuestions(
    @Embedded val group: QuestionGroupEntity,
    @Relation(parentColumn = "id", entityColumn = "groupId")
    val questions: List<QuestionEntity>,
)

data class TestWithItems(
    @Embedded val test: TestEntity,
    @Relation(parentColumn = "id", entityColumn = "testId")
    val items: List<TestItemEntity>,
)

/** Which group a question belongs to. */
data class QuestionGroupRef(val id: String, val groupId: String)

data class PartCount(val part: Int, val count: Int)

data class TopicCount(val topic: String, val count: Int)

data class SkillCount(val skillTag: String, val count: Int)

/** Everything that goes into the content tables in one reseed. */
data class ContentRows(
    val groups: List<QuestionGroupEntity>,
    val questions: List<QuestionEntity>,
    val tests: List<TestEntity>,
    val testItems: List<TestItemEntity>,
    val vocab: List<VocabEntity>,
    val grammar: List<GrammarTopicEntity>,
    val swTasks: List<SwTaskEntity>,
    val units: List<RoadmapUnitEntity>,
)

/** Writes bundled content. Imported content (source = IMPORTED) is never touched here. */
@Dao
abstract class ContentDao {

    @Upsert abstract suspend fun upsertGroups(items: List<QuestionGroupEntity>)
    @Upsert abstract suspend fun upsertQuestions(items: List<QuestionEntity>)
    @Upsert abstract suspend fun upsertTests(items: List<TestEntity>)
    @Upsert abstract suspend fun upsertTestItems(items: List<TestItemEntity>)
    @Upsert abstract suspend fun upsertVocab(items: List<VocabEntity>)
    @Upsert abstract suspend fun upsertGrammar(items: List<GrammarTopicEntity>)
    @Upsert abstract suspend fun upsertSwTasks(items: List<SwTaskEntity>)
    @Upsert abstract suspend fun upsertUnits(items: List<RoadmapUnitEntity>)
    @Upsert abstract suspend fun putMeta(item: ContentMetaEntity)

    @Query("SELECT value FROM content_meta WHERE `key` = :key")
    abstract suspend fun getMeta(key: String): String?

    @Query("SELECT value FROM content_meta WHERE `key` = :key")
    abstract fun observeMeta(key: String): Flow<String?>

    // Questions and test items go away through ON DELETE CASCADE.
    @Query("DELETE FROM question_group WHERE source != 'IMPORTED'")
    abstract suspend fun deleteBundledGroups()

    @Query("DELETE FROM test WHERE source != 'IMPORTED'")
    abstract suspend fun deleteBundledTests()

    @Query("DELETE FROM vocab WHERE source != 'IMPORTED'")
    abstract suspend fun deleteBundledVocab()

    @Query("DELETE FROM grammar_topic WHERE source != 'IMPORTED'")
    abstract suspend fun deleteBundledGrammar()

    @Query("DELETE FROM sw_task WHERE source != 'IMPORTED'")
    abstract suspend fun deleteBundledSwTasks()

    @Query("DELETE FROM roadmap_unit WHERE source != 'IMPORTED'")
    abstract suspend fun deleteBundledUnits()

    /** Atomically swaps bundled content for a new version; progress tables are not touched. */
    @Transaction
    open suspend fun replaceBundledContent(rows: ContentRows, version: Int) {
        deleteBundledGroups()
        deleteBundledTests()
        deleteBundledVocab()
        deleteBundledGrammar()
        deleteBundledSwTasks()
        deleteBundledUnits()
        upsertGroups(rows.groups)
        upsertQuestions(rows.questions)
        upsertTests(rows.tests)
        upsertTestItems(rows.testItems)
        upsertVocab(rows.vocab)
        upsertGrammar(rows.grammar)
        upsertSwTasks(rows.swTasks)
        upsertUnits(rows.units)
        putMeta(ContentMetaEntity(KEY_CONTENT_VERSION, version.toString()))
        putMeta(ContentMetaEntity(KEY_SEEDED_AT, System.currentTimeMillis().toString()))
    }

    companion object {
        const val KEY_CONTENT_VERSION = "content_version"
        const val KEY_SEEDED_AT = "seeded_at"
    }
}

@Dao
interface QuestionDao {
    @Query("SELECT stem, options, answer FROM question WHERE stem LIKE '%' || :word || '%' OR options LIKE '%' || :word || '%' LIMIT 80")
    suspend fun findStemsMentioning(word: String): List<StemRow>


    @Transaction
    @Query("SELECT * FROM question_group WHERE part = :part ORDER BY id")
    fun observeGroupsByPart(part: Int): Flow<List<GroupWithQuestions>>

    @Transaction
    @Query("SELECT * FROM question_group WHERE part = :part AND usage = 'PRACTICE' ORDER BY id")
    suspend fun getPracticeGroups(part: Int): List<GroupWithQuestions>

    /** Practice questions per skill tag (grammar topics show how many exercises they have). */
    @Query(
        "SELECT q.skillTag AS skillTag, COUNT(*) AS count FROM question q " +
            "JOIN question_group g ON g.id = q.groupId " +
            "WHERE g.usage = 'PRACTICE' AND q.skillTag IS NOT NULL GROUP BY q.skillTag",
    )
    fun observePracticeCountBySkill(): Flow<List<SkillCount>>

    @Transaction
    @Query("SELECT * FROM question_group WHERE id = :id")
    suspend fun getGroup(id: String): GroupWithQuestions?

    @Transaction
    @Query("SELECT * FROM question_group WHERE id IN (:ids)")
    suspend fun getGroups(ids: List<String>): List<GroupWithQuestions>

    @Query("SELECT * FROM question WHERE id = :id")
    suspend fun getQuestion(id: String): QuestionEntity?

    @Query("SELECT * FROM question WHERE id IN (:ids)")
    suspend fun getQuestions(ids: List<String>): List<QuestionEntity>

    @Query("SELECT id, groupId FROM question WHERE id IN (:ids)")
    suspend fun getGroupRefs(ids: List<String>): List<QuestionGroupRef>

    @Query("SELECT * FROM question WHERE skillTag = :skillTag ORDER BY difficulty, id")
    suspend fun getQuestionsBySkillTag(skillTag: String): List<QuestionEntity>

    @Query("SELECT part, COUNT(*) AS count FROM question GROUP BY part ORDER BY part")
    fun observeQuestionCountByPart(): Flow<List<PartCount>>

    @Query("SELECT COUNT(*) FROM question_group")
    fun observeGroupCount(): Flow<Int>
}

@Dao
interface TestDao {

    @Query("SELECT * FROM test WHERE type = :type ORDER BY id")
    fun observeTestsByType(type: TestType): Flow<List<TestEntity>>

    @Query("SELECT * FROM test ORDER BY type, id")
    fun observeAllTests(): Flow<List<TestEntity>>

    @Transaction
    @Query("SELECT * FROM test WHERE id = :id")
    suspend fun getTestWithItems(id: String): TestWithItems?
}

@Dao
interface VocabDao {

    @Upsert suspend fun upsertVocab(items: List<VocabEntity>)

    @Query("DELETE FROM vocab WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("SELECT * FROM vocab WHERE word = :word COLLATE NOCASE ORDER BY level")
    suspend fun getByWord(word: String): List<VocabEntity>

    @Query("SELECT * FROM vocab WHERE id = :id")
    suspend fun getById(id: String): VocabEntity?

    @Query("SELECT * FROM vocab WHERE id IN (:ids)")
    suspend fun getByIds(ids: List<String>): List<VocabEntity>

    @Query("SELECT * FROM vocab WHERE topic = :topic ORDER BY level, word")
    fun observeByTopic(topic: String): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocab WHERE level = :level ORDER BY topic, word")
    fun observeByLevel(level: Int): Flow<List<VocabEntity>>

    @Query("SELECT topic, COUNT(*) AS count FROM vocab GROUP BY topic ORDER BY topic")
    fun observeTopics(): Flow<List<TopicCount>>

    @Query("SELECT COUNT(*) FROM vocab")
    fun observeCount(): Flow<Int>

    @Query("SELECT * FROM vocab ORDER BY word COLLATE NOCASE")
    fun observeAll(): Flow<List<VocabEntity>>

    @Query("SELECT * FROM vocab WHERE topic = :topic ORDER BY level, word")
    suspend fun getByTopic(topic: String): List<VocabEntity>

    /** Words never studied (no SRS card), easiest first. */
    @Query("SELECT * FROM vocab WHERE id NOT IN (SELECT vocabId FROM vocab_card) ORDER BY level, topic, word LIMIT :limit")
    suspend fun getUnstarted(limit: Int): List<VocabEntity>

    @Query("SELECT COUNT(*) FROM vocab WHERE id NOT IN (SELECT vocabId FROM vocab_card)")
    fun observeUnstartedCount(): Flow<Int>

    /** [ftsQuery] is an FTS4 MATCH expression, e.g. `contract*`. */
    @Query(
        """
        SELECT vocab.* FROM vocab
        JOIN vocab_fts ON vocab.rowid = vocab_fts.rowid
        WHERE vocab_fts MATCH :ftsQuery
        ORDER BY vocab.word
        LIMIT :limit
        """,
    )
    suspend fun search(ftsQuery: String, limit: Int = 50): List<VocabEntity>

    /** Exact (case-insensitive) word lookup, used by tap-to-lookup. */
    @Query("SELECT * FROM vocab WHERE word = :word COLLATE NOCASE LIMIT 1")
    suspend fun findByWord(word: String): VocabEntity?
}

@Dao
interface GrammarDao {

    @Query("SELECT * FROM grammar_topic ORDER BY level, `order`")
    fun observeAll(): Flow<List<GrammarTopicEntity>>

    @Query("SELECT * FROM grammar_topic WHERE id = :id")
    suspend fun getById(id: String): GrammarTopicEntity?
}

@Dao
interface SwTaskDao {

    @Query("SELECT * FROM sw_task WHERE skill = :skill ORDER BY setId, taskNo")
    fun observeBySkill(skill: SwSkill): Flow<List<SwTaskEntity>>

    @Query("SELECT * FROM sw_task WHERE skill = :skill AND taskNo BETWEEN :fromNo AND :toNo ORDER BY setId, taskNo")
    suspend fun getByTaskRange(skill: SwSkill, fromNo: Int, toNo: Int): List<SwTaskEntity>

    @Query("SELECT * FROM sw_task WHERE setId = :setId ORDER BY skill, taskNo")
    suspend fun getBySet(setId: String): List<SwTaskEntity>

    @Query("SELECT * FROM sw_task WHERE id = :id")
    suspend fun getById(id: String): SwTaskEntity?

    @Query("SELECT * FROM sw_task WHERE id IN (:ids)")
    suspend fun getByIds(ids: List<String>): List<SwTaskEntity>

    @Query("SELECT COUNT(*) FROM sw_task WHERE skill = :skill")
    fun observeCount(skill: SwSkill): Flow<Int>
}

@Dao
interface RoadmapDao {

    @Query("SELECT * FROM roadmap_unit ORDER BY level, `order`")
    fun observeAll(): Flow<List<RoadmapUnitEntity>>

    @Query("SELECT * FROM roadmap_unit WHERE id = :id")
    suspend fun getById(id: String): RoadmapUnitEntity?
}

data class StemRow(val stem: String?, val options: List<String>, val answer: Int)
