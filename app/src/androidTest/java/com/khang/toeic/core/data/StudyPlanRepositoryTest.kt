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
import com.khang.toeic.core.model.PlanTaskType
import com.khang.toeic.core.model.UnitStatus
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.withContext
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.time.Clock
import java.time.Duration
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset

@RunWith(AndroidJUnit4::class)
class StudyPlanRepositoryTest {

    private class MutableClock(var now: Instant) : Clock() {
        override fun getZone(): ZoneId = ZoneOffset.UTC
        override fun withZone(zone: ZoneId?): Clock = this
        override fun instant(): Instant = now
    }

    private class MemoryDataStore : DataStore<Preferences> {
        private val state = MutableStateFlow(emptyPreferences())
        override val data: Flow<Preferences> = state
        override suspend fun updateData(transform: suspend (t: Preferences) -> Preferences): Preferences =
            transform(state.value).also { state.value = it }
    }

    private lateinit var db: AppDatabase
    private lateinit var clock: MutableClock
    private lateinit var prefs: UserPreferencesRepository
    private lateinit var attempts: DefaultAttemptRepository
    private lateinit var questions: DefaultQuestionRepository
    private lateinit var progress: DefaultLearningProgressRepository
    private lateinit var plan: DefaultStudyPlanRepository
    private lateinit var launcher: PracticeLauncher
    private lateinit var roadmap: DefaultRoadmapRepository

    @Before
    fun setUp() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        ContentSeeder(AssetContentSource(context), db.contentDao(), ContentLoader(), ContentValidator()).ensureSeeded()
        clock = MutableClock(Instant.parse("2026-12-01T08:00:00Z"))
        prefs = UserPreferencesRepository(MemoryDataStore())
        questions = DefaultQuestionRepository(db.questionDao())
        attempts = DefaultAttemptRepository(db, clock)
        roadmap = DefaultRoadmapRepository(db.roadmapDao())
        val tests = DefaultTestRepository(db.testDao())
        val mistakes = DefaultMistakeRepository(db, questions, clock)
        progress = DefaultLearningProgressRepository(db, attempts, roadmap, prefs, clock)
        plan = DefaultStudyPlanRepository(db, prefs, progress, roadmap, tests, attempts, mistakes, DefaultVocabStudyRepository(db, clock), clock)
        launcher = PracticeLauncher(
            questions,
            attempts,
            mistakes,
            DefaultBookmarkRepository(db, questions, clock),
            DefaultPracticeStatsRepository(db),
        )
    }

    @After
    fun tearDown() = db.close()

    /** observeToday re-checks the date on a real-time ticker: read it off the test scheduler. */
    private suspend fun today() = withContext(Dispatchers.Default) { plan.observeToday().first() }

    @Test
    fun noGoal_noPlan() = runTest {
        plan.ensurePlan()
        assertNull(db.planDao().getActivePlan())
    }

    @Test
    fun plan_isKeptUntilTheGoalChanges() = runTest {
        prefs.setStudyGoal(650, null, 30)
        plan.ensurePlan()
        val first = db.planDao().getActivePlan()!!
        val tasks = today()!!.tasks
        assertTrue(tasks.any { it.type == PlanTaskType.VOCAB })
        assertTrue(tasks.sumOf { it.minutes } in 27..33)

        plan.ensurePlan()
        assertEquals(first.id, db.planDao().getActivePlan()!!.id)

        prefs.setStudyGoal(650, null, 60)
        plan.ensurePlan()
        val second = db.planDao().getActivePlan()!!
        assertNotEquals(first.id, second.id)
        assertEquals(60, second.dailyMinutes)
    }

    @Test
    fun practisingTicksTheTaskAndStartsTheStreak() = runTest {
        prefs.setStudyGoal(650, null, 30)
        plan.ensurePlan()
        val task = today()!!.tasks.first { it.type == PlanTaskType.GRAMMAR }
        val attemptId = launcher.startPlanPractice(5, task.spec.count)!!
        val ids = attempts.getAttempt(attemptId)!!.questionIds
        ids.forEach { attempts.saveAnswer(attemptId, AttemptAnswer(it, 0, isCorrect = true, timeMs = 1_000, flagged = false)) }

        val updated = today()!!.tasks.first { it.id == task.id }
        assertEquals(minOf(ids.size, task.spec.count), updated.progress.done)
        if (ids.size >= task.spec.count) {
            assertTrue(updated.done)
            assertTrue(withContext(Dispatchers.Default) { progress.observeStreak().first() }.activeToday)
        }
    }

    @Test
    fun missingThreeDaysRebuildsThePlan() = runTest {
        prefs.setStudyGoal(650, null, 30)
        plan.ensurePlan()
        val first = db.planDao().getActivePlan()!!
        clock.now = clock.now.plus(Duration.ofDays(4))
        plan.ensurePlan()
        val second = db.planDao().getActivePlan()!!
        assertNotEquals(first.id, second.id)
        // Backlog from the missed days makes today longer than a normal day (≤ 150 %).
        val minutes = today()!!.tasks.sumOf { it.minutes }
        assertTrue("today has $minutes min", minutes in 40..47)
    }

    @Test
    fun passingTheUnitCheckCompletesTheUnit() = runTest {
        val unit = roadmap.getUnit("u_l0_01")!!
        val before = withContext(Dispatchers.Default) { progress.observeUnitStates().first() }
        assertEquals(UnitStatus.OPEN, before.first { it.unit.id == unit.id }.status)
        assertEquals(UnitStatus.LOCKED, before.first { it.unit.id == "u_l0_02" }.status)

        val attemptId = launcher.startUnitCheck(unit)
        assertNotNull(attemptId)
        val groups = questions.getGroupsForQuestions(attempts.getAttempt(attemptId!!)!!.questionIds)
        groups.flatMap { it.questions }.forEach {
            attempts.saveAnswer(attemptId, AttemptAnswer(it.id, it.answer, isCorrect = true, timeMs = 1_000, flagged = false))
        }
        val finished = attempts.finish(attemptId, 60_000, score = null, scaled = false)
        assertNull(finished.total)

        val after = withContext(Dispatchers.Default) { progress.observeUnitStates().first() }
        val state = after.first { it.unit.id == unit.id }
        assertEquals(UnitStatus.DONE, state.status)
        assertEquals(100, state.bestPercent)
        assertEquals(UnitStatus.OPEN, after.first { it.unit.id == "u_l0_02" }.status)
    }

    @Test
    fun manualUnlock() = runTest {
        progress.unlockUnit("u_l3_01")
        val states = withContext(Dispatchers.Default) { progress.observeUnitStates().first() }
        assertEquals(UnitStatus.OPEN, states.first { it.unit.id == "u_l3_01" }.status)
    }
}
