package com.khang.toeic.feature.stats

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import com.khang.toeic.core.designsystem.component.AnimatedProgressBar
import kotlin.math.roundToInt
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.khang.toeic.R
import com.khang.toeic.core.data.DayStat
import com.khang.toeic.core.designsystem.component.BackTopBar
import com.khang.toeic.core.designsystem.component.nameRes
import com.khang.toeic.core.scoring.ScoreLevel
import com.khang.toeic.feature.roadmap.domain.Forecast
import com.khang.toeic.feature.roadmap.domain.PartAccuracy
import com.khang.toeic.feature.roadmap.domain.ScoredResult
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianLayerRangeProvider
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianValueFormatter
import com.patrykandpatrick.vico.compose.cartesian.data.columnSeries
import com.patrykandpatrick.vico.compose.cartesian.data.lineSeries
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberColumnCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.common.ProvideVicoTheme
import com.patrykandpatrick.vico.compose.m3.common.rememberM3VicoTheme
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.TemporalAdjusters

@Composable
fun StatsScreen(onBack: () -> Unit, onStarted: (Long) -> Unit = {}, viewModel: StatsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    androidx.compose.runtime.LaunchedEffect(state.startedAttemptId) {
        state.startedAttemptId?.let {
            viewModel.onNavigated()
            onStarted(it)
        }
    }
    Scaffold(topBar = { BackTopBar(stringResource(R.string.stats_title), onBack) }) { padding ->
        if (state.loading) return@Scaffold
        ProvideVicoTheme(rememberM3VicoTheme()) {
            Column(
                Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                ScoreCard(state)
                LevelCard(state.xpLevel)
                Counters(state)
                Section(stringResource(R.string.stats_retention_title)) { RetentionBlock(state) }
                Section(stringResource(R.string.stats_forecast_title)) { DueForecast(state.dueForecast, state.today) }
                Section(stringResource(R.string.stats_badges_title)) { BadgeGrid(state.badges) }
                Section(stringResource(R.string.stats_score_chart)) { ScoreChart(state.scores) }
                Section(stringResource(R.string.stats_weak_title)) { WeakSpotList(state, viewModel::practice) }
                Section(stringResource(R.string.stats_accuracy_chart)) { AccuracyChart(state.partAccuracy) }
                Section(stringResource(R.string.stats_pace_title)) { PaceList(state.pace) }
                Section(stringResource(R.string.stats_heatmap)) { Heatmap(state.days, state.today) }
            }
        }
    }
}

@Composable
private fun LevelCard(level: XpLevel) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Icon(painterResource(R.drawable.ic_trophy), null, tint = MaterialTheme.colorScheme.primary)
                Text(stringResource(R.string.stats_level, level.level, stringResource(level.titleRes)), style = MaterialTheme.typography.titleMedium)
            }
            AnimatedProgressBar(progress = level.progress, modifier = Modifier.fillMaxWidth())
            Text(
                stringResource(R.string.stats_level_xp, level.xp, level.toNext),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun RetentionBlock(state: StatsUiState) {
    val (ok, all) = state.retention
    val target = (state.retentionTarget * 100).roundToInt()
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            when (state.retentionAdvice) {
                RetentionAdvice.TOO_FEW -> Text(stringResource(R.string.stats_retention_few, all, target), style = MaterialTheme.typography.bodyMedium)
                else -> {
                    Text(
                        stringResource(R.string.stats_retention_value, ok * 100 / all, target),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        stringResource(
                            when (state.retentionAdvice) {
                                RetentionAdvice.LOW -> R.string.stats_retention_low
                                RetentionAdvice.HIGH -> R.string.stats_retention_high
                                else -> R.string.stats_retention_ok
                            },
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
        }
    }
}

/** 14 bars, one per day; the number above each is the cards coming due that day. */
@Composable
private fun DueForecast(days: List<Int>, today: LocalDate) {
    if (days.isEmpty()) return
    val max = (days.maxOrNull() ?: 0).coerceAtLeast(1)
    val barColor = MaterialTheme.colorScheme.primary
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                stringResource(R.string.stats_forecast_sum, days.sum(), days.first()),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (days.sum() == 0) {
                Text(stringResource(R.string.stats_forecast_empty), style = MaterialTheme.typography.bodyMedium)
                return@Column
            }
            Row(Modifier.fillMaxWidth().height(120.dp), horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.Bottom) {
                days.forEachIndexed { i, n ->
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Bottom) {
                        if (n > 0) Text("$n", style = MaterialTheme.typography.labelSmall, maxLines = 1)
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .height((84f * n / max).dp.coerceAtLeast(2.dp))
                                .clip(RoundedCornerShape(topStart = 3.dp, topEnd = 3.dp))
                                .background(if (n == 0) MaterialTheme.colorScheme.surfaceContainerHighest else barColor.copy(alpha = if (i == 0) 1f else 0.7f)),
                        )
                        Text(today.plusDays(i.toLong()).dayOfMonth.toString(), style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun BadgeGrid(badges: List<Badge>) {
    val unlocked = badges.count { it.unlocked }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            stringResource(R.string.stats_badges_sub, unlocked, badges.size),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        badges.chunked(3).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                row.forEach { BadgeCell(it, Modifier.weight(1f)) }
                repeat(3 - row.size) { Spacer(Modifier.weight(1f)) }
            }
        }
    }
}

@Composable
private fun BadgeCell(badge: Badge, modifier: Modifier = Modifier) {
    val on = badge.unlocked
    Card(
        modifier,
        colors = CardDefaults.cardColors(
            containerColor = if (on) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceContainer,
        ),
    ) {
        Column(Modifier.fillMaxWidth().padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(
                painterResource(badge.kind.icon),
                null,
                tint = if (on) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.outline,
            )
            Text(
                stringResource(badge.kind.label, badge.goal),
                style = MaterialTheme.typography.labelMedium,
                textAlign = TextAlign.Center,
                color = if (on) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
            )
            if (!on) {
                Text(
                    stringResource(R.string.badge_value, badge.value.coerceAtMost(badge.goal), badge.goal),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline,
                )
            }
        }
    }
}

private val DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
private val SHORT_DATE: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM")

@Composable
private fun ScoreCard(state: StatsUiState) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(stringResource(R.string.home_score_now), style = MaterialTheme.typography.labelLarge)
            val current = state.current
            if (current == null) {
                Text(stringResource(R.string.stats_no_score), style = MaterialTheme.typography.bodyMedium)
            } else {
                Text("≈ ${current.score}", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold)
                Text(stringResource(R.string.result_range, current.low, current.high), style = MaterialTheme.typography.bodyMedium)
                val level = ScoreLevel.forTotal(current.score)
                Text(stringResource(R.string.level_label, level.index, stringResource(level.nameRes)), style = MaterialTheme.typography.titleMedium)
            }
            state.target?.let { Text(stringResource(R.string.home_target, it), style = MaterialTheme.typography.bodyMedium) }
            state.forecast?.let { ForecastText(it, state.target ?: 0) }
        }
    }
}

