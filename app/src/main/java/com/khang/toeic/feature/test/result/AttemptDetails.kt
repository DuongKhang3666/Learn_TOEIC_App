package com.khang.toeic.feature.test.result

import com.khang.toeic.core.data.Attempt
import com.khang.toeic.core.data.AttemptAnswer
import com.khang.toeic.core.data.AttemptRepository
import com.khang.toeic.core.data.QuestionRepository
import com.khang.toeic.core.data.TestRepository
import com.khang.toeic.core.model.AttemptKind
import com.khang.toeic.core.scoring.AttemptScorer
import com.khang.toeic.core.scoring.ScoringMethod
import com.khang.toeic.core.scoring.TestScore
import com.khang.toeic.feature.test.session.SessionPage
import javax.inject.Inject

/** A finished attempt with everything the result and review screens need. */
data class AttemptDetails(
    val attempt: Attempt,
    val title: String,
    val pages: List<SessionPage>,
    val answers: Map<String, AttemptAnswer>,
    /** Recomputed from the answers for per-Part statistics. */
    val score: TestScore,
)

class AttemptDetailsLoader @Inject constructor(
    private val attempts: AttemptRepository,
    private val questions: QuestionRepository,
    private val tests: TestRepository,
) {
    suspend fun load(attemptId: Long): AttemptDetails? {
        val attempt = attempts.getAttempt(attemptId) ?: return null
        val groups = questions.getGroupsForQuestions(attempt.questionIds)
        var number = 1
        val pages = groups.map { g -> SessionPage(g, number).also { number += g.questions.size } }
        val answers = attempts.getAnswers(attemptId).associateBy { it.questionId }
        val method = if (attempt.kind == AttemptKind.PLACEMENT) ScoringMethod.IRT else ScoringMethod.TABLE
        val score = AttemptScorer.score(groups, answers.mapValues { it.value.selectedIndex }, method)
        val title = attempt.testId?.let { tests.getTest(it)?.title } ?: ""
        return AttemptDetails(attempt, title, pages, answers, score)
    }
}
