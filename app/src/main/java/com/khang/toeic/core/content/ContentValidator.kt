package com.khang.toeic.core.content

import com.khang.toeic.core.model.ContentBundle
import com.khang.toeic.core.model.ContentUsage
import com.khang.toeic.core.model.QuestionGroup
import com.khang.toeic.core.model.SwSkill
import com.khang.toeic.core.model.TestType
import kotlin.math.abs

data class ValidationReport(
    val errors: List<String>,
    val warnings: List<String>,
) {
    val isValid: Boolean get() = errors.isEmpty()
}

/**
 * Checks bundled content against the TOEIC format rules (spec 2 and 8.3). Errors block seeding;
 * warnings are shown on the debug screen. Pure Kotlin so it runs in JVM unit tests.
 */
class ContentValidator {

    fun validate(bundle: ContentBundle): ValidationReport {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()
        val ctx = Ctx(errors, warnings)

        if (bundle.version < 1) errors += "manifest: version phải >= 1"

        validateGroups(bundle, ctx)
        validateVocab(bundle, ctx)
        validateGrammar(bundle, ctx)
        validateSwTasks(bundle, ctx)
        validateTests(bundle, ctx)
        validateRoadmap(bundle, ctx)
        checkAnswerDistribution(bundle, ctx)

        return ValidationReport(errors, warnings)
    }

    private class Ctx(val errors: MutableList<String>, val warnings: MutableList<String>) {
        fun err(where: String, msg: String) { errors += "$where: $msg" }
        fun warn(where: String, msg: String) { warnings += "$where: $msg" }
    }

    private fun duplicates(ids: List<String>): Set<String> =
        ids.groupingBy { it }.eachCount().filterValues { it > 1 }.keys

    // ---------------------------------------------------------------- Listening & Reading

    private fun validateGroups(bundle: ContentBundle, ctx: Ctx) {
        duplicates(bundle.groups.map { it.id }).forEach { ctx.err(it, "trùng id nhóm câu hỏi") }
        duplicates(bundle.groups.flatMap { g -> g.questions.map { it.id } })
            .forEach { ctx.err(it, "trùng id câu hỏi") }
        bundle.groups.forEach { validateGroup(it, ctx) }
    }

