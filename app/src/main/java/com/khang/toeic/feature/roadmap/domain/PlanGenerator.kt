package com.khang.toeic.feature.roadmap.domain

import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.model.PlanTaskType
import com.khang.toeic.core.scoring.ScoreLevel
import kotlinx.serialization.Serializable
import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.math.ceil
import kotlin.math.roundToInt

/** What a plan task opens: a Part with a question count, a test, or a number of cards. */
@Serializable
data class TaskSpec(val part: Int? = null, val count: Int = 0, val testId: String? = null)

data class PlannedTask(val date: LocalDate, val type: PlanTaskType, val spec: TaskSpec, val minutes: Int)

data class LevelSpan(val level: Int, val from: LocalDate, val to: LocalDate)

data class PlanInput(
    val today: LocalDate,
    val currentScore: Int?,
    val targetScore: Int,
    val examDate: LocalDate?,
    val dailyMinutes: Int,
    val partAccuracy: List<PartAccuracy> = emptyList(),
    /** Roadmap units per level, to share the days between levels. */
    val unitsPerLevel: Map<Int, Int> = emptyMap(),
    val miniTestId: String? = null,
    val fullTestId: String? = null,
    val openMistakes: Int = 0,
    /** Speaking/Writing tasks exist in the content store (GĐ7). */
    val swAvailable: Boolean = false,
    /** Minutes missed on skipped days, spread over the next days (≤ 150 % of a normal day). */
    val backlogMinutes: Int = 0,
    val horizonDays: Int = PlanGenerator.HORIZON_DAYS,
)

data class GeneratedPlan(
    val examDate: LocalDate,
    val levels: List<LevelSpan>,
    val tasks: List<PlannedTask>,
    /** False when the target needs more study time than the days left allow. */
    val feasible: Boolean,
    /** Minutes per day that would make the target reachable (only when not feasible). */
    val suggestedMinutes: Int?,
)

/** Daily study plan (spec 6.5). Pure, so it is unit-tested. */
object PlanGenerator {
    const val HORIZON_DAYS = 28
    const val DEFAULT_EXAM_DAYS = 90L

    /** Rough study cost of one point of L&R score (≈ 50 h per 100 points). */
    const val MINUTES_PER_POINT = 30
    private const val MIN_ANSWERS_FOR_WEAKNESS = 5
    private const val SHIFT = 0.10
    private const val MAX_DAY_FACTOR = 1.5
    private const val CARDS_PER_MINUTE = 4
    private const val DRILL_SHARE = 0.35
    private const val MIN_DRILL_MINUTES = 3

    /** Sentences per minute: dictation ≈ 40 s per sentence (listen, type, check), shadowing ≈ 30 s. */
    private const val DICTATION_PER_MINUTE = 1.5
    private const val SHADOWING_PER_MINUTE = 2.0
    /** An answer plus listening back and self-scoring. */
    private const val SPEAKING_MINUTES_PER_ANSWER = 2
    private const val WRITING_MINUTES_PER_ANSWER = 4

    enum class Area { VOCAB, GRAMMAR, LISTENING, READING, EXTRA }

    private val BASE_SHARES = mapOf(
        Area.VOCAB to 0.25,
        Area.GRAMMAR to 0.20,
        Area.LISTENING to 0.30,
        Area.READING to 0.15,
        // Speaking/Writing; days without S/W content use it for the mistake notebook, else listening.
        Area.EXTRA to 0.10,
    )

    /** Questions per minute of practice, per Part (P3/4 ≈ 3 questions per conversation). */
    private val QUESTIONS_PER_MINUTE = mapOf(1 to 2.0, 2 to 2.0, 3 to 1.2, 4 to 1.2, 5 to 2.0, 6 to 1.3, 7 to 1.0)
    private val MIN_COUNT = mapOf(1 to 3, 2 to 5, 3 to 3, 4 to 3, 5 to 5, 6 to 4, 7 to 2)

    fun areaOf(part: Int): Area = when (part) {
        in 1..4 -> Area.LISTENING
        5, 6 -> Area.GRAMMAR
        else -> Area.READING
    }

