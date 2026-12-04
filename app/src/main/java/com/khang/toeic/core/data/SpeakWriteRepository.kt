package com.khang.toeic.core.data

import androidx.room.withTransaction
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.database.entity.DailyStatEntity
import com.khang.toeic.core.database.entity.SwResponseEntity
import com.khang.toeic.core.database.entity.SwTestResultEntity
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.core.model.TestType
import com.khang.toeic.feature.speakwrite.domain.SpeakingMetrics
import com.khang.toeic.feature.speakwrite.domain.SwScoreConverter
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import com.khang.toeic.feature.speakwrite.domain.WritingMetrics
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import java.io.File
import java.time.Clock
import java.time.LocalDate
import javax.inject.Inject

/** A spoken or written answer to one task. */
data class SwResponse(
    val id: Long,
    val taskId: String,
    val resultId: Long?,
    val audioPath: String?,
    val transcript: String?,
    val text: String?,
    val durationMs: Long,
    val speaking: SpeakingMetrics?,
    val writing: WritingMetrics?,
    val selfScore: Int?,
    val createdAt: Long,
)

/** A task in the practice list with the learner's results on it. */
data class SwTaskItem(val task: SwTask, val type: SwTaskType, val attempts: Int, val lastScore: Int?)

data class SwTestResult(
    val id: Long,
    val testId: String,
    val skill: SwSkill,
    val startedAt: Long,
    val finishedAt: Long?,
    val rawScore: Int?,
    val rawMax: Int,
    val scaledScore: Int?,
)

/** A finished full test with its tasks and answers, for self-scoring and review. */
data class SwTestReview(val result: SwTestResult, val items: List<Pair<SwTask, SwResponse?>>) {
    val scored: Boolean get() = items.all { it.second?.selfScore != null }
    val raw: Int get() = items.sumOf { it.second?.selfScore ?: 0 }
}

interface SpeakWriteRepository {
    fun observeTaskItems(skill: SwSkill): Flow<List<SwTaskItem>>
    suspend fun getTask(id: String): SwTask?
    fun observeHistory(taskId: String): Flow<List<SwResponse>>

    suspend fun saveSpeaking(task: SwTask, resultId: Long?, audio: File?, transcript: String?, durationMs: Long, metrics: SpeakingMetrics): Long
    suspend fun saveWriting(task: SwTask, resultId: Long?, text: String, durationMs: Long, metrics: WritingMetrics): Long
    suspend fun setSelfScore(responseId: Long, score: Int?)

    /** Tasks of a full S/W test in order, or null if [testId] is not one. */
    suspend fun getTestTasks(testId: String): Pair<SwSkill, List<SwTask>>?
    suspend fun startTest(testId: String, skill: SwSkill): Long
    suspend fun finishTest(resultId: Long)
    suspend fun discardTest(resultId: Long)
    fun observeTestReview(resultId: Long): Flow<SwTestReview?>

    /** Saves raw and scaled score from the self-scores; returns the scaled score. */
    suspend fun completeScoring(resultId: Long): Int?
    fun observeTestResults(): Flow<List<SwTestResult>>
    suspend fun addStudyTime(ms: Long)
}

