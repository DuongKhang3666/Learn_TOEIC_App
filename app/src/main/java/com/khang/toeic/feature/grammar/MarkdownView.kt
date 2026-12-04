package com.khang.toeic.feature.grammar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun MarkdownView(source: String, modifier: Modifier = Modifier) {
    val blocks = remember(source) { Markdown.parse(source) }
    val codeBackground = MaterialTheme.colorScheme.surfaceContainerHighest
    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        blocks.forEach { block ->
            when (block) {
                is MdBlock.Heading -> Text(
                    styled(block.text, codeBackground),
                    style = when (block.level) {
                        1 -> MaterialTheme.typography.headlineSmall
                        2 -> MaterialTheme.typography.titleLarge
                        else -> MaterialTheme.typography.titleMedium
                    },
                    color = if (block.level <= 2) MaterialTheme.colorScheme.primary else Color.Unspecified,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = if (block.level == 1) 0.dp else 8.dp),
                )
                is MdBlock.Paragraph -> Text(styled(block.text, codeBackground), style = MaterialTheme.typography.bodyLarge)
                is MdBlock.BulletList -> ListBlock(block.items.map { "•" to it }, codeBackground)
                is MdBlock.OrderedList -> ListBlock(block.items.mapIndexed { i, s -> "${i + 1}." to s }, codeBackground)
                is MdBlock.Quote -> Row(Modifier.height(IntrinsicSize.Min)) {
                    Box(
                        Modifier
                            .width(4.dp)
                            .fillMaxHeight()
                            .background(MaterialTheme.colorScheme.tertiary),
                    )
                    Text(
                        styled(block.text, codeBackground),
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier
                            .background(MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.4f))
                            .padding(12.dp)
                            .fillMaxWidth(),
                    )
                }
                is MdBlock.Table -> TableBlock(block, codeBackground)
                MdBlock.Rule -> HorizontalDivider()
            }
        }
    }
}

@Composable
private fun ListBlock(items: List<Pair<String, String>>, codeBackground: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        items.forEach { (marker, text) ->
            Row {
                Text(marker, style = MaterialTheme.typography.bodyLarge, modifier = Modifier.width(28.dp))
                Text(styled(text, codeBackground), style = MaterialTheme.typography.bodyLarge, modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun TableBlock(table: MdBlock.Table, codeBackground: Color) {
    val border = MaterialTheme.colorScheme.outlineVariant
    // Wide tables scroll sideways instead of squeezing every column.
    Box(
        Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
    ) {
        // Same width for a column in every row, from its longest cell (approximate, no measuring pass).
        val widths = table.header.indices.map { c ->
            val longest = (listOf(table.header) + table.rows).maxOf { row -> row.getOrElse(c) { "" }.length }
            (longest * CHAR_WIDTH_DP + CELL_PADDING_DP).coerceIn(MIN_COL_DP, MAX_COL_DP).dp
        }
        Column(Modifier.border(1.dp, border, MaterialTheme.shapes.small)) {
            TableRow(table.header, widths, header = true, codeBackground)
            table.rows.forEach { row ->
                HorizontalDivider(color = border)
                TableRow(row, widths, header = false, codeBackground)
            }
        }
    }
}

@Composable
private fun TableRow(cells: List<String>, widths: List<Dp>, header: Boolean, codeBackground: Color) {
    Row(
        Modifier
            .height(IntrinsicSize.Min)
            .then(if (header) Modifier.background(MaterialTheme.colorScheme.secondaryContainer) else Modifier),
    ) {
        cells.forEachIndexed { c, cell ->
            Text(
                styled(cell, codeBackground),
                style = MaterialTheme.typography.bodyMedium.merge(TextStyle(fontWeight = if (header) FontWeight.Bold else null)),
                modifier = Modifier
                    .width(widths[c])
                    .padding(8.dp),
            )
        }
    }
}

private const val CHAR_WIDTH_DP = 7.5f
private const val CELL_PADDING_DP = 16f
private const val MIN_COL_DP = 72f
private const val MAX_COL_DP = 220f

private fun styled(text: String, codeBackground: Color): AnnotatedString = buildAnnotatedString {
    Markdown.inline(text).forEach { span ->
        val style = SpanStyle(
            fontWeight = if (span.bold) FontWeight.Bold else null,
            fontStyle = if (span.italic) FontStyle.Italic else null,
            fontFamily = if (span.code) FontFamily.Monospace else null,
            background = if (span.code) codeBackground else Color.Unspecified,
        )
        withStyle(style) { append(span.text) }
    }
}
