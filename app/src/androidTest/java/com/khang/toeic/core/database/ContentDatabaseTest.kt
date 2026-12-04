package com.khang.toeic.core.database

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.khang.toeic.core.content.AssetContentSource
import com.khang.toeic.core.content.ContentLoader
import com.khang.toeic.core.content.ContentSeeder
import com.khang.toeic.core.content.ContentValidator
import com.khang.toeic.core.content.SeedState
import com.khang.toeic.core.content.toModel
import com.khang.toeic.core.data.DefaultQuestionRepository
import com.khang.toeic.core.data.DefaultVocabRepository
import com.khang.toeic.core.database.dao.ContentDao
import com.khang.toeic.core.database.entity.AttemptEntity
import com.khang.toeic.core.database.entity.MistakeEntity
import com.khang.toeic.core.database.entity.VocabCardEntity
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.ContentSource
import com.khang.toeic.core.model.TestType
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/** Seeds the real bundled assets into an in-memory database and checks the DAOs (spec 12). */
@RunWith(AndroidJUnit4::class)
class ContentDatabaseTest {

    private lateinit var db: AppDatabase
    private lateinit var seeder: ContentSeeder
    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        seeder = ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator())
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun seed_loadsAllBundledContent() = runTest {
        val state = seeder.ensureSeeded()
        assertTrue("seed state: $state", state is SeedState.Ready && state.seededNow)

        val bundle = ContentLoader().load(AssetContentSource(context)::read)
        val counts = db.questionDao().observeQuestionCountByPart().first()
        assertEquals((1..7).toList(), counts.map { it.part })
        assertEquals(bundle.groups.sumOf { it.questions.size }, counts.sumOf { it.count })
        assertEquals(bundle.vocab.size, db.vocabDao().observeCount().first())
        assertEquals(bundle.version.toString(), db.contentDao().getMeta(ContentDao.KEY_CONTENT_VERSION))
    }

    @Test
    fun seed_isSkippedWhenVersionUnchanged() = runTest {
        seeder.ensureSeeded()
        val second = seeder.ensureSeeded()
        assertTrue(second is SeedState.Ready && !second.seededNow)
    }

    @Test
    fun groups_roundTripWithNestedData() = runTest {
        seeder.ensureSeeded()
        val repo = DefaultQuestionRepository(db.questionDao())

        val p3 = repo.getGroup("p3_g0003")
        assertNotNull(p3)
        assertEquals(3, p3!!.questions.size)
        assertEquals(listOf("p3_g0003_q1", "p3_g0003_q2", "p3_g0003_q3"), p3.questions.map { it.id })
        assertEquals("Airport Shuttle Departures", p3.graphic?.title)
        assertTrue(p3.transcript.size >= 2)

        val ordered = repo.getGroups(listOf("p7_g0004", "p1_g0001", "missing"))
        assertEquals(listOf("p7_g0004", "p1_g0001"), ordered.map { it.id })
        assertEquals(2, ordered.first().passages.size)
    }

    @Test
    fun tests_keepItemOrder() = runTest {
        seeder.ensureSeeded()
        val placement = db.testDao().getTestWithItems("placement_sample")?.toModel()
        assertNotNull(placement)
        assertEquals(TestType.PLACEMENT, placement!!.type)
        assertEquals("p1_g0001", placement.items.first())
        assertEquals("p7_g0004", placement.items.last())
    }

    @Test
    fun vocabSearch_matchesEnglishVietnameseAndPrefix() = runTest {
        seeder.ensureSeeded()
        val repo = DefaultVocabRepository(db.vocabDao())

        assertTrue(repo.search("reimb").any { it.word == "reimburse" })
        assertTrue(repo.search("hạn chót").any { it.word == "deadline" })
        // unicode61 folds diacritics, so typing without accents still works.
        assertTrue(repo.search("han chot").any { it.word == "deadline" })
        assertTrue(repo.search("\"*").isEmpty())
        assertEquals("agenda", repo.findByWord("Agenda")?.word)
    }

    @Test
    fun reseed_keepsProgressAndImportedContent() = runTest {
        seeder.ensureSeeded()
        val now = System.currentTimeMillis()
        val attemptId = db.attemptDao().insert(
            AttemptEntity(testId = "placement_sample", kind = AttemptKind.PLACEMENT, partFilter = null,
                questionIds = listOf("p1_g0001_q1"), startedAt = now),
        )
        db.mistakeDao().upsert(MistakeEntity("p5_0001_q1", firstWrongAt = now, lastWrongAt = now))
        db.vocabCardDao().upsert(VocabCardEntity("voc_office_0001", dueAt = now, addedAt = now))
        val imported = db.vocabDao().getById("voc_office_0002")!!
            .copy(id = "imported_1", word = "imported", source = ContentSource.IMPORTED)
        db.contentDao().upsertVocab(listOf(imported))

        val forced = seeder.ensureSeeded(force = true)
        assertTrue(forced is SeedState.Ready && forced.seededNow)

        assertNotNull(db.attemptDao().getById(attemptId))
        assertNotNull(db.mistakeDao().get("p5_0001_q1"))
        assertNotNull(db.vocabCardDao().get("voc_office_0001"))
        assertNotNull(db.vocabDao().getById("imported_1"))
        assertFalse(db.questionDao().observeQuestionCountByPart().first().isEmpty())
    }
}
