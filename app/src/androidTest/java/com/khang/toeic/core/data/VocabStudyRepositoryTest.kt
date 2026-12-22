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
import com.khang.toeic.core.model.CardState
import com.khang.toeic.core.srs.Rating
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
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
class VocabStudyRepositoryTest {

    private class MutableClock(var now: Instant) : Clock() {
        override fun getZone(): ZoneId = ZoneOffset.UTC
        override fun withZone(zone: ZoneId?): Clock = this
        override fun instant(): Instant = now
    }

    private lateinit var db: AppDatabase
    private lateinit var clock: MutableClock
    private lateinit var repo: DefaultVocabStudyRepository

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator()).ensureSeeded()
        clock = MutableClock(Instant.parse("2026-12-01T08:00:00Z"))
        repo = DefaultVocabStudyRepository(db, clock)
    }

    @After
    fun tearDown() = db.close()

    /**
     * The summary re-queries on a one-minute ticker; under runTest's virtual time that delay is
     * skipped while Room works on a real thread, so read it on a real dispatcher.
     */
    private suspend fun summary(newPerDay: Int) =
        withContext(Dispatchers.Default) { repo.observeSummary(newPerDay).first() }

    @Test
    fun newWords_userAddedFirst_thenUnstarted() = runTest {
        val all = repo.getAllVocab()
        val picked = all.last()
        assertTrue(repo.add(picked.id))
        assertFalse(repo.add(picked.id))
        val next = repo.getNew(3)
        assertEquals(3, next.size)
        assertEquals(picked.id, next.first().vocab.id)
        assertEquals(WordStatus.NEW, next.first().status)
        assertEquals(WordStatus.UNSTARTED, next[1].status)
    }

    @Test
    fun summary_respectsDailyNewLimit() = runTest {
        val words = repo.getNew(2)
        words.forEach { repo.rate(it.vocab.id, Rating.GOOD) }
        val s = summary(5)
        assertEquals(2, s.newStartedToday)
        assertEquals(3, s.newAvailable)
        assertEquals(2, s.reviewedToday)
        assertEquals(2, s.notebookCount)
        assertEquals(2, db.dailyStatDao().get(LocalDate.of(2026, 12, 1))!!.cardsReviewed)
    }

    /** "Xong khi": a card comes back on the right days as the (simulated) clock moves forward. */
    @Test
    fun cardIsScheduledAcrossDays() = runTest {
        val id = repo.getNew(1).single().vocab.id

        // Learning steps within the first session (1 min, 10 min) until it graduates.
        var card = repo.rate(id, Rating.GOOD).card
        var guard = 0
        while (card.state != CardState.REVIEW && guard++ < 5) {
            assertTrue(repo.getDue(10).none { it.vocab.id == id })
            clock.now = Instant.ofEpochMilli(card.dueAt)
            assertTrue(repo.getDue(10).any { it.vocab.id == id })
            card = repo.rate(id, Rating.GOOD).card
        }
        assertEquals(CardState.REVIEW, card.state)
        // FSRS-6: first interval = initial stability for Good (≈ 2.3 days → 2).
        assertEquals(2.0, card.intervalDays, 0.0)

        // Not due later the same day, due the next day.
        clock.now = clock.now.plus(Duration.ofHours(12))
        assertTrue(repo.getDue(10).isEmpty())
        clock.now = Instant.ofEpochMilli(card.dueAt)
        assertEquals(id, repo.getDue(10).single().vocab.id)

        // Intervals keep growing on Good; Again sends it back to relearning.
        var previous = card.intervalDays
        repeat(3) {
            card = repo.rate(id, Rating.GOOD).card
            assertTrue(card.intervalDays > previous)
            previous = card.intervalDays
            clock.now = Instant.ofEpochMilli(card.dueAt)
        }
        val lapsed = repo.rate(id, Rating.AGAIN).card
        assertEquals(CardState.RELEARNING, lapsed.state)
        assertEquals(1, lapsed.lapses)
        assertEquals(clock.millis() + 10 * 60_000L, lapsed.dueAt)

        assertEquals(1 + guard + 3 + 1, db.vocabCardDao().getLogs(id).size)
    }

    @Test
    fun undo_restoresCardLogAndStats() = runTest {
        val id = repo.getNew(1).single().vocab.id
        val first = repo.rate(id, Rating.GOOD)
        val second = repo.rate(id, Rating.AGAIN)
        repo.undo(second.undo)
        val card = db.vocabCardDao().get(id)!!
        assertEquals(first.card.dueAt, card.dueAt)
        assertEquals(first.card.step, card.step)
        assertEquals(1, db.vocabCardDao().getLogs(id).size)
        assertEquals(1, db.dailyStatDao().get(LocalDate.of(2026, 12, 1))!!.cardsReviewed)
        repo.undo(first.undo)
        assertEquals(null, db.vocabCardDao().get(id))
        assertEquals(0, db.vocabCardDao().getLogs(id).size)
    }

    @Test
    fun addTopic_addsOnlyMissingWords() = runTest {
        val topic = repo.getAllVocab().first().topic
        val size = repo.getAllVocab().count { it.topic == topic }
        assertEquals(size, repo.addTopic(topic))
        assertEquals(0, repo.addTopic(topic))
        repo.remove(repo.getAllVocab().first { it.topic == topic }.id)
        assertEquals(size - 1, summary(10).notebookCount)
    }
}