    fun generate(input: PlanInput): GeneratedPlan {
        val today = input.today
        val examDate = input.examDate?.takeIf { it.isAfter(today) } ?: today.plusDays(DEFAULT_EXAM_DAYS)
        val totalDays = ChronoUnit.DAYS.between(today, examDate).toInt().coerceAtLeast(1)
        val minutes = input.dailyMinutes.coerceAtLeast(5)

        val suggested = suggestedMinutes(input.currentScore, input.targetScore, totalDays, minutes)
        val feasible = suggested == null

        val levels = levelSpans(input, today, examDate, totalDays)
        val shares = shares(input)
        val listeningOrder = listeningParts(input.partAccuracy)

        var backlog = input.backlogMinutes.coerceAtLeast(0)
        val tasks = mutableListOf<PlannedTask>()
        for (d in 0 until minOf(input.horizonDays, totalDays)) {
            val date = today.plusDays(d.toLong())
            val extra = minOf(backlog, (minutes * (MAX_DAY_FACTOR - 1)).toInt())
            backlog -= extra
            val dayMinutes = minutes + extra
            val daysLeft = ChronoUnit.DAYS.between(date, examDate)
            val finalWeeks = daysLeft <= 14
            val level = levels.firstOrNull { !date.isBefore(it.from) && !date.isAfter(it.to) }?.level ?: levels.last().level

            val vocab = part(dayMinutes, shares.getValue(Area.VOCAB))
            tasks += PlannedTask(date, PlanTaskType.VOCAB, TaskSpec(count = (vocab * CARDS_PER_MINUTE).coerceIn(10, 100)), vocab)

            val test = testFor(d, level, finalWeeks, daysLeft, input)
            if (test != null) {
                tasks += PlannedTask(date, test.first, TaskSpec(testId = test.second), (dayMinutes - vocab).coerceAtLeast(1))
                continue
            }
            tasks += practice(date, 5, part(dayMinutes, shares.getValue(Area.GRAMMAR)), PlanTaskType.GRAMMAR)
            val listeningPart = listeningOrder[d % listeningOrder.size]
            val listening = part(dayMinutes, shares.getValue(Area.LISTENING))
            // About a third of listening time goes to a sentence drill, dictation and shadowing in turn.
            val drill = if (listening >= MIN_DRILL_MINUTES * 2) (listening * DRILL_SHARE).roundToInt().coerceAtLeast(MIN_DRILL_MINUTES) else 0
            tasks += practice(date, listeningPart, listening - drill, PlanTaskType.PRACTICE)
            if (drill > 0) tasks += drillTask(date, d, drill)
            tasks += practice(date, 7, part(dayMinutes, shares.getValue(Area.READING)), PlanTaskType.PRACTICE)
            val extraArea = shares.getValue(Area.EXTRA)
            if (extraArea > 0) {
                val m = part(dayMinutes, extraArea)
                val extraTask = extraTask(date, d, m, input)
                tasks += extraTask
                // Last two weeks: the mistake notebook every day.
                if (finalWeeks && input.openMistakes > 0 && extraTask.type != PlanTaskType.MISTAKES) {
                    tasks += PlannedTask(date, PlanTaskType.MISTAKES, TaskSpec(count = minOf(input.openMistakes, 10)), 5)
                }
            } else if (finalWeeks && input.openMistakes > 0) {
                tasks += PlannedTask(date, PlanTaskType.MISTAKES, TaskSpec(count = minOf(input.openMistakes, 10)), 5)
            }
        }
        return GeneratedPlan(examDate, levels, tasks, feasible, suggested)
    }

    /**
     * Minutes per day needed to go from [current] to [target] in [days] days, or null when
     * [dailyMinutes] is already enough (spec 6.5 step 2).
     */
    fun suggestedMinutes(current: Int?, target: Int, days: Int, dailyMinutes: Int): Int? {
        val start = current ?: ScoreLevel.L0.min
        val needed = (target - start).coerceAtLeast(0) * MINUTES_PER_POINT
        val d = days.coerceAtLeast(1)
        if (d.toLong() * dailyMinutes >= needed) return null
        return roundUpTo5(ceil(needed.toDouble() / d).toInt())
    }

