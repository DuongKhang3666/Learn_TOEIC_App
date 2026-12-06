package com.khang.toeic.feature.speakwrite

import android.content.Intent
import android.content.res.Resources
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.khang.toeic.R
import com.khang.toeic.feature.test.session.correctColor
import com.khang.toeic.core.model.SwTask
import com.khang.toeic.feature.speakwrite.domain.Remark
import com.khang.toeic.feature.speakwrite.domain.SwTaskType
import com.khang.toeic.feature.speakwrite.domain.Tone

/** Automatic rule-based feedback (weakness #5); null remarks = still checking. */
@Composable
fun CoachCard(remarks: List<Remark>?) {
    val res = LocalContext.current.resources
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(stringResource(R.string.coach_title), style = MaterialTheme.typography.titleSmall)
        if (remarks == null) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CircularProgressIndicator(Modifier.size(16.dp), strokeWidth = 2.dp)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.coach_checking), style = MaterialTheme.typography.bodySmall)
            }
            return
        }
        if (remarks.isEmpty()) {
            Text(stringResource(R.string.coach_empty), style = MaterialTheme.typography.bodySmall)
            return
        }
        remarks.sortedBy { it.tone != Tone.PROBLEM }.forEach { r ->
            Row(verticalAlignment = Alignment.Top) {
                Icon(
                    painterResource(
                        when (r.tone) {
                            Tone.GOOD -> R.drawable.ic_check
                            Tone.TIP -> R.drawable.ic_lightbulb
                            Tone.PROBLEM -> R.drawable.ic_close
                        },
                    ),
                    contentDescription = null,
                    tint = when (r.tone) {
                        Tone.GOOD -> correctColor()
                        Tone.TIP -> MaterialTheme.colorScheme.tertiary
                        Tone.PROBLEM -> MaterialTheme.colorScheme.error
                    },
                    modifier = Modifier.size(16.dp),
                )
                Spacer(Modifier.width(6.dp))
                Text(remarkText(res, r), style = MaterialTheme.typography.bodySmall)
            }
        }
        Text(stringResource(R.string.coach_disclaimer), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

fun remarkText(res: Resources, r: Remark): String = when (r) {
    is Remark.Length -> if (r.max != null) res.getString(R.string.coach_length_range, r.words, r.min, r.max) else res.getString(R.string.coach_length_min, r.words, r.min)
    is Remark.SentenceLength -> res.getString(R.string.coach_sentence_length, r.average, r.longest)
    is Remark.Repeated -> res.getString(R.string.coach_repeated, r.words.joinToString { "${it.first} ×${it.second}" })
    is Remark.Linking -> if (r.used.isEmpty()) res.getString(R.string.coach_linking_none, r.target)
    else res.getString(R.string.coach_linking, r.used.size, r.target, r.used.take(6).joinToString())
    is Remark.Phrases -> res.getString(R.string.coach_phrases, r.used, r.total)
    is Remark.Spelling -> if (r.words.isEmpty()) res.getString(R.string.coach_spelling_ok)
    else res.getString(R.string.coach_spelling, r.words.size, r.words.take(10).joinToString())
    is Remark.SpellingUnavailable -> res.getString(R.string.coach_spelling_unavailable)
    is Remark.Greeting -> when {
        r.greeting && r.closing -> res.getString(R.string.coach_greeting_ok)
        !r.greeting && !r.closing -> res.getString(R.string.coach_greeting_both)
        !r.greeting -> res.getString(R.string.coach_greeting_missing)
        else -> res.getString(R.string.coach_closing_missing)
    }
    is Remark.Questions -> res.getString(R.string.coach_questions, r.asked, r.required)
    is Remark.Paragraphs -> res.getString(R.string.coach_paragraphs, r.count, r.min)
    is Remark.Example -> res.getString(if (r.present) R.string.coach_example_ok else R.string.coach_example_missing)
    is Remark.Rate -> res.getString(R.string.coach_rate, r.wordsPerMinute)
    is Remark.Silence -> res.getString(R.string.coach_silence, r.percent)
    is Remark.Fillers -> if (r.found.isEmpty()) res.getString(R.string.coach_fillers_none)
    else res.getString(R.string.coach_fillers, r.found.joinToString { "\"${it.first}\" ×${it.second}" })
    is Remark.Keywords -> if (r.missing.isEmpty()) res.getString(R.string.coach_keywords_all, r.covered, r.total)
    else res.getString(R.string.coach_keywords, r.covered, r.total, r.missing.joinToString())
}

/** Plain-text report a teacher can read: task, answer, automatic remarks, self-score. */
fun teacherReport(res: Resources, task: SwTask, answer: String, remarks: List<Remark>, selfScore: Int?): String = buildString {
    val type = SwTaskType.of(task.skill, task.taskNo)
    appendLine(res.getString(R.string.coach_report_header, task.skill.name, task.taskNo))
    appendLine()
    appendLine(res.getString(R.string.coach_report_prompt))
    appendLine(task.prompt)
    task.infoText?.let { appendLine(); appendLine(it) }
    appendLine()
    appendLine(res.getString(R.string.coach_report_answer))
    appendLine(answer.ifBlank { "—" })
    appendLine()
    appendLine(res.getString(R.string.coach_report_auto))
    remarks.forEach { appendLine("- " + remarkText(res, it)) }
    appendLine()
    appendLine(res.getString(R.string.coach_report_self, selfScore?.toString() ?: "—", type.maxScore))
    appendLine(res.getString(R.string.coach_report_teacher))
}

@Composable
fun SendToTeacherButton(report: () -> String) {
    val context = LocalContext.current
    val chooserTitle = stringResource(R.string.coach_send)
    OutlinedButton(onClick = {
        val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, report())
        runCatching { context.startActivity(Intent.createChooser(send, chooserTitle)) }
    }) {
        Icon(painterResource(R.drawable.ic_share), contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp))
        Text(chooserTitle)
    }
}
