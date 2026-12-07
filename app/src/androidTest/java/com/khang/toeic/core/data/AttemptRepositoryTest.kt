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
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.AttemptStatus
import com.khang.toeic.core.model.MistakeStatus
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SessionMode
import com.khang.toeic.core.scoring.AttemptScorer
import com.khang.toeic.core.scoring.ScoringMethod
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.ZoneOffset

@RunWith(AndroidJUnit4::class)
class AttemptRepositoryTest {

    private class MutableClock(var now: Instant) : Clock() {
        override fun getZone(): ZoneId = ZoneOffset.UTC
        override fun withZone(zone: ZoneId?): Clock = this
        override fun instant(): Instant = now
    }

    private lateinit var db: AppDatabase
    private lateinit var clock: MutableClock
    private lateinit var repo: DefaultAttemptRepository
    private lateinit var questions: DefaultQuestionRepository
    private lateinit var groups: List<QuestionGroup>

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator()).ensureSeeded()
        clock = MutableClock(Instant.parse("2026-12-01T08:00:00Z"))
        repo = DefaultAttemptRepository(db, clock)
        questions = DefaultQuestionRepository(db.questionDao())
        val test = DefaultTestRepository(db.testDao()).getTest("placement_1")!!
        groups = questions.getGroups(test.items)
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun startSaveAndResume_restoresSameOrderAndAnswers() = runTest {
        val id = repo.start("placement_1", AttemptKind.PLACEMENT, SessionMode.EXAM, groups)
        val first = groups.first().questions.first()
        repo.saveAnswer(id, AttemptAnswer(first.id, 1, first.answer == 1, 4_000, flagged = true))
        repo.saveAnswer(id, AttemptAnswer(first.id, first.answer, true, 6_000, flagged = false))
        repo.saveProgress(id, currentIndex = 3, elapsedMs = 90_000, interrupted = true)

        val inProgress = repo.observeInProgress().first()!!
        assertEquals(id, inProgress.id)
        assertEquals(3, inProgress.currentIndex)
        assertEquals(90_000, inProgress.elapsedMs)
        assertTrue(inProgress.interrupted)
        assertEquals(SessionMode.EXAM, inProgress.mode)

        val resumed = questions.getGroupsForQuestions(inProgress.questionIds)
        assertEquals(groups.map { it.id }, resumed.map { it.id })
        val answers = repo.getAnswers(id)
        assertEquals(1, answers.size)
        assertEquals(first.answer, answers.single().selectedIndex)
    }

    @Test
    fun finish_storesScoreMistakesAndDailyStat() = runTest {
        val id = repo.start("placement_1", AttemptKind.PLACEMENT, SessionMode.EXAM, groups)
        val all = groups.flatMap { it.questions }
        // Right on even positions, wrong on odd ones, last question left blank.
        val chosen = all.mapIndexed { i, q ->
            q.id to when {
                i == all.lastIndex -> null
                i % 2 == 0 -> q.answer
                else -> (q.answer + 1) % q.options.size
            }
        }.toMap()
        chosen.forEach { (qid, sel) ->
            if (sel != null) {
                val q = all.first { it.id == qid }
                repo.saveAnswer(id, AttemptAnswer(qid, sel, sel == q.answer, 1_000, false))
            }
        }
        val score = AttemptScorer.score(groups, chosen, ScoringMethod.IRT)
        val finished = repo.finish(id, elapsedMs = 600_000, score = score)

        assertEquals(AttemptStatus.DONE, finished.status)
        assertEquals(score.total!!.score, finished.total!!.score)
        assertEquals(score.listening!!.correct, finished.listeningRaw)
        assertNull(repo.observeInProgress().first())
        assertEquals(1, repo.observeFinished().first().size)

        val wrongCount = all.indices.count { it % 2 == 1 && it != all.lastIndex }
        assertEquals(wrongCount, db.mistakeDao().observeOpenCount().first())
        val stat = db.dailyStatDao().get(LocalDate.of(2026, 12, 1))!!
        assertEquals(all.size - 1, stat.questions)
        assertEquals(600_000, stat.studyMs)
    }

    @Test
    fun mistakeIsFixedAfterThreeCorrectReviewsOnDueDays() = runTest {
        val q = groups.first().questions.first()
        val wrong = (q.answer + 1) % q.options.size

        suspend fun answerOnce(selected: Int) {
            val id = repo.start(null, AttemptKind.PRACTICE, SessionMode.PRACTICE, listOf(groups.first()))
            repo.saveAnswer(id, AttemptAnswer(q.id, selected, selected == q.answer, 1_000, false))
            repo.finish(id, 1_000, null)
        }

        answerOnce(wrong)
        assertEquals(MistakeStatus.OPEN, db.mistakeDao().get(q.id)!!.status)
        assertEquals(0, db.mistakeDao().getDueIds(clock.millis()).size) // due tomorrow

        answerOnce(q.answer) // not due yet: does not count
        assertEquals(0, db.mistakeDao().get(q.id)!!.correctStreak)

        clock.now = clock.now.plus(Duration.ofDays(1))
        assertEquals(listOf(q.id), db.mistakeDao().getDueIds(clock.millis()))
        answerOnce(q.answer)
        answerOnce(q.answer) // same day: does not count twice
        assertEquals(1, db.mistakeDao().get(q.id)!!.correctStreak)

        clock.now = clock.now.plus(Duration.ofDays(2))
        answerOnce(q.answer) // 2 days later but interval is 3: not counted
        assertEquals(1, db.mistakeDao().get(q.id)!!.correctStreak)

        clock.now = clock.now.plus(Duration.ofDays(1))
        answerOnce(q.answer)
        assertEquals(2, db.mistakeDao().get(q.id)!!.correctStreak)

        clock.now = clock.now.plus(Duration.ofDays(7))
        answerOnce(q.answer)
        val fixed = db.mistakeDao().get(q.id)
        assertNotNull(fixed)
        assertEquals(MistakeStatus.FIXED, fixed!!.status)

        // Getting it wrong again reopens it.
        answerOnce(wrong)
        val reopened = db.mistakeDao().get(q.id)!!
        assertEquals(MistakeStatus.OPEN, reopened.status)
        assertEquals(2, reopened.wrongCount)
        assertEquals(0, reopened.correctStreak)
    }

    @Test
    fun practiceAnswers_updateNotebookImmediately_withoutDoubleCountOnFinish() = runTest {
        val group = groups.first()
        val q1 = group.questions[0]
        val wrong = (q1.answer + 1) % q1.options.size
        val id = repo.start(null, AttemptKind.PRACTICE, SessionMode.PRACTICE, listOf(group))

        repo.saveAnswer(id, AttemptAnswer(q1.id, wrong, false, 1_000, false))
        // Re-saving (e.g. flag toggle) must not count the answer again.
        repo.saveAnswer(id, AttemptAnswer(q1.id, wrong, false, 1_000, true))
        assertEquals(MistakeStatus.OPEN, db.mistakeDao().get(q1.id)!!.status)
        assertEquals(1, db.mistakeDao().get(q1.id)!!.wrongCount)
        val today = LocalDate.of(2026, 12, 1)
        assertEquals(1, db.dailyStatDao().get(today)!!.questions)

        repo.finish(id, elapsedMs = 30_000, score = null)
        val stat = db.dailyStatDao().get(today)!!
        assertEquals(1, stat.questions)
        assertEquals(0, stat.correct)
        assertEquals(30_000, stat.studyMs)
        assertEquals(1, db.mistakeDao().get(q1.id)!!.wrongCount)

        val mistakes = DefaultMistakeRepository(db, questions, clock)
        val listed = mistakes.observeMistakes(includeFixed = false).first()
        assertEquals(listOf(q1.id), listed.map { it.questionId })
        assertTrue(listed.single().preview.isNotBlank())
        assertEquals(listOf(q1.id), mistakes.getOpenIds())
    }

    @Test
    fun bookmarkNoteKeepsCreationDate() = runTest {
        val bookmarks = DefaultBookmarkRepository(db, questions, clock)
        val q = groups.first().questions.first()
        bookmarks.setQuestionBookmark(q.id, "  ")
        val created = bookmarks.observeQuestionBookmarks().first().single()
        assertNull(created.note)
        clock.now = clock.now.plus(Duration.ofHours(2))
        bookmarks.setQuestionBookmark(q.id, "nhớ bẫy")
        val updated = bookmarks.observeQuestionBookmarks().first().single()
        assertEquals("nhớ bẫy", updated.note)
        assertEquals(created.createdAt, updated.createdAt)
        assertEquals(setOf(q.id), bookmarks.observeBookmarkedQuestionIds().first())
        bookmarks.removeQuestionBookmark(q.id)
        assertEquals(0, bookmarks.observeQuestionCount().first())
    }
}
