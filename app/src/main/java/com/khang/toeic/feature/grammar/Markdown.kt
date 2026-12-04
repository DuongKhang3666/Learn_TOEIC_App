package com.khang.toeic.feature.grammar

/** The Markdown subset used by grammar lessons (spec 5.6). Pure, so it is unit-tested. */
sealed interface MdBlock {
    data class Heading(val level: Int, val text: String) : MdBlock
    data class Paragraph(val text: String) : MdBlock
    data class BulletList(val items: List<String>) : MdBlock
    data class OrderedList(val items: List<String>) : MdBlock
    data class Quote(val text: String) : MdBlock
    data class Table(val header: List<String>, val rows: List<List<String>>) : MdBlock
    data object Rule : MdBlock
}

/** Inline span: plain text, **bold**, *italic*, ***both*** or `code`. */
data class MdSpan(val text: String, val bold: Boolean = false, val italic: Boolean = false, val code: Boolean = false)

object Markdown {

    private val HEADING = Regex("^(#{1,6})\\s+(.*)$")
    private val BULLET = Regex("^\\s*[-*+]\\s+(.*)$")
    private val ORDERED = Regex("^\\s*\\d+[.)]\\s+(.*)$")
    private val TABLE_SEPARATOR = Regex("^\\s*\\|?\\s*:?-{3,}:?\\s*(\\|\\s*:?-{3,}:?\\s*)*\\|?\\s*$")
    private val RULE = Regex("^\\s*(-{3,}|\\*{3,}|_{3,})\\s*$")

    fun parse(source: String): List<MdBlock> {
        val lines = source.replace("\r\n", "\n").split("\n")
        val blocks = mutableListOf<MdBlock>()
        var i = 0
        while (i < lines.size) {
            val line = lines[i]
            when {
                line.isBlank() -> i++
                HEADING.matches(line) -> {
                    val m = HEADING.find(line)!!
                    blocks += MdBlock.Heading(m.groupValues[1].length, m.groupValues[2].trim())
                    i++
                }
                RULE.matches(line) -> {
                    blocks += MdBlock.Rule
                    i++
                }
                line.trimStart().startsWith("|") && i + 1 < lines.size && TABLE_SEPARATOR.matches(lines[i + 1]) -> {
                    val header = cells(line)
                    i += 2
                    val rows = mutableListOf<List<String>>()
                    while (i < lines.size && lines[i].trimStart().startsWith("|")) {
                        rows += cells(lines[i]).let { r -> List(header.size) { r.getOrElse(it) { "" } } }
                        i++
                    }
                    blocks += MdBlock.Table(header, rows)
                }
                line.trimStart().startsWith(">") -> {
                    val text = mutableListOf<String>()
                    while (i < lines.size && lines[i].trimStart().startsWith(">")) {
                        text += lines[i].trimStart().removePrefix(">").trim()
                        i++
                    }
                    blocks += MdBlock.Quote(text.joinToString(" ").trim())
                }
                BULLET.matches(line) -> {
                    val items = mutableListOf<String>()
                    while (i < lines.size && BULLET.matches(lines[i])) {
                        items += BULLET.find(lines[i])!!.groupValues[1].trim()
                        i++
                    }
                    blocks += MdBlock.BulletList(items)
                }
                ORDERED.matches(line) -> {
                    val items = mutableListOf<String>()
                    while (i < lines.size && ORDERED.matches(lines[i])) {
                        items += ORDERED.find(lines[i])!!.groupValues[1].trim()
                        i++
                    }
                    blocks += MdBlock.OrderedList(items)
                }
                else -> {
                    val text = mutableListOf<String>()
                    while (i < lines.size && lines[i].isNotBlank() && !startsBlock(lines, i)) {
                        text += lines[i].trim()
                        i++
                    }
                    blocks += MdBlock.Paragraph(text.joinToString(" "))
                }
            }
        }
        return blocks
    }

    private fun startsBlock(lines: List<String>, i: Int): Boolean {
        val line = lines[i]
        return HEADING.matches(line) || BULLET.matches(line) || ORDERED.matches(line) ||
            line.trimStart().startsWith(">") || RULE.matches(line) ||
            (line.trimStart().startsWith("|") && i + 1 < lines.size && TABLE_SEPARATOR.matches(lines[i + 1]))
    }

    private fun cells(row: String): List<String> =
        row.trim().removePrefix("|").removeSuffix("|").split("|").map { it.trim() }

    /** Splits inline emphasis (nesting allowed: *a **b** c*); unmatched markers are kept as text. */
    fun inline(text: String): List<MdSpan> = inline(text, bold = false, italic = false)

    private fun inline(text: String, bold: Boolean, italic: Boolean): List<MdSpan> {
        val spans = mutableListOf<MdSpan>()
        val plain = StringBuilder()
        fun flush() {
            if (plain.isNotEmpty()) {
                spans += MdSpan(plain.toString(), bold, italic)
                plain.clear()
            }
        }
        fun nested(inner: String, b: Boolean, it: Boolean) {
            flush()
            spans += inline(inner, b, it)
        }
        var i = 0
        while (i < text.length) {
            if (text.startsWith("***", i)) {
                val end = text.indexOf("***", i + 3)
                if (end > i + 3) {
                    nested(text.substring(i + 3, end), true, true)
                    i = end + 3
                    continue
                }
                // "***Bold** rest*": an italic run that starts with a bold one.
                val italicEnd = closingSingleStar(text, i + 1)
                if (italicEnd > i + 1) {
                    nested(text.substring(i + 1, italicEnd), bold, true)
                    i = italicEnd + 1
                    continue
                }
            }
            if (text.startsWith("**", i)) {
                val end = text.indexOf("**", i + 2)
                if (end > i + 2) {
                    nested(text.substring(i + 2, end), true, italic)
                    i = end + 2
                    continue
                }
            }
            if (text[i] == '*' && !text.startsWith("**", i)) {
                val end = closingSingleStar(text, i + 1)
                if (end > i + 1) {
                    nested(text.substring(i + 1, end), bold, true)
                    i = end + 1
                    continue
                }
            }
            if (text[i] == '`') {
                val end = text.indexOf('`', i + 1)
                if (end > i + 1) {
                    flush()
                    spans += MdSpan(text.substring(i + 1, end), bold, italic, code = true)
                    i = end + 1
                    continue
                }
            }
            plain.append(text[i])
            i++
        }
        flush()
        return spans
    }

    /** The `*` closing an italic run, skipping over **bold** runs inside it; -1 if none. */
    private fun closingSingleStar(text: String, from: Int): Int {
        var j = from
        while (j < text.length) {
            if (text.startsWith("**", j)) {
                val close = text.indexOf("**", j + 2)
                if (close < 0) return -1
                j = close + 2
                continue
            }
            if (text[j] == '*') return j
            j++
        }
        return -1
    }
}