    private fun validateGroup(g: QuestionGroup, ctx: Ctx) {
        val id = g.id
        if (g.part !in 1..7) {
            ctx.err(id, "part phải từ 1 đến 7 (đang là ${g.part})")
            return
        }
        if (g.difficulty !in 1..5) ctx.err(id, "difficulty phải từ 1 đến 5")
        if (g.topic.isBlank()) ctx.err(id, "thiếu topic")
        if (g.questions.isEmpty()) {
            ctx.err(id, "không có câu hỏi")
            return
        }

        val listening = g.part <= 4
        if (listening && g.passages.isNotEmpty()) ctx.err(id, "Part ${g.part} không được có passages")
        if (!listening && g.transcript.isNotEmpty()) ctx.err(id, "Part ${g.part} không được có transcript")
        g.transcript.forEachIndexed { i, line ->
            if (line.text.isBlank()) ctx.err(id, "transcript dòng ${i + 1} rỗng")
            if (line.speaker.isBlank()) ctx.err(id, "transcript dòng ${i + 1} thiếu speaker")
        }
        g.passages.forEachIndexed { i, p ->
            if (p.text.isBlank()) ctx.err(id, "passage ${i + 1} rỗng")
            if (p.type.isBlank()) ctx.err(id, "passage ${i + 1} thiếu type")
        }
        g.graphic?.let { graphic ->
            if (graphic.columns.isEmpty()) ctx.err(id, "graphic không có cột")
            graphic.rows.forEachIndexed { i, row ->
                if (row.size != graphic.columns.size) {
                    ctx.err(id, "graphic hàng ${i + 1} có ${row.size} ô, cần ${graphic.columns.size}")
                }
            }
        }

        val n = g.questions.size
        when (g.part) {
            1 -> {
                if (n != 1) ctx.err(id, "Part 1 cần đúng 1 câu/nhóm")
                if (g.imageRef == null && g.imageDescription.isNullOrBlank()) {
                    ctx.err(id, "Part 1 cần imageRef hoặc imageDescription")
                }
            }
            2 -> {
                if (n != 1) ctx.err(id, "Part 2 cần đúng 1 câu/nhóm")
                if (g.transcript.isEmpty()) ctx.err(id, "Part 2 cần transcript (câu hỏi được đọc)")
            }
            3 -> {
                if (n != 3) ctx.err(id, "Part 3 cần đúng 3 câu/hội thoại")
                if (g.transcript.size < 2) ctx.err(id, "Part 3 cần hội thoại >= 2 lượt nói")
                if (g.transcript.map { it.speaker }.distinct().size < 2) {
                    ctx.err(id, "Part 3 cần ít nhất 2 người nói")
                }
            }
            4 -> {
                if (n != 3) ctx.err(id, "Part 4 cần đúng 3 câu/bài nói")
                if (g.transcript.isEmpty()) ctx.err(id, "Part 4 cần transcript")
            }
            5 -> {
                if (n != 1) ctx.err(id, "Part 5 cần đúng 1 câu/nhóm")
            }
            6 -> {
                if (n != 4) ctx.err(id, "Part 6 cần đúng 4 câu/đoạn")
                if (g.passages.size != 1) {
                    ctx.err(id, "Part 6 cần đúng 1 passage")
                } else {
                    (1..n).forEach { k ->
                        if ("[[$k]]" !in g.passages[0].text) ctx.err(id, "Part 6 thiếu chỗ trống [[$k]]")
                    }
                }
            }
            7 -> when (g.passages.size) {
                0 -> ctx.err(id, "Part 7 cần passages")
                1 -> if (n !in 2..4) ctx.err(id, "Part 7 đoạn đơn cần 2–4 câu (đang có $n)")
                2, 3 -> if (n != 5) ctx.err(id, "Part 7 đoạn kép/ba cần đúng 5 câu (đang có $n)")
                else -> ctx.err(id, "Part 7 tối đa 3 passages")
            }
        }

        g.questions.forEach { q ->
            val qid = q.id
            val expectedOptions = if (g.part == 2) 3 else 4
            if (q.options.size != expectedOptions) {
                ctx.err(qid, "cần $expectedOptions phương án (đang có ${q.options.size})")
            }
            if (q.options.any { it.isBlank() }) ctx.err(qid, "có phương án rỗng")
            if (q.options.map { it.trim().lowercase() }.distinct().size != q.options.size) {
                ctx.err(qid, "có phương án trùng nhau")
            }
            if (q.answer !in q.options.indices) ctx.err(qid, "answer ${q.answer} nằm ngoài các phương án")
            if (q.explanationVi.isBlank()) ctx.err(qid, "thiếu explanationVi")
            if (q.difficulty !in 1..5) ctx.err(qid, "difficulty phải từ 1 đến 5")
            when (g.part) {
                1, 2, 6 -> if (q.stem != null) ctx.err(qid, "Part ${g.part} không dùng stem")
                5 -> if (q.stem?.contains(BLANK) != true) ctx.err(qid, "Part 5 stem cần chỗ trống '$BLANK'")
                else -> if (q.stem.isNullOrBlank()) ctx.err(qid, "Part ${g.part} cần stem")
            }
        }
    }

    // ---------------------------------------------------------------- Vocab & grammar

    private fun validateVocab(bundle: ContentBundle, ctx: Ctx) {
        duplicates(bundle.vocab.map { it.id }).forEach { ctx.err(it, "trùng id từ vựng") }
        bundle.vocab.groupBy { it.word.lowercase() to it.pos }
            .filterValues { it.size > 1 }
            .forEach { (key, items) -> ctx.warn(items.first().id, "từ '${key.first}' (${key.second}) bị lặp") }
        bundle.vocab.forEach { v ->
            if (v.word.isBlank()) ctx.err(v.id, "thiếu word")
            if (v.pos.isBlank()) ctx.err(v.id, "thiếu pos")
            if (v.meaningVi.isBlank()) ctx.err(v.id, "thiếu meaningVi")
            if (v.topic.isBlank()) ctx.err(v.id, "thiếu topic")
            if (v.level !in 0..5) ctx.err(v.id, "level phải từ 0 đến 5")
            if (v.exampleEn.isNullOrBlank()) ctx.warn(v.id, "chưa có câu ví dụ")
        }
    }

