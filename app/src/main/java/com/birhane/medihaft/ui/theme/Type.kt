package com.birhane.medihaft.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.birhane.medihaft.R

// ── Abyssinica SIL font family (placed in res/font/) ─────────────────────────
val AbyssinicaSIL = FontFamily(
    Font(R.font.abyssinica_sil, FontWeight.Normal),
)

val AppTypography = Typography(
    // App-bar / screen titles  e.g. "ቤቱ"
    headlineLarge = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.Bold,
        fontSize    = 28.sp,
        lineHeight  = 36.sp,
        letterSpacing = 0.sp,
    ),
    // Card / section titles
    headlineMedium = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.Bold,
        fontSize    = 22.sp,
        lineHeight  = 30.sp,
        letterSpacing = 0.sp,
    ),
    headlineSmall = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.SemiBold,
        fontSize    = 18.sp,
        lineHeight  = 26.sp,
        letterSpacing = 0.sp,
    ),
    // Body text (reading content)
    bodyLarge = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.Normal,
        fontSize    = 16.sp,
        lineHeight  = 26.sp,
        letterSpacing = 0.sp,
    ),
    bodyMedium = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.Normal,
        fontSize    = 14.sp,
        lineHeight  = 22.sp,
        letterSpacing = 0.sp,
    ),
    bodySmall = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.Normal,
        fontSize    = 12.sp,
        lineHeight  = 18.sp,
        letterSpacing = 0.sp,
    ),
    // Labels (bottom-nav, chips)
    labelMedium = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.Medium,
        fontSize    = 11.sp,
        lineHeight  = 16.sp,
        letterSpacing = 0.5.sp,
    ),
    labelSmall = TextStyle(
        fontFamily = AbyssinicaSIL,
        fontWeight = FontWeight.Normal,
        fontSize    = 10.sp,
        lineHeight  = 14.sp,
        letterSpacing = 0.5.sp,
    ),
)