@Composable
private fun ForecastText(forecast: Forecast, target: Int) {
    val text = when (forecast) {
        Forecast.Reached -> stringResource(R.string.home_target_reached)
        Forecast.NotEnoughData -> stringResource(R.string.forecast_not_enough)
        Forecast.NoProgress -> stringResource(R.string.forecast_no_progress)
        is Forecast.On -> stringResource(R.string.forecast_on, forecast.pointsPerWeek, target, forecast.date.format(DATE))
    }
    Text(text, style = MaterialTheme.typography.bodyMedium)
}

@Composable
private fun Counters(state: StatsUiState) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Counter(stringResource(R.string.stats_streak), stringResource(R.string.stats_streak_value, state.streak.current, state.streak.longest), Modifier.weight(1f))
            Counter(stringResource(R.string.stats_xp), "${state.totalXp}", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Counter(stringResource(R.string.stats_words), "${state.knownWords}", Modifier.weight(1f))
            Counter(stringResource(R.string.stats_questions), "${state.totalQuestions}", Modifier.weight(1f))
            Counter(stringResource(R.string.stats_minutes), "${state.totalMinutes}", Modifier.weight(1f))
        }
    }
}

@Composable
private fun Counter(label: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier) {
        Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun Section(title: String, content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        content()
    }
}