    private fun validateGrammar(bundle: ContentBundle, ctx: Ctx) {
        duplicates(bundle.grammar.map { it.id }).forEach { ctx.err(it, "trùng id ngữ pháp") }
        val usedTags = bundle.groups.flatMap { g -> g.questions.mapNotNull { it.skillTag } }.toSet()
        bundle.grammar.forEach { t ->
            if (t.title.isBlank()) ctx.err(t.id, "thiếu title")
            if (t.contentMd.isBlank()) ctx.err(t.id, "thiếu contentMd")
            if (t.level !in 0..5) ctx.err(t.id, "level phải từ 0 đến 5")
            if (t.skillTag.isBlank()) ctx.err(t.id, "thiếu skillTag")
            else if (t.skillTag !in usedTags) ctx.warn(t.id, "chưa có câu hỏi nào gắn skillTag '${t.skillTag}'")
        }
    }

    // ---------------------------------------------------------------- Speaking & Writing

    private fun validateSwTasks(bundle: ContentBundle, ctx: Ctx) {
        duplicates(bundle.swTasks.map { it.id }).forEach { ctx.err(it, "trùng id đề Nói/Viết") }
        bundle.swTasks.forEach { t ->
            val id = t.id
            val maxNo = if (t.skill == SwSkill.SPEAKING) 11 else 8
            if (t.taskNo !in 1..maxNo) ctx.err(id, "taskNo phải từ 1 đến $maxNo")
            if (t.prompt.isBlank()) ctx.err(id, "thiếu prompt")
            if (t.sampleAnswer.isBlank()) ctx.err(id, "thiếu sampleAnswer")
            if (t.prepSec < 0) ctx.err(id, "prepSec không được âm")
            if (t.responseSec <= 0) ctx.err(id, "responseSec phải > 0")
            if (t.difficulty !in 1..5) ctx.err(id, "difficulty phải từ 1 đến 5")
            val needsPicture = (t.skill == SwSkill.SPEAKING && t.taskNo in 3..4) ||
                (t.skill == SwSkill.WRITING && t.taskNo in 1..5)
            if (needsPicture && t.imageRef == null && t.imageDescription.isNullOrBlank()) {
                ctx.err(id, "cần imageRef hoặc imageDescription")
            }
            val needsInfo = (t.skill == SwSkill.SPEAKING && t.taskNo in 8..10) ||
                (t.skill == SwSkill.WRITING && t.taskNo in 6..7)
            if (needsInfo && t.infoText.isNullOrBlank()) ctx.err(id, "cần infoText")
            if (t.skill == SwSkill.WRITING && t.taskNo in 1..5 && t.requiredWords.size != 2) {
                ctx.err(id, "Writing Q1–5 cần đúng 2 requiredWords")
            }
        }
        bundle.swTasks.groupBy { it.setId to it.skill }.forEach { (key, tasks) ->
            val expected = if (key.second == SwSkill.SPEAKING) 11 else 8
            val nos = tasks.map { it.taskNo }.toSet()
            if (nos.size != expected) ctx.warn(key.first, "bộ ${key.second} chưa đủ $expected câu (có ${nos.size})")
        }
    }

    // ---------------------------------------------------------------- Tests & roadmap

