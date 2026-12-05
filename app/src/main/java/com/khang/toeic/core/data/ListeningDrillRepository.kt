package com.khang.toeic.core.data

import androidx.room.withTransaction
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.entity.DailyStatEntity
import com.khang.toeic.core.database.entity.DictationLogEntity
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.ContentUsage
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.feature.listening.domain.DrillSentence
import com.khang.toeic.feature.listening.domain.DrillSentences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

/** A Listening group offered for dictation / shadowing, with the learner's results on it. */
data class DrillGroup(
    val group: QuestionGroup,
    val sentenceCount: Int,
    val preview: String,
    /** Average of the latest result per sentence, 0..1; null when never done in this mode. */
    val dictationAccuracy: Float?,
    val shadowingAccuracy: Float?,
)

data class DrillLesson(val group: QuestionGroup, val sentences: List<DrillSentence>)

/** One result of one sentence, newest first in [ListeningDrillRepository.observeHistory]. */
data class DrillResult(val sentenceIndex: Int, val text: String, val accuracy: Float, val createdAt: Long)

interface ListeningDrillRepository {
    fun observeGroups(): Flow<List<DrillGroup>>
    suspend fun getLesson(groupId: String): DrillLesson?
    fun observeHistory(groupId: String, mode: DrillMode): Flow<List<DrillResult>>
    suspend fun saveResult(groupId: String, sentenceIndex: Int, mode: DrillMode, text: String, accuracy: Float)
    suspend fun addStudyTime(ms: Long)
}

class DefaultListeningDrillRepository @Inject constructor(
    private val db: AppDatabase,
    private val questions: QuestionRepository,
    private val preferences: UserPreferencesRepository,
    private val clock: Clock,
) : ListeningDrillRepository {

    private val dao = db.dictationDao()

    override fun observeGroups(): Flow<List<DrillGroup>> {
        // Practice items only: test and placement transcripts must stay unseen.
        val groups = combine((1..4).map { questions.observeGroupsByPart(it) }) { parts ->
            parts.flatMap { it }.filter { it.usage == ContentUsage.PRACTICE }
        }
        return combine(groups, dao.observeAll(), preferences.userPreferences.map { it.preferredAccent }) { list, logs, accent ->
            val byGroup = logs.groupBy { it.groupId }
            list.mapNotNull { group ->
                val sentences = DrillSentences.of(group, accent)
                if (sentences.isEmpty()) return@mapNotNull null
                val mine = byGroup[group.id].orEmpty()
                DrillGroup(
                    group = group,
                    sentenceCount = sentences.size,
                    preview = sentences.first().text,
                    dictationAccuracy = averageLatest(mine, DrillMode.DICTATION, sentences.size),
                    shadowingAccuracy = averageLatest(mine, DrillMode.SHADOWING, sentences.size),
                )
            }
        }
    }

    override suspend fun getLesson(groupId: String): DrillLesson? {
        val group = questions.getGroup(groupId) ?: return null
        val accent = preferences.userPreferences.first().preferredAccent
        return DrillLesson(group, DrillSentences.of(group, accent))
    }

    override fun observeHistory(groupId: String, mode: DrillMode): Flow<List<DrillResult>> =
        dao.observeByGroup(groupId).map { logs ->
            logs.filter { it.mode == mode }.map { DrillResult(it.sentenceIndex, it.userText, it.accuracy, it.createdAt) }
        }

    override suspend fun saveResult(groupId: String, sentenceIndex: Int, mode: DrillMode, text: String, accuracy: Float) {
        db.withTransaction {
            dao.insert(
                DictationLogEntity(
                    groupId = groupId,
                    sentenceIndex = sentenceIndex,
                    userText = text,
                    accuracy = accuracy.coerceIn(0f, 1f),
                    createdAt = clock.millis(),
                    mode = mode,
                ),
            )
            val stats = db.dailyStatDao()
            val today = LocalDate.now(clock)
            val stat = stats.get(today) ?: DailyStatEntity(date = today)
            stats.upsert(stat.copy(xp = stat.xp + XP_PER_SENTENCE))
        }
    }

    override suspend fun addStudyTime(ms: Long) {
        if (ms <= 0) return
        db.withTransaction {
            val stats = db.dailyStatDao()
            val today = LocalDate.now(clock)
            val stat = stats.get(today) ?: DailyStatEntity(date = today)
            stats.upsert(stat.copy(studyMs = stat.studyMs + ms))
        }
    }

    /** Average over all sentences of the latest result; sentences never done count as 0. */
    private fun averageLatest(logs: List<DictationLogEntity>, mode: DrillMode, sentenceCount: Int): Float? {
        val latest = logs.filter { it.mode == mode && it.sentenceIndex < sentenceCount }
            .groupBy { it.sentenceIndex }
            .mapValues { (_, rows) -> rows.maxWith(compareBy({ it.createdAt }, { it.id })).accuracy }
        if (latest.isEmpty()) return null
        return latest.values.sum() / sentenceCount
    }

    private companion object {
        const val XP_PER_SENTENCE = 1
    }
}