class DefaultSpeakWriteRepository @Inject constructor(
    private val db: AppDatabase,
    private val tasks: SwTaskRepository,
    private val tests: TestRepository,
    private val clock: Clock,
) : SpeakWriteRepository {

    private val dao = db.swResponseDao()

    override fun observeTaskItems(skill: SwSkill): Flow<List<SwTaskItem>> =
        combine(tasks.observeBySkill(skill), dao.observeAll()) { list, responses ->
            // A task left blank in a full test is not an attempt.
            val byTask = responses.filter { it.text == null || it.text.isNotBlank() }.groupBy { it.taskId }
            list.sortedWith(compareBy({ it.taskNo }, { it.setId })).map { task ->
                val mine = byTask[task.id].orEmpty()
                SwTaskItem(
                    task = task,
                    type = SwTaskType.of(task.skill, task.taskNo),
                    attempts = mine.size,
                    lastScore = mine.firstOrNull { it.selfScore != null }?.selfScore,
                )
            }
        }

    override suspend fun getTask(id: String): SwTask? = tasks.getTask(id)

    override fun observeHistory(taskId: String): Flow<List<SwResponse>> =
        dao.observeByTask(taskId).map { list -> list.filter { it.text == null || it.text.isNotBlank() }.map { it.toModel() } }

    override suspend fun saveSpeaking(
        task: SwTask,
        resultId: Long?,
        audio: File?,
        transcript: String?,
        durationMs: Long,
        metrics: SpeakingMetrics,
    ): Long = insert(
        SwResponseEntity(
            taskId = task.id,
            attemptId = resultId,
            audioPath = audio?.absolutePath,
            transcript = transcript?.takeIf { it.isNotBlank() },
            durationMs = durationMs,
            localMetrics = JSON.encodeToString(SpeakingMetrics.serializer(), metrics),
            createdAt = clock.millis(),
        ),
    )

    override suspend fun saveWriting(task: SwTask, resultId: Long?, text: String, durationMs: Long, metrics: WritingMetrics): Long =
        insert(
            SwResponseEntity(
                taskId = task.id,
                attemptId = resultId,
                text = text,
                durationMs = durationMs,
                localMetrics = JSON.encodeToString(WritingMetrics.serializer(), metrics),
                createdAt = clock.millis(),
            ),
        )

    private suspend fun insert(entity: SwResponseEntity): Long = db.withTransaction {
        val id = dao.insert(entity)
        val stats = db.dailyStatDao()
        val today = LocalDate.now(clock)
        val stat = stats.get(today) ?: DailyStatEntity(date = today)
        stats.upsert(stat.copy(xp = stat.xp + XP_PER_ANSWER))
        id
    }

    override suspend fun setSelfScore(responseId: Long, score: Int?) {
        val row = dao.getById(responseId) ?: return
        dao.update(row.copy(selfScore = score))
    }

    override suspend fun getTestTasks(testId: String): Pair<SwSkill, List<SwTask>>? {
        val test = tests.getTest(testId) ?: return null
        val skill = when (test.type) {
            TestType.SPEAKING -> SwSkill.SPEAKING
            TestType.WRITING -> SwSkill.WRITING
            else -> return null
        }
        val list = tasks.getTasks(test.items)
        return if (list.isEmpty()) null else skill to list
    }

    override suspend fun startTest(testId: String, skill: SwSkill): Long {
        // A sitting cut short (app killed mid-test) is thrown away, like leaving with Back.
        dao.getUnfinishedResultIds().forEach { discardTest(it) }
        return dao.insertResult(
            SwTestResultEntity(testId = testId, skill = skill, startedAt = clock.millis(), rawMax = SwScoreConverter.rawMax(skill)),
        )
    }

    override suspend fun finishTest(resultId: Long) {
        val row = dao.getResult(resultId) ?: return
        if (row.finishedAt == null) dao.updateResult(row.copy(finishedAt = clock.millis()))
    }

    override suspend fun discardTest(resultId: Long) {
        db.withTransaction {
            dao.getByTestResult(resultId).forEach { r -> r.audioPath?.let { File(it).delete() } }
            dao.deleteByTestResult(resultId)
            dao.deleteResult(resultId)
        }
    }

    override fun observeTestReview(resultId: Long): Flow<SwTestReview?> {
        val testTasks = flow {
            val row = dao.getResult(resultId)
            emit(row?.let { getTestTasks(it.testId)?.second }.orEmpty())
        }
        return combine(dao.observeResult(resultId), dao.observeByTestResult(resultId), testTasks) { row, responses, taskList ->
            row ?: return@combine null
            // Latest answer per task in this sitting.
            // A task left blank in a full test is not an attempt.
            val byTask = responses.filter { it.text == null || it.text.isNotBlank() }.groupBy { it.taskId }.mapValues { (_, rows) -> rows.maxBy { it.id }.toModel() }
            SwTestReview(row.toModel(), taskList.map { it to byTask[it.id] })
        }
    }

    override suspend fun completeScoring(resultId: Long): Int? {
        val row = dao.getResult(resultId) ?: return null
        val responses = dao.getByTestResult(resultId).groupBy { it.taskId }.mapValues { (_, rows) -> rows.maxBy { it.id } }
        val raw = responses.values.sumOf { it.selfScore ?: 0 }
        val scaled = SwScoreConverter.scaled(row.skill, raw)
        dao.updateResult(row.copy(rawScore = raw, scaledScore = scaled, finishedAt = row.finishedAt ?: clock.millis()))
        return scaled
    }

    override fun observeTestResults(): Flow<List<SwTestResult>> =
        dao.observeResults().map { list -> list.map { it.toModel() } }

    override suspend fun addStudyTime(ms: Long) {
        if (ms <= 0) return
        db.withTransaction {
            val stats = db.dailyStatDao()
            val today = LocalDate.now(clock)
            val stat = stats.get(today) ?: DailyStatEntity(date = today)
            stats.upsert(stat.copy(studyMs = stat.studyMs + ms))
        }
    }

    private fun SwResponseEntity.toModel(): SwResponse {
        val metrics = localMetrics
        return SwResponse(
            id = id,
            taskId = taskId,
            resultId = attemptId,
            audioPath = audioPath,
            transcript = transcript,
            text = text,
            durationMs = durationMs,
            speaking = if (text == null && metrics != null) runCatching { JSON.decodeFromString(SpeakingMetrics.serializer(), metrics) }.getOrNull() else null,
            writing = if (text != null && metrics != null) runCatching { JSON.decodeFromString(WritingMetrics.serializer(), metrics) }.getOrNull() else null,
            selfScore = selfScore,
            createdAt = createdAt,
        )
    }

    private fun SwTestResultEntity.toModel() = SwTestResult(id, testId, skill, startedAt, finishedAt, rawScore, rawMax, scaledScore)

    private companion object {
        const val XP_PER_ANSWER = 2
        val JSON = Json { ignoreUnknownKeys = true }
    }
}
