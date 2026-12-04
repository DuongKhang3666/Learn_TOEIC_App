package com.khang.toeic.core.designsystem.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

private val Default = Typography()

/** Body text uses a 1.5 line height so long reading passages stay comfortable (spec 10). */
val ToeicTypography = Typography(
    bodyLarge = Default.bodyLarge.copy(fontSize = 16.sp, lineHeight = 24.sp),
    bodyMedium = Default.bodyMedium.copy(fontSize = 14.sp, lineHeight = 21.sp),
    bodySmall = Default.bodySmall.copy(fontSize = 12.sp, lineHeight = 18.sp),
)

/** Style for exam passages (Part 6/7, transcripts). */
val PassageTextStyle = TextStyle(fontSize = 16.sp, lineHeight = 25.sp)
