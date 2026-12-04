package com.khang.toeic.feature.grammar

import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MarkdownTest {

    @Test
    fun parse_blocks() {
        val md = """
            # Title

            Intro line one
            continues here.

            ## Table
            | A | B |
            |---|:---:|
            | 1 | 2 |
            | 3 |

            - one
            - two

            1. first
            2. second

            > note **bold**
            > more

            ---
        """.trimIndent()
        val blocks = Markdown.parse(md)
        assertEquals(
            listOf(
                MdBlock.Heading(1, "Title"),
                MdBlock.Paragraph("Intro line one continues here."),
                MdBlock.Heading(2, "Table"),
                MdBlock.Table(listOf("A", "B"), listOf(listOf("1", "2"), listOf("3", ""))),
                MdBlock.BulletList(listOf("one", "two")),
                MdBlock.OrderedList(listOf("first", "second")),
                MdBlock.Quote("note **bold** more"),
                MdBlock.Rule,
            ),
            blocks,
        )
    }

    @Test
    fun inline_emphasis() {
        assertEquals(
            listOf(
                MdSpan("a "),
                MdSpan("b", bold = true),
                MdSpan(" "),
                MdSpan("c", italic = true),
                MdSpan(" "),
                MdSpan("d", bold = true, italic = true),
                MdSpan(" "),
                MdSpan("e", code = true),
            ),
            Markdown.inline("a **b** *c* ***d*** `e`"),
        )
    }

    @Test
    fun inline_nestedBoldInsideItalic() {
        assertEquals(
            listOf(
                MdSpan("the ", italic = true),
                MdSpan("registration", bold = true, italic = true),
                MdSpan(", several ", italic = true),
                MdSpan("applicants", bold = true, italic = true),
            ),
            Markdown.inline("*the **registration**, several **applicants***"),
        )
        assertEquals(
            listOf(MdSpan("Registration", bold = true, italic = true), MdSpan(" is required.", italic = true)),
            Markdown.inline("***Registration** is required.*"),
        )
    }

    @Test
    fun inline_unmatchedMarkersStayText() {
        assertEquals(listOf(MdSpan("5 * 3 = 15")), Markdown.inline("5 * 3 = 15"))
        assertTrue(Markdown.inline("").isEmpty())
    }

    @Test
    fun bundledLessonsParse() {
        // Every bundled lesson must render to something (guards against format drift).
        val json = java.io.File("src/main/assets/content/grammar_sample.json").readText()
        val bodies = kotlinx.serialization.json.Json.parseToJsonElement(json).jsonArray
            .map { it.jsonObject.getValue("contentMd").jsonPrimitive.content }
        assertTrue(bodies.isNotEmpty())
        bodies.forEach { body ->
            val blocks = Markdown.parse(body)
            assertTrue(blocks.first() is MdBlock.Heading)
            assertTrue(blocks.size > 3)
        }
    }
}
