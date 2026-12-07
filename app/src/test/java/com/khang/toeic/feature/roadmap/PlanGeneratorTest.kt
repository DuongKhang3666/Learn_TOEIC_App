package com.khang.toeic.feature.roadmap

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.PlanTaskType
import com.khang.toeic.feature.roadmap.domain.PlanProgress
import com.khang.toeic.feature.roadmap.domain.TaskProgress
import com.khang.toeic.feature.roadmap.domain.TaskSpec
import com.khang.toeic.feature.roadmap.domain.TodayActivity
import com.khang.toeic.feature.roadmap.domain.PartAccuracy
import com.khang.toeic.feature.roadmap.domain.PlanGenerator
import com.khang.toeic.feature.roadmap.domain.PlanGenerator.Area
import com.khang.toeic.feature.roadmap.domain.PlanInput
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class PlanGeneratorTest {
    private val today = LocalDate.of(2026, 12, 4)
    private fun input(
        current: Int? = 450,
        target: Int = 650,
        exam: LocalDate? = today.plusDays(120),
        minutes: Int = 60,
        accuracy: List<PartAccuracy> = emptyList(),
        mistakes: Int = 0,
        backlog: Int = 0,
    ) = PlanInput(today, current, target, exam, minutes, accuracy, miniTestId = "mini", openMistakes = mistakes, backlogMinutes = backlog)

    private fun minutesOn(plan: List<com.khang.toeic.feature.roadmap.domain.PlannedTask>, date: LocalDate) =
        plan.filter { it.date == date }.sumOf { it.minutes }

    @Test
    fun dailyMinutesMatchBudget() {
        val plan = PlanGenerator.generate(input())
        assertEquals(PlanGenerator.HORIZON_DAYS, plan.tasks.map { it.date }.distinct().size)
        for (d in 0 until 28L) {
            val m = minutesOn(plan.tasks, today.plusDays(d))
            assertTrue("day $d has $m min", m in 57..63)
        }
    }

    @Test
    fun lastTwoWeeksFavourFullTestsAndDailyMistakes() {
        val plan = PlanGenerator.generate(input(exam = today.plusDays(10), mistakes = 30).copy(fullTestId = "full"))
        val fulls = plan.tasks.filter { it.type == PlanTaskType.FULL_TEST }.map { it.date }
        assertEquals(listOf(2L, 5L, 8L).map { today.plusDays(it) }, fulls)
        val days = plan.tasks.map { it.date }.distinct()
        val study = days.filter { it !in fulls && plan.tasks.none { t -> t.date == it && t.type == PlanTaskType.MINI_TEST } }
        assertTrue(study.all { d -> plan.tasks.any { it.date == d && it.type == PlanTaskType.MISTAKES } })
    }

    @Test
    fun everyDayHasVocabAndWeeklyMiniTest() {
        val tasks = PlanGenerator.generate(input()).tasks
        assertEquals(28, tasks.count { it.type == PlanTaskType.VOCAB })
        val minis = tasks.filter { it.type == PlanTaskType.MINI_TEST }
        assertEquals(listOf(6L, 13L, 20L, 27L).map { today.plusDays(it) }, minis.map { it.date })
        assertEquals("mini", minis.first().spec.testId)
        assertFalse(tasks.any { it.type == PlanTaskType.FULL_TEST })
    }

    @Test
    fun extraShareGoesToMistakesOnlyWhenThereAreSome() {
        assertEquals(0.0, PlanGenerator.shares(input()).getValue(Area.EXTRA), 1e-9)
        assertEquals(0.40, PlanGenerator.shares(input()).getValue(Area.LISTENING), 1e-9)
        assertTrue(PlanGenerator.generate(input(mistakes = 12)).tasks.any { it.type == PlanTaskType.MISTAKES })
        assertFalse(PlanGenerator.generate(input()).tasks.any { it.type == PlanTaskType.MISTAKES })
    }

    @Test
    fun weakestAreaGetsMoreTime() {
        val acc = listOf(PartAccuracy(7, 20, 6), PartAccuracy(2, 20, 18))
        val shares = PlanGenerator.shares(input(accuracy = acc))
        assertEquals(0.25, shares.getValue(Area.READING), 1e-9)
        assertEquals(0.30, shares.getValue(Area.LISTENING), 1e-9)
    }

    @Test
    fun weakestListeningPartComesUpMoreOften() {
        val parts = PlanGenerator.listeningParts(listOf(PartAccuracy(3, 10, 3), PartAccuracy(1, 10, 9)))
        assertEquals(listOf(3, 1, 3, 2, 3, 4), parts)
        assertEquals(listOf(1, 2, 3, 4), PlanGenerator.listeningParts(emptyList()))
    }

    @Test
    fun feasibility() {
        val ok = PlanGenerator.generate(input())
        assertTrue(ok.feasible)
        assertNull(ok.suggestedMinutes)
        // 400 points × 30 min = 12 000 min over 30 days = 400 min/day.
        val hard = PlanGenerator.generate(input(current = 300, target = 700, exam = today.plusDays(30)))
        assertFalse(hard.feasible)
        assertEquals(400, hard.suggestedMinutes)
        assertEquals(PlanGenerator.HORIZON_DAYS, hard.tasks.map { it.date }.distinct().size)
    }

    @Test
    fun backlogIsSpreadAtMostHalfADayExtra() {
        val tasks = PlanGenerator.generate(input(backlog = 50)).tasks
        assertTrue(minutesOn(tasks, today) in 87..93)
        assertTrue(minutesOn(tasks, today.plusDays(1)) in 77..83)
        assertTrue(minutesOn(tasks, today.plusDays(2)) in 57..63)
    }

    @Test
    fun levelsCoverTheWholeRangeToTheExam() {
        val plan = PlanGenerator.generate(input(current = 300, target = 800))
        assertEquals(listOf(1, 2, 3, 4), plan.levels.map { it.level })
        assertEquals(today, plan.levels.first().from)
        assertEquals(today.plusDays(119), plan.levels.last().to)
        plan.levels.zipWithNext().forEach { (a, b) -> assertEquals(a.to.plusDays(1), b.from) }
    }

    @Test
    fun missingExamDateUsesDefault() {
        assertEquals(today.plusDays(90), PlanGenerator.generate(input(exam = null)).examDate)
    }

    @Test
    fun taskProgressFromTodaysActivity() {
        val activity = TodayActivity(
            cardsReviewed = 12,
            answeredByPart = mapOf(5 to 20, 3 to 2),
            mistakesRedone = 4,
            finishedTests = setOf(AttemptKind.MINI),
        )
        assertEquals(TaskProgress(10, 10), PlanProgress.of(PlanTaskType.VOCAB, TaskSpec(count = 10), activity))
        assertTrue(PlanProgress.of(PlanTaskType.GRAMMAR, TaskSpec(part = 5, count = 15), activity).complete)
        assertEquals(TaskProgress(2, 6), PlanProgress.of(PlanTaskType.PRACTICE, TaskSpec(part = 3, count = 6), activity))
        assertEquals(TaskProgress(0, 5), PlanProgress.of(PlanTaskType.PRACTICE, TaskSpec(part = 7, count = 5), activity))
        assertEquals(TaskProgress(4, 5), PlanProgress.of(PlanTaskType.MISTAKES, TaskSpec(count = 5), activity))
        assertTrue(PlanProgress.of(PlanTaskType.MINI_TEST, TaskSpec(testId = "m"), activity).complete)
        assertFalse(PlanProgress.of(PlanTaskType.FULL_TEST, TaskSpec(testId = "f"), activity).complete)
        // Only 15 more cards available today: target 40 becomes 12 done + 15 left.
        assertEquals(
            TaskProgress(12, 27),
            PlanProgress.of(PlanTaskType.VOCAB, TaskSpec(count = 40), activity.copy(cardsAvailable = 15)),
        )
    }

    @Test
    fun suggestedMinutesOnlyWhenNeeded() {
        assertNull(PlanGenerator.suggestedMinutes(500, 600, 100, 30))
        // 300 points × 30 = 9 000 min / 60 days = 150.
        assertEquals(150, PlanGenerator.suggestedMinutes(400, 700, 60, 30))
        assertNull(PlanGenerator.suggestedMinutes(800, 700, 10, 15))
    }

    @Test
    fun listeningDays_alternateDictationAndShadowing() {
        val plan = PlanGenerator.generate(input())
        val day0 = plan.tasks.filter { it.date == today }
        val day1 = plan.tasks.filter { it.date == today.plusDays(1) }
        val dictation = day0.single { it.type == PlanTaskType.DICTATION }
        assertTrue(day0.none { it.type == PlanTaskType.SHADOWING })
        assertTrue(day1.any { it.type == PlanTaskType.SHADOWING })
        assertTrue(dictation.spec.count >= 4)

        val done = TodayActivity(dictationSentences = dictation.spec.count)
        assertTrue(PlanProgress.of(PlanTaskType.DICTATION, dictation.spec, done).complete)
        assertEquals(0, PlanProgress.of(PlanTaskType.SHADOWING, TaskSpec(count = 6), done).done)
    }

    @Test
    fun swAreaRotatesSpeakingWritingAndMistakes() {
        val sw = input().copy(swAvailable = true)
        assertTrue(PlanGenerator.shares(sw).getValue(Area.EXTRA) > 0.0)
        val tasks = PlanGenerator.generate(sw).tasks
        assertTrue(tasks.any { it.type == PlanTaskType.SPEAKING && it.spec.count >= 1 })
        assertTrue(tasks.any { it.type == PlanTaskType.WRITING && it.spec.count >= 1 })
        assertFalse(tasks.any { it.type == PlanTaskType.MISTAKES })
        assertTrue(PlanGenerator.generate(input(mistakes = 5).copy(swAvailable = true)).tasks.any { it.type == PlanTaskType.MISTAKES })
        val activity = TodayActivity(speakingAnswers = 2, writingAnswers = 1)
        assertEquals(TaskProgress(2, 3), PlanProgress.of(PlanTaskType.SPEAKING, TaskSpec(count = 3), activity))
        assertEquals(TaskProgress(1, 1), PlanProgress.of(PlanTaskType.WRITING, TaskSpec(count = 1), activity))
    }
}