    /** Share of the day per area, after moving 10 % from the strongest to the weakest Part's area. */
    fun shares(input: PlanInput): Map<Area, Double> {
        val shares = BASE_SHARES.toMutableMap()
        if (input.openMistakes <= 0 && !input.swAvailable) {
            shares[Area.LISTENING] = shares.getValue(Area.LISTENING) + shares.getValue(Area.EXTRA)
            shares[Area.EXTRA] = 0.0
        }
        val measured = input.partAccuracy.filter { it.answered >= MIN_ANSWERS_FOR_WEAKNESS }
        val weakest = measured.minByOrNull { it.ratio }
        val strongest = measured.maxByOrNull { it.ratio }
        if (weakest != null && strongest != null && weakest.ratio < strongest.ratio) {
            val up = areaOf(weakest.part)
            val down = areaOf(strongest.part)
            if (up != down && shares.getValue(down) > SHIFT) {
                shares[up] = shares.getValue(up) + SHIFT
                shares[down] = shares.getValue(down) - SHIFT
            }
        }
        return shares
    }

    /** Listening Parts in rotation; the weakest measured one comes up twice as often. */
    fun listeningParts(accuracy: List<PartAccuracy>): List<Int> {
        val weakest = accuracy.filter { it.part in 1..4 && it.answered >= MIN_ANSWERS_FOR_WEAKNESS }.minByOrNull { it.ratio }?.part
            ?: return listOf(1, 2, 3, 4)
        // e.g. weakest = 3 → 3,1,3,2,3,4
        return (1..4).filter { it != weakest }.flatMap { listOf(weakest, it) }
    }

    private fun testFor(day: Int, level: Int, finalWeeks: Boolean, daysLeft: Long, input: PlanInput): Pair<PlanTaskType, String>? {
        val full = input.fullTestId
        if (full != null) {
            // Last two weeks: a full test every third day (not the day before the exam).
            val fullDay = if (finalWeeks) day % 3 == 2 && daysLeft > 1 else level >= 3 && day % 14 == 13
            if (fullDay) return PlanTaskType.FULL_TEST to full
        }
        val mini = input.miniTestId
        if (mini != null && day % 7 == 6) return PlanTaskType.MINI_TEST to mini
        return null
    }

    /** S/W area: Speaking, Writing and (with open mistakes) the mistake notebook in turn. */
    private fun extraTask(date: LocalDate, day: Int, minutes: Int, input: PlanInput): PlannedTask {
        val mistakes = PlannedTask(date, PlanTaskType.MISTAKES, TaskSpec(count = minOf(input.openMistakes, maxOf(3, minutes * 2))), minutes)
        if (!input.swAvailable) return mistakes
        val rotation = if (input.openMistakes > 0) listOf(PlanTaskType.SPEAKING, PlanTaskType.WRITING, PlanTaskType.MISTAKES) else listOf(PlanTaskType.SPEAKING, PlanTaskType.WRITING)
        return when (rotation[day % rotation.size]) {
            PlanTaskType.SPEAKING -> PlannedTask(date, PlanTaskType.SPEAKING, TaskSpec(count = maxOf(1, minutes / SPEAKING_MINUTES_PER_ANSWER)), minutes)
            PlanTaskType.WRITING -> PlannedTask(date, PlanTaskType.WRITING, TaskSpec(count = maxOf(1, minutes / WRITING_MINUTES_PER_ANSWER)), minutes)
            else -> mistakes
        }
    }

    private fun drillTask(date: LocalDate, day: Int, minutes: Int): PlannedTask =
        if (day % 2 == 0) {
            PlannedTask(date, PlanTaskType.DICTATION, TaskSpec(count = (minutes * DICTATION_PER_MINUTE).roundToInt()), minutes)
        } else {
            PlannedTask(date, PlanTaskType.SHADOWING, TaskSpec(count = (minutes * SHADOWING_PER_MINUTE).roundToInt()), minutes)
        }

