package com.khang.toeic.core.data

import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.dao.PartCount
import com.khang.toeic.core.database.dao.SkillAccuracy
import com.khang.toeic.core.database.entity.BookmarkEntity
import com.khang.toeic.core.database.entity.VocabCardEntity
import com.khang.toeic.core.model.BookmarkType
import com.khang.toeic.core.model.CardOrigin
import com.khang.toeic.core.model.MistakeStatus
import com.khang.toeic.core.model.QuestionGroup
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Clock
import javax.inject.Inject

/** One question in the mistake notebook, with enough context to list and group it. */
data class MistakeItem(
    val questionId: String,
    val groupId: String,
    val part: Int,
    val preview: String,
    val skillTag: String?,
    val trapTag: String?,
    val wrongCount: Int,
    val correctStreak: Int,
    val lastWrongAt: Long,
    val status: MistakeStatus,
    val nextReviewAt: Long = 0,
)

/** Short text identifying a question: its stem, else the start of the audio script / scene. */
internal fun QuestionGroup.previewOf(questionId: String): String {
    val question = questions.firstOrNull { it.id == questionId }
    val text = question?.stem
        ?: transcript.firstOrNull()?.text
        ?: imageDescription
        ?: passages.firstOrNull()?.text
        ?: ""
    return text.replace(Regex("\\[\\[\\d+]]"), "___").replace(Regex("-{3,}"), "____").replace(Regex("\\s+"), " ").trim()
}

interface MistakeRepository {
    fun observeMistakes(includeFixed: Boolean): Flow<List<MistakeItem>>
    fun observeOpenCount(): Flow<Int>

    /** Open mistakes, most recent first. */
    suspend fun getOpenIds(): List<String>

    /** Open mistakes due for review now, most overdue first. */
    suspend fun getDueIds(): List<String>

    /** Number of open mistakes due now (re-evaluated when the table changes). */
    fun observeDueCount(): Flow<Int>
}

class DefaultMistakeRepository @Inject constructor(
    db: AppDatabase,
    private val questions: QuestionRepository,
    private val clock: Clock,
) : MistakeRepository {

    private val dao = db.mistakeDao()

    override fun observeMistakes(includeFixed: Boolean): Flow<List<MistakeItem>> = dao.observeAll().map { all ->
        val mistakes = if (includeFixed) all else all.filter { it.status == MistakeStatus.OPEN }
        val groups = questions.getGroupsForQuestions(mistakes.map { it.questionId })
        val groupOf = groups.flatMap { g -> g.questions.map { it.id to g } }.toMap()
        mistakes.mapNotNull { m ->
            val group = groupOf[m.questionId] ?: return@mapNotNull null // content removed
            val question = group.questions.first { it.id == m.questionId }
            MistakeItem(
                questionId = m.questionId,
                groupId = group.id,
                part = group.part,
                preview = group.previewOf(m.questionId),
                skillTag = question.skillTag,
                trapTag = question.trapTag,
                wrongCount = m.wrongCount,
                correctStreak = m.correctStreak,
                lastWrongAt = m.lastWrongAt,
                status = m.status,
                nextReviewAt = m.nextReviewAt,
            )
        }
    }

    override fun observeOpenCount() = dao.observeOpenCount()

    override suspend fun getOpenIds() = dao.getOpenIds()

    override suspend fun getDueIds() = dao.getDueIds(clock.millis())

    override fun observeDueCount(): Flow<Int> = dao.observeDueCount(clock.millis())
}

data class QuestionBookmark(
    val questionId: String,
    val groupId: String,
    val part: Int,
    val preview: String,
    val note: String?,
    val createdAt: Long,
)

interface BookmarkRepository {
    fun observeQuestionBookmarks(): Flow<List<QuestionBookmark>>
    fun observeBookmarkedQuestionIds(): Flow<Set<String>>
    fun observeQuestionCount(): Flow<Int>
    suspend fun getQuestionNote(questionId: String): String?

    /** Bookmarks the question (keeping its original date) and sets the note; blank note = none. */
    suspend fun setQuestionBookmark(questionId: String, note: String?)
    suspend fun removeQuestionBookmark(questionId: String)
}

