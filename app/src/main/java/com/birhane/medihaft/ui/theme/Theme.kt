package com.birhane.medihaft.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Typography
import androidx.core.view.WindowCompat

// ── Light Scheme ──────────────────────────────────────────────────────────────
private val LightColorScheme = lightColorScheme(
    primary          = Crimson,
    onPrimary        = PaperWhite,
    primaryContainer = CrimsonLight,
    onPrimaryContainer = InkBlack,

    secondary        = CrimsonDark,
    onSecondary      = PaperWhite,

    background       = PaperWhite,
    onBackground     = InkBlack,

    surface          = PaperCard,
    onSurface        = InkBlack,

    surfaceVariant   = PaperSurface,
    onSurfaceVariant = InkGray,

    outline          = PaperDivider,
    outlineVariant   = InkMuted,

    error            = Crimson,
)

// ── Dark Scheme ───────────────────────────────────────────────────────────────
private val DarkColorScheme = darkColorScheme(
    primary          = CrimsonLight,
    onPrimary        = DarkBackground,
    primaryContainer = CrimsonDark,
    onPrimaryContainer = DarkText,

    secondary        = Crimson,
    onSecondary      = DarkBackground,

    background       = DarkBackground,
    onBackground     = DarkText,

    surface          = DarkCard,
    onSurface        = DarkText,

    surfaceVariant   = DarkSurface,
    onSurfaceVariant = DarkMuted,

    outline          = DarkSurface,
    outlineVariant   = DarkMuted,

    error            = CrimsonLight,
)

@Composable
fun BirhanemedihaftTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    fontSizeMultiplier: Float = 1.0f,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    // Scale typography based on the multiplier
    val scaledTypography = remember(fontSizeMultiplier) {
        val multiplier = fontSizeMultiplier.coerceIn(0.8f, 1.5f)
        Typography(
            headlineLarge = AppTypography.headlineLarge.copy(
                fontSize = (AppTypography.headlineLarge.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.headlineLarge.lineHeight.value * multiplier).sp
            ),
            headlineMedium = AppTypography.headlineMedium.copy(
                fontSize = (AppTypography.headlineMedium.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.headlineMedium.lineHeight.value * multiplier).sp
            ),
            headlineSmall = AppTypography.headlineSmall.copy(
                fontSize = (AppTypography.headlineSmall.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.headlineSmall.lineHeight.value * multiplier).sp
            ),
            bodyLarge = AppTypography.bodyLarge.copy(
                fontSize = (AppTypography.bodyLarge.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.bodyLarge.lineHeight.value * multiplier).sp
            ),
            bodyMedium = AppTypography.bodyMedium.copy(
                fontSize = (AppTypography.bodyMedium.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.bodyMedium.lineHeight.value * multiplier).sp
            ),
            bodySmall = AppTypography.bodySmall.copy(
                fontSize = (AppTypography.bodySmall.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.bodySmall.lineHeight.value * multiplier).sp
            ),
            labelMedium = AppTypography.labelMedium.copy(
                fontSize = (AppTypography.labelMedium.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.labelMedium.lineHeight.value * multiplier).sp
            ),
            labelSmall = AppTypography.labelSmall.copy(
                fontSize = (AppTypography.labelSmall.fontSize.value * multiplier).sp,
                lineHeight = (AppTypography.labelSmall.lineHeight.value * multiplier).sp
            )
        )
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view)
                .isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography  = scaledTypography,
        content     = content,
    )
}