    private fun validateTests(bundle: ContentBundle, ctx: Ctx) {
        duplicates(bundle.tests.map { it.id }).forEach { ctx.err(it, "trùng id đề thi") }
        val groups = bundle.groups.associateBy { it.id }
        val swTasks = bundle.swTasks.associateBy { it.id }
        bundle.tests.forEach { t ->
            if (t.items.isEmpty()) ctx.err(t.id, "đề không có câu nào")
            if (t.durationSec <= 0) ctx.err(t.id, "durationSec phải > 0")
            duplicates(t.items).forEach { ctx.err(t.id, "mục '$it' bị lặp trong đề") }
            val isSw = t.type == TestType.SPEAKING || t.type == TestType.WRITING
            t.items.forEach { item ->
                if (isSw) {
                    val task = swTasks[item]
                    if (task == null) ctx.err(t.id, "không tìm thấy đề Nói/Viết '$item'")
                    else if (task.skill.name != t.type.name) ctx.err(t.id, "'$item' không phải đề ${t.type}")
                } else {
                    val g = groups[item]
                    if (g == null) {
                        ctx.err(t.id, "không tìm thấy nhóm câu hỏi '$item'")
                    } else {
                        if (t.type == TestType.LISTENING && g.part > 4) ctx.err(t.id, "'$item' không phải Listening")
                        if (t.type == TestType.READING && g.part < 5) ctx.err(t.id, "'$item' không phải Reading")
                    }
                }
            }
            if (!isSw) {
                val parts = t.items.mapNotNull { groups[it]?.part }
                if (parts != parts.sorted()) ctx.warn(t.id, "các Part không theo thứ tự tăng dần")
                if (t.type == TestType.FULL && t.items.any { groups[it]?.usage == ContentUsage.PRACTICE }) {
                    ctx.warn(t.id, "full test đang dùng câu PRACTICE (sẽ bị lộ khi luyện tập)")
                }
                if (t.type != TestType.PLACEMENT && t.items.any { groups[it]?.usage == ContentUsage.PLACEMENT }) {
                    ctx.warn(t.id, "đề đang dùng câu PLACEMENT (chỉ dành cho bài test đầu vào)")
                }
            }
        }
    }

    private fun validateRoadmap(bundle: ContentBundle, ctx: Ctx) {
        duplicates(bundle.roadmap.map { it.id }).forEach { ctx.err(it, "trùng id unit") }
        val grammarIds = bundle.grammar.map { it.id }.toSet()
        val testIds = bundle.tests.map { it.id }.toSet()
        bundle.roadmap.forEach { u ->
            if (u.level !in 0..5) ctx.err(u.id, "level phải từ 0 đến 5")
            if (u.title.isBlank()) ctx.err(u.id, "thiếu title")
            u.grammarTopicIds.filterNot { it in grammarIds }
                .forEach { ctx.err(u.id, "không tìm thấy chủ đề ngữ pháp '$it'") }
            u.unitTestId?.let { if (it !in testIds) ctx.err(u.id, "không tìm thấy đề '$it'") }
            u.practice.forEach { p ->
                if (p.part !in 1..7) ctx.err(u.id, "practice part phải từ 1 đến 7")
                if (p.count <= 0) ctx.err(u.id, "practice count phải > 0")
                if (p.difficultyMin > p.difficultyMax) ctx.err(u.id, "difficultyMin > difficultyMax")
            }
        }
    }

    /** Correct answers should be spread evenly over A–D (spec 8.3, ±5% target; warn at ±10%). */
    private fun checkAnswerDistribution(bundle: ContentBundle, ctx: Ctx) {
        bundle.groups.groupBy { it.part }.forEach { (part, groups) ->
            val answers = groups.flatMap { g -> g.questions.map { it.answer } }
            if (answers.size < MIN_FOR_DISTRIBUTION) return@forEach
            val optionCount = if (part == 2) 3 else 4
            val expected = 1.0 / optionCount
            (0 until optionCount).forEach { idx ->
                val share = answers.count { it == idx }.toDouble() / answers.size
                if (abs(share - expected) > 0.10) {
                    ctx.warn(
                        "Part $part",
                        "đáp án ${'A' + idx} chiếm ${(share * 100).toInt()}% (kỳ vọng ~${(expected * 100).toInt()}%)",
                    )
                }
            }
        }
    }

    companion object {
        /** TOEIC prints the Part 5 blank as a row of dashes. */
        const val BLANK = "-------"
        private const val MIN_FOR_DISTRIBUTION = 8
    }
}