@Composable
private fun Empty(text: String) {
    Text(text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
}

@Composable
private fun ScoreChart(scores: List<ScoredResult>) {
    if (scores.size < 2) {
        Empty(stringResource(R.string.stats_score_empty))
        return
    }
    val producer = remember { CartesianChartModelProducer() }
    LaunchedEffect(scores) {
        producer.runTransaction { lineSeries { series(scores.indices.toList(), scores.map { it.total.score }) } }
    }
    val dateFormatter = remember(scores) {
        CartesianValueFormatter { _, x, _ -> scores.getOrNull(x.toInt())?.date?.format(SHORT_DATE) ?: "" }
    }
    CartesianChartHost(
        chart = rememberCartesianChart(
            rememberLineCartesianLayer(rangeProvider = CartesianLayerRangeProvider.fixed(minY = 0.0, maxY = 990.0)),
            startAxis = VerticalAxis.rememberStart(),
            bottomAxis = HorizontalAxis.rememberBottom(valueFormatter = dateFormatter),
        ),
        modelProducer = producer,
        modifier = Modifier.fillMaxWidth().height(200.dp),
    )
}

@Composable
private fun AccuracyChart(accuracy: List<PartAccuracy>) {
    val measured = accuracy.filter { it.answered > 0 }
    if (measured.isEmpty()) {
        Empty(stringResource(R.string.stats_accuracy_empty))
        return
    }
    val producer = remember { CartesianChartModelProducer() }
    LaunchedEffect(measured) {
        producer.runTransaction {
            // Always all seven Parts, so bars keep the same width and position.
            val byPart = measured.associateBy { it.part }
            columnSeries { series((1..7).toList(), (1..7).map { p -> byPart[p]?.let { (it.ratio * 100).toInt() } ?: 0 }) }
        }
    }
    val partFormatter = remember { CartesianValueFormatter { _, x, _ -> "P${x.toInt()}" } }
    CartesianChartHost(
        chart = rememberCartesianChart(
            rememberColumnCartesianLayer(rangeProvider = CartesianLayerRangeProvider.fixed(minY = 0.0, maxY = 100.0)),
            startAxis = VerticalAxis.rememberStart(valueFormatter = CartesianValueFormatter.decimal(suffix = "%")),
            bottomAxis = HorizontalAxis.rememberBottom(valueFormatter = partFormatter),
        ),
        modelProducer = producer,
        modifier = Modifier.fillMaxWidth().height(200.dp),
    )
    Text(
        measured.joinToString("  ·  ") { "P${it.part}: ${it.correct}/${it.answered}" },
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** GitHub-style grid: one column per week (Monday on top), last [HEATMAP_WEEKS] weeks. */
@Composable
private fun Heatmap(days: List<DayStat>, today: LocalDate) {
    val minutes = remember(days) { days.associate { it.date to (it.studyMs / 60_000).toInt() } }
    val firstMonday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)).minusWeeks(HEATMAP_WEEKS - 1L)
    val base = MaterialTheme.colorScheme.primary
    val empty = MaterialTheme.colorScheme.surfaceContainerHighest
    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
        repeat(HEATMAP_WEEKS) { week ->
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                repeat(7) { day ->
                    val date = firstMonday.plusDays(week * 7L + day)
                    val color = when {
                        date.isAfter(today) -> Color.Transparent
                        else -> heatColor(minutes[date] ?: 0, base, empty)
                    }
                    Box(
                        Modifier
                            .size(14.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(color),
                    )
                }
            }
        }
    }
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(stringResource(R.string.stats_heatmap_less), style = MaterialTheme.typography.labelSmall)
        listOf(0, 5, 15, 30, 60).forEach {
            Box(Modifier.size(12.dp).clip(RoundedCornerShape(3.dp)).background(heatColor(it, base, empty)))
        }
        Text(stringResource(R.string.stats_heatmap_more), style = MaterialTheme.typography.labelSmall)
    }
}

private fun heatColor(minutes: Int, base: Color, empty: Color): Color = when {
    minutes <= 0 -> empty
    minutes < 10 -> base.copy(alpha = 0.3f)
    minutes < 20 -> base.copy(alpha = 0.5f)
    minutes < 40 -> base.copy(alpha = 0.75f)
    else -> base
}

private const val HEATMAP_WEEKS = 18

@Composable
private fun WeakSpotList(state: StatsUiState, onPractice: (com.khang.toeic.core.data.WeakSpot) -> Unit) {
    if (state.weakSpots.isEmpty()) {
        Empty(stringResource(R.string.stats_weak_empty))
        return
    }
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        state.weakSpots.forEach { spot ->
            Card(Modifier.fillMaxWidth()) {
                androidx.compose.foundation.layout.Row(
                    Modifier.padding(12.dp),
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                ) {
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        val isSkill = spot.kind == com.khang.toeic.core.data.WeakSpot.Kind.SKILL
                        val nameRes = if (isSkill) com.khang.toeic.core.designsystem.component.skillTagRes(spot.tag)
                        else com.khang.toeic.core.designsystem.component.trapTagRes(spot.tag)
                        Text(
                            stringResource(if (isSkill) R.string.stats_weak_skill else R.string.stats_weak_trap),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(nameRes?.let { stringResource(it) } ?: spot.tag.replace('_', ' '), style = MaterialTheme.typography.titleSmall)
                        Text(
                            stringResource(R.string.stats_weak_row, spot.percent, spot.answered),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                        )
                    }
                    androidx.compose.material3.OutlinedButton(
                        onClick = { onPractice(spot) },
                        enabled = state.startingSpot == null,
                    ) { Text(stringResource(R.string.stats_weak_practice)) }
                }
            }
        }
    }
}

@Composable
private fun PaceList(pace: List<com.khang.toeic.core.data.ReadingPace.PartPace>) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        pace.forEach { p ->
            val current = p.currentSec?.let { "$it giây" } ?: stringResource(R.string.stats_pace_none)
            val color = when {
                p.currentSec == null -> MaterialTheme.colorScheme.onSurfaceVariant
                p.onPace -> com.khang.toeic.feature.test.session.correctColor()
                else -> MaterialTheme.colorScheme.error
            }
            Column {
                Text(stringResource(R.string.stats_pace_row, p.part, current, p.targetSec), style = MaterialTheme.typography.bodyMedium, color = color)
                p.previousSec?.let {
                    Text(stringResource(R.string.stats_pace_trend, it), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
        Text(stringResource(R.string.stats_pace_hint), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
