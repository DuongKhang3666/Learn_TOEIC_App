package com.khang.toeic.core.data

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.khang.toeic.core.content.AssetContentSource
import com.khang.toeic.core.content.ContentLoader
import com.khang.toeic.core.content.ContentSeeder
import com.khang.toeic.core.content.ContentValidator
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.feature.speakwrite.domain.SpeakingMetrics
import com.khang.toeic.feature.speakwrite.domain.SwScoreConverter
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import com.khang.toeic.feature.speakwrite.domain.WritingAnalyzer
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset

@RunWith(AndroidJUnit4::class)
class SpeakWriteRepositoryTest {

    private lateinit var db: AppDatabase
    private lateinit var repo: DefaultSpeakWriteRepository
    private val clock = Clock.fixed(Instant.parse("2026-12-05T08:00:00Z"), ZoneOffset.UTC)

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator()).ensureSeeded()
        repo = DefaultSpeakWriteRepository(db, DefaultSwTaskRepository(db.swTaskDao()), DefaultTestRepository(db.testDao()), clock)
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun practiceAnswerIsSavedWithMetricsAndSelfScore() = runTest {
        val task = repo.getTask("wr_s1_q01")!!
        val text = "The man is riding a bicycle."
        val id = repo.saveWriting(task, null, text, 30_000, WritingAnalyzer.metrics(text, task.requiredWords, true))
        repo.setSelfScore(id, 3)

        val history = repo.observeHistory(task.id).first()
        assertEquals(1, history.size)
        assertEquals(3, history.single().selfScore)
        assertTrue(history.single().writing!!.sentenceCheck!!.passed)

        val item = repo.observeTaskItems(SwSkill.WRITING).first().first { it.task.id == task.id }
        assertEquals(1, item.attempts)
        assertEquals(3, item.lastScore)
        assertEquals(SwTaskType.WRITE_SENTENCE, item.type)
        // XP for the answer.
        assertEquals(2, db.dailyStatDao().get(java.time.LocalDate.now(clock))!!.xp)
        assertEquals(1, db.swResponseDao().observeCountSince(0).first().single { it.skill == SwSkill.WRITING }.count)
    }

    @Test
    fun fullSpeakingTestIsScoredFromSelfScores() = runTest {
        val (skill, tasks) = repo.getTestTasks("speaking_set1")!!
        assertEquals(SwSkill.SPEAKING, skill)
        assertEquals(11, tasks.size)

        val resultId = repo.startTest("speaking_set1", skill)
        tasks.forEach { repo.saveSpeaking(it, resultId, null, "hello there", 10_000, SpeakingMetrics(2, 12)) }
        repo.finishTest(resultId)

        var review = repo.observeTestReview(resultId).first()!!
        assertEquals(11, review.items.size)
        assertFalse(review.scored)
        review.items.forEach { (task, response) ->
            repo.setSelfScore(response!!.id, SwTaskType.of(task.skill, task.taskNo).maxScore - 1)
        }
        review = repo.observeTestReview(resultId).first()!!
        assertTrue(review.scored)
        assertEquals(35 - 11, review.raw)

        val scaled = repo.completeScoring(resultId)
        assertEquals(SwScoreConverter.scaled(SwSkill.SPEAKING, 24), scaled)
        val result = repo.observeTestResults().first().single()
        assertEquals(24, result.rawScore)
        assertEquals(scaled, result.scaledScore)
    }

    @Test
    fun discardedTestLeavesNothing() = runTest {
        val (skill, tasks) = repo.getTestTasks("writing_set1")!!
        val resultId = repo.startTest("writing_set1", skill)
        repo.saveWriting(tasks.first(), resultId, "A man.", 1_000, WritingAnalyzer.metrics("A man.", tasks.first().requiredWords, true))
        repo.discardTest(resultId)
        assertNull(repo.observeTestReview(resultId).first())
        assertTrue(repo.observeHistory(tasks.first().id).first().isEmpty())
        assertNotNull(repo.getTestTasks("writing_set1"))
    }
}
