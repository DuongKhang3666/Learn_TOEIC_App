package com.khang.toeic.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.khang.toeic.R

/**
 * Lexend (SIL OFL 1.1, googlefonts/lexend; same subset as the Chinese app): wide, open letters
 * designed for reading fluency. Variable font, so every weight comes from one file.
 */
@OptIn(ExperimentalTextApi::class)
private fun lexend(w: FontWeight) = Font(R.font.lexend, w, variationSettings = FontVariation.Settings(FontVariation.weight(w.weight)))

val Lexend = FontFamily(lexend(FontWeight.Normal), lexend(FontWeight.Medium), lexend(FontWeight.SemiBold), lexend(FontWeight.Bold))

private val Default = Typography()

private fun TextStyle.lexend(weight: FontWeight? = null, size: Float? = null, line: Float? = null) = copy(
    fontFamily = Lexend,
    letterSpacing = 0.sp,
    fontWeight = weight ?: fontWeight,
    fontSize = size?.sp ?: fontSize,
    lineHeight = line?.sp ?: lineHeight,
)

/** UI text in Lexend; body text keeps a 1.5 line height so long explanations stay comfortable (spec 10). */
val ToeicTypography = Typography(
    displayLarge = Default.displayLarge.lexend(FontWeight.Bold),
    displayMedium = Default.displayMedium.lexend(FontWeight.Bold),
    displaySmall = Default.displaySmall.lexend(FontWeight.Bold),
    headlineLarge = Default.headlineLarge.lexend(FontWeight.Bold),
    headlineMedium = Default.headlineMedium.lexend(FontWeight.Bold),
    headlineSmall = Default.headlineSmall.lexend(FontWeight.SemiBold),
    titleLarge = Default.titleLarge.lexend(FontWeight.SemiBold, 21f),
    titleMedium = Default.titleMedium.lexend(FontWeight.SemiBold),
    titleSmall = Default.titleSmall.lexend(FontWeight.SemiBold, 15f, 21f),
    bodyLarge = Default.bodyLarge.lexend(size = 16f, line = 24f),
    bodyMedium = Default.bodyMedium.lexend(size = 14.5f, line = 21.5f),
    bodySmall = Default.bodySmall.lexend(size = 12.5f, line = 18f),
    labelLarge = Default.labelLarge.lexend(FontWeight.SemiBold, 15f),
    labelMedium = Default.labelMedium.lexend(FontWeight.Medium, 12.5f),
    labelSmall = Default.labelSmall.lexend(FontWeight.Medium, 12f),
)

/**
 * Exam passages (Part 6/7, transcripts) stay in the system sans: denser, closer to the printed
 * test, and it has every IPA / typographic glyph.
 */
val PassageTextStyle = TextStyle(fontFamily = FontFamily.Default, fontSize = 16.sp, lineHeight = 25.sp)

/** IPA transcriptions: system font, which has the IPA block. */
val IpaTextStyle = TextStyle(fontFamily = FontFamily.Default, letterSpacing = 0.sp)