    private fun practice(date: LocalDate, part: Int, minutes: Int, type: PlanTaskType): PlannedTask {
        val count = maxOf(MIN_COUNT.getValue(part), (minutes * QUESTIONS_PER_MINUTE.getValue(part)).roundToInt())
        return PlannedTask(date, type, TaskSpec(part = part, count = count), minutes)
    }

    private fun part(dayMinutes: Int, share: Double) = (dayMinutes * share).roundToInt().coerceAtLeast(1)

    private fun levelSpans(input: PlanInput, today: LocalDate, examDate: LocalDate, totalDays: Int): List<LevelSpan> {
        val from = ScoreLevel.forTotal(input.currentScore ?: ScoreLevel.L0.min).index
        val to = maxOf(from, ScoreLevel.forTotal(input.targetScore).index)
        val chain = (from..to).toList()
        val weights = chain.map { (input.unitsPerLevel[it] ?: 1).coerceAtLeast(1) }
        val sum = weights.sum()
        var cursor = today
        return chain.mapIndexed { i, level ->
            val days = if (i == chain.lastIndex) {
                ChronoUnit.DAYS.between(cursor, examDate).toInt()
            } else {
                (totalDays * weights[i] / sum).coerceAtLeast(1)
            }
            val span = LevelSpan(level, cursor, cursor.plusDays((days - 1).coerceAtLeast(0).toLong()))
            cursor = span.to.plusDays(1)
            span
        }
    }

    private fun roundUpTo5(v: Int) = ((v + 4) / 5) * 5
}

/** What the learner did today, to tick plan tasks automatically. */
data class TodayActivity(
    val cardsReviewed: Int = 0,
    /** Questions answered today per Part (any session). */
    val answeredByPart: Map<Int, Int> = emptyMap(),
    /** Questions answered today while re-doing the mistake notebook. */
    val mistakesRedone: Int = 0,
    /** Kinds of tests finished today (MINI, FULL…). */
    val finishedTests: Set<AttemptKind> = emptySet(),
    /** Cards that can still be studied today (due + new allowed); null = unknown. */
    val cardsAvailable: Int? = null,
    /** Sentences checked today in dictation / shadowing. */
    val dictationSentences: Int = 0,
    val shadowingSentences: Int = 0,
    /** Speaking / Writing answers saved today. */
    val speakingAnswers: Int = 0,
    val writingAnswers: Int = 0,
)

data class TaskProgress(val done: Int, val target: Int) {
    val complete: Boolean get() = done >= target
}

object PlanProgress {
    fun of(type: PlanTaskType, spec: TaskSpec, today: TodayActivity): TaskProgress {
        var target = spec.count.coerceAtLeast(1)
        if (type == PlanTaskType.VOCAB && today.cardsAvailable != null) {
            // Never ask for more cards than the deck can give today (daily new-card limit).
            target = minOf(target, today.cardsReviewed + today.cardsAvailable).coerceAtLeast(1)
        }
        val done = when (type) {
            PlanTaskType.VOCAB -> today.cardsReviewed
            PlanTaskType.GRAMMAR, PlanTaskType.PRACTICE -> spec.part?.let { today.answeredByPart[it] } ?: 0
            PlanTaskType.MISTAKES -> today.mistakesRedone
            PlanTaskType.DICTATION -> today.dictationSentences
            PlanTaskType.SHADOWING -> today.shadowingSentences
            PlanTaskType.SPEAKING -> today.speakingAnswers
            PlanTaskType.WRITING -> today.writingAnswers
            PlanTaskType.MINI_TEST ->
                return TaskProgress(if (AttemptKind.MINI in today.finishedTests) 1 else 0, 1)
            PlanTaskType.FULL_TEST ->
                return TaskProgress(if (AttemptKind.FULL in today.finishedTests) 1 else 0, 1)
            else -> 0
        }
        return TaskProgress(done.coerceAtMost(target), target)
    }
}
