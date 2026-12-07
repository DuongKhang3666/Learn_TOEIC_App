package com.khang.toeic.core.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.emptyPreferences
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.khang.toeic.core.content.AssetContentSource
import com.khang.toeic.core.content.ContentLoader
import com.khang.toeic.core.content.ContentSeeder
import com.khang.toeic.core.content.ContentValidator
import com.khang.toeic.core.database.AppDatabase
import com.khang.toeic.core.datastore.UserPreferencesRepository
import com.khang.toeic.core.model.DrillMode
import com.khang.toeic.core.model.PlanTaskType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.Clock
import java.time.Instant
import java.time.ZoneOffset

@RunWith(AndroidJUnit4::class)
class ListeningDrillRepositoryTest {

    private class MemoryDataStore : DataStore<Preferences> {
        private val state = MutableStateFlow(emptyPreferences())
        override val data: Flow<Preferences> = state
        override suspend fun updateData(transform: suspend (t: Preferences) -> Preferences): Preferences =
            transform(state.value).also { state.value = it }
    }

    private lateinit var db: AppDatabase
    private lateinit var prefs: UserPreferencesRepository
    private lateinit var drills: DefaultListeningDrillRepository
    private lateinit var plan: DefaultStudyPlanRepository
    private val clock = Clock.fixed(Instant.parse("2026-12-01T08:00:00Z"), ZoneOffset.UTC)

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator()).ensureSeeded()
        prefs = UserPreferencesRepository(MemoryDataStore())
        val questions = DefaultQuestionRepository(db.questionDao())
        drills = DefaultListeningDrillRepository(db, questions, prefs, clock)
        val attempts = DefaultAttemptRepository(db, clock)
        val roadmap = DefaultRoadmapRepository(db.roadmapDao())
        val progress = DefaultLearningProgressRepository(db, attempts, roadmap, prefs, clock)
        plan = DefaultStudyPlanRepository(
            db, prefs, progress, roadmap, DefaultTestRepository(db.testDao()), attempts,
            DefaultMistakeRepository(db, questions, clock), DefaultVocabStudyRepository(db, clock), clock,
        )
    }

    @After
    fun tearDown() = db.close()

    @Test
    fun groupsOfParts1To4_haveSentences() = runTest {
        val groups = drills.observeGroups().first()
        assertTrue(groups.isNotEmpty())
        assertTrue(groups.all { it.group.part in 1..4 && it.sentenceCount > 0 })
        assertNull(groups.first().dictationAccuracy)
        // A Part 4 talk is cut into several sentences.
        assertTrue(groups.first { it.group.part == 4 }.sentenceCount >= 4)
    }

    @Test
    fun results_feedAccuracyAndThePlan() = runTest {
        prefs.setStudyGoal(650, null, 30)
        plan.ensurePlan()
        val task = withContext(Dispatchers.Default) { plan.observeToday().first() }!!.tasks
            .first { it.type == PlanTaskType.DICTATION }

        val group = drills.observeGroups().first().first { it.group.part == 2 }
        drills.saveResult(group.group.id, 0, DrillMode.DICTATION, "a", 0.5f)
        drills.saveResult(group.group.id, 0, DrillMode.DICTATION, "b", 1f)
        drills.saveResult(group.group.id, 1, DrillMode.SHADOWING, "c", 0.8f)

        val updated = drills.observeGroups().first().first { it.group.id == group.group.id }
        // Latest result per sentence, averaged over all sentences.
        assertEquals(1f / group.sentenceCount, updated.dictationAccuracy!!, 0.001f)
        assertEquals(0.8f / group.sentenceCount, updated.shadowingAccuracy!!, 0.001f)
        assertEquals(listOf(1f, 0.5f), drills.observeHistory(group.group.id, DrillMode.DICTATION).first().map { it.accuracy })

        val progress = withContext(Dispatchers.Default) { plan.observeToday().first() }!!.tasks.first { it.id == task.id }.progress
        assertEquals(minOf(2, progress.target), progress.done)
    }
}
