package com.khang.toeic.feature.vocab

import com.khang.toeic.core.designsystem.theme.IpaTextStyle
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.khang.toeic.R
import com.khang.toeic.core.data.WordStatus
import com.khang.toeic.core.model.VocabItem

@StringRes
fun topicNameRes(topic: String): Int? = when (topic) {
    "office" -> R.string.topic_office
    "contracts" -> R.string.topic_contracts
    "marketing" -> R.string.topic_marketing
    "finance" -> R.string.topic_finance
    "hr" -> R.string.topic_hr
    "travel" -> R.string.topic_travel
    "general" -> R.string.topic_general
    "shipping" -> R.string.topic_shipping
    "manufacturing" -> R.string.topic_manufacturing
    "technology" -> R.string.topic_technology
    "dining" -> R.string.topic_dining
    "health" -> R.string.topic_health
    "housing" -> R.string.topic_housing
    "events" -> R.string.topic_events
    "retail" -> R.string.topic_retail
    "mine" -> R.string.topic_mine
    "other" -> R.string.topic_other
    else -> null
}

@Composable
fun topicName(topic: String): String = topicNameRes(topic)?.let { stringResource(it) } ?: topic.replaceFirstChar { it.uppercase() }

@StringRes
fun WordStatus.labelRes(): Int = when (this) {
    WordStatus.UNSTARTED -> R.string.word_status_unstarted
    WordStatus.NEW -> R.string.word_status_new
    WordStatus.LEARNING -> R.string.word_status_learning
    WordStatus.KNOWN -> R.string.word_status_known
}

@Composable
fun StatusBadge(status: WordStatus) {
    val (bg, fg) = when (status) {
        WordStatus.UNSTARTED -> MaterialTheme.colorScheme.surfaceContainerHighest to MaterialTheme.colorScheme.onSurfaceVariant
        WordStatus.NEW -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        WordStatus.LEARNING -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        WordStatus.KNOWN -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
    }
    Surface(color = bg, contentColor = fg, shape = MaterialTheme.shapes.small) {
        Text(stringResource(status.labelRes()), style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
    }
}

/** "10 ph", "3 giờ", "4 ngày", "2,5 th" — time until a card is due. */
@Composable
fun intervalLabel(ms: Long): String {
    val minutes = ms / 60_000.0
    return when {
        minutes < 60 -> stringResource(R.string.interval_minutes, maxOf(1, Math.round(minutes).toInt()))
        minutes < 60 * 24 -> stringResource(R.string.interval_hours, Math.round(minutes / 60).toInt())
        minutes < 60 * 24 * 30 -> stringResource(R.string.interval_days, Math.round(minutes / 1440).toInt())
        minutes < 60 * 24 * 365 -> stringResource(R.string.interval_months, "%.1f".format(minutes / 43_200))
        else -> stringResource(R.string.interval_years, "%.1f".format(minutes / 525_600))
    }
}

@Composable
fun WordHeader(item: VocabItem, onSpeak: () -> Unit, modifier: Modifier = Modifier, big: Boolean = false) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f, fill = false)) {
            Text(
                item.word,
                style = if (big) MaterialTheme.typography.displaySmall else MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
            )
            val ipa = listOfNotNull(item.ipaUs?.let { "US $it" }, item.ipaUk?.let { "UK $it" }).joinToString("  ·  ")
            Text(
                listOf(item.pos, ipa).filter { it.isNotBlank() }.joinToString("  ·  "),
                style = MaterialTheme.typography.bodyMedium.merge(IpaTextStyle),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        SpeakButton(onSpeak)
    }
}

@Composable
fun SpeakButton(onSpeak: () -> Unit) {
    IconButton(onClick = onSpeak) {
        Icon(painterResource(R.drawable.ic_volume), contentDescription = stringResource(R.string.vocab_speak))
    }
}

/** Meaning, definition, example and related words (the back of a flashcard / word detail). */
@Composable
fun WordBody(item: VocabItem, onSpeakExample: (String) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(item.meaningVi, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
        item.definitionEn?.let { Text(it, style = MaterialTheme.typography.bodyLarge, fontStyle = FontStyle.Italic) }
        item.exampleEn?.let { example ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(example, style = MaterialTheme.typography.bodyLarge)
                    item.exampleVi?.let { Text(it, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
                }
                SpeakButton { onSpeakExample(example) }
            }
        }
        RelatedLine(R.string.vocab_collocations, item.collocations)
        RelatedLine(R.string.vocab_word_family, item.wordFamily)
        RelatedLine(R.string.vocab_synonyms, item.synonyms)
    }
}

@Composable
private fun RelatedLine(@StringRes label: Int, values: List<String>) {
    if (values.isEmpty()) return
    Text(
        stringResource(label, values.joinToString(", ")),
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