class DefaultBookmarkRepository @Inject constructor(
    db: AppDatabase,
    private val questions: QuestionRepository,
    private val clock: Clock,
) : BookmarkRepository {

    private val dao = db.bookmarkDao()

    override fun observeQuestionBookmarks(): Flow<List<QuestionBookmark>> =
        dao.observeByType(BookmarkType.QUESTION).map { bookmarks ->
            val groups = questions.getGroupsForQuestions(bookmarks.map { it.itemId })
            val groupOf = groups.flatMap { g -> g.questions.map { it.id to g } }.toMap()
            bookmarks.mapNotNull { b ->
                val group = groupOf[b.itemId] ?: return@mapNotNull null
                QuestionBookmark(b.itemId, group.id, group.part, group.previewOf(b.itemId), b.note, b.createdAt)
            }
        }

    override fun observeBookmarkedQuestionIds(): Flow<Set<String>> =
        dao.observeByType(BookmarkType.QUESTION).map { list -> list.mapTo(HashSet()) { it.itemId } }

    override fun observeQuestionCount() = dao.observeCount(BookmarkType.QUESTION)

    override suspend fun getQuestionNote(questionId: String) = dao.get(BookmarkType.QUESTION, questionId)?.note

    override suspend fun setQuestionBookmark(questionId: String, note: String?) {
        val existing = dao.get(BookmarkType.QUESTION, questionId)
        dao.upsert(
            BookmarkEntity(
                id = existing?.id ?: 0,
                itemType = BookmarkType.QUESTION,
                itemId = questionId,
                note = note?.trim()?.takeIf { it.isNotEmpty() },
                createdAt = existing?.createdAt ?: clock.millis(),
            ),
        )
    }

    override suspend fun removeQuestionBookmark(questionId: String) = dao.delete(BookmarkType.QUESTION, questionId)
}

/** The personal word notebook = SRS cards (reviewed in GĐ4). */
interface VocabNotebookRepository {
    fun observeInNotebook(vocabId: String): Flow<Boolean>

    /** Adds the word as a new card due now; no-op if it already has a card. Returns true if added. */
    suspend fun add(vocabId: String): Boolean
}

class DefaultVocabNotebookRepository @Inject constructor(
    db: AppDatabase,
    private val clock: Clock,
) : VocabNotebookRepository {

    private val dao = db.vocabCardDao()

    override fun observeInNotebook(vocabId: String) = dao.observeExists(vocabId)

    override suspend fun add(vocabId: String): Boolean {
        if (dao.get(vocabId) != null) return false
        val now = clock.millis()
        dao.upsert(VocabCardEntity(vocabId = vocabId, dueAt = now, origin = CardOrigin.USER, addedAt = now))
        return true
    }
}

/** Counts for the practice hub ("đã làm x / y câu" per Part). */
interface PracticeStatsRepository {
    fun observeAnsweredCountByPart(): Flow<List<PartCount>>
    suspend fun getAnsweredQuestionIds(): Set<String>
    fun observeAccuracyBySkill(): Flow<Map<String, SkillAccuracy>>
    fun observeAccuracyByTrap(): Flow<Map<String, SkillAccuracy>>
    fun observePace(since: Long): Flow<List<com.khang.toeic.core.database.dao.PaceRow>>
    fun observePracticeCountBySkill(): Flow<Map<String, Int>>
}

class DefaultPracticeStatsRepository @Inject constructor(db: AppDatabase) : PracticeStatsRepository {
    private val dao = db.attemptDao()
    private val questions = db.questionDao()
    override fun observeAnsweredCountByPart() = dao.observeAnsweredCountByPart()
    override suspend fun getAnsweredQuestionIds() = dao.getAnsweredQuestionIds().toSet()
    override fun observeAccuracyBySkill() = dao.observeAccuracyBySkill().map { list -> list.associateBy { it.skillTag } }
    override fun observePace(since: Long) = dao.observePaceByPartWeek(since)
    override fun observeAccuracyByTrap() = dao.observeAccuracyByTrap().map { list -> list.associateBy { it.skillTag } }
    override fun observePracticeCountBySkill() =
        questions.observePracticeCountBySkill().map { list -> list.associate { it.skillTag to it.count } }
}
