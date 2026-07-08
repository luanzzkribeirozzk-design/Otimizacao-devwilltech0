package com.devwilltech.otimizacao.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ─── Typography ────────────────────────────────────────────────────────────────
// Uses system default (sans-serif) for clean iOS-like feel.
// Replace FontFamily.Default with a custom font family if you add font assets.
val GamerFontFamily = FontFamily.Default

val WillTechTypography = androidx.compose.material3.Typography(
    displayLarge = TextStyle(
        fontFamily   = GamerFontFamily,
        fontWeight   = FontWeight.Black,
        fontSize     = 34.sp,
        letterSpacing = (-0.5).sp,
        color        = TextPrimary
    ),
    titleLarge = TextStyle(
        fontFamily   = GamerFontFamily,
        fontWeight   = FontWeight.Bold,
        fontSize     = 20.sp,
        letterSpacing = 0.sp,
        color        = TextPrimary
    ),
    titleMedium = TextStyle(
        fontFamily   = GamerFontFamily,
        fontWeight   = FontWeight.SemiBold,
        fontSize     = 16.sp,
        letterSpacing = 0.1.sp,
        color        = TextPrimary
    ),
    bodyLarge = TextStyle(
        fontFamily   = GamerFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 15.sp,
        letterSpacing = 0.sp,
        color        = TextPrimary
    ),
    bodySmall = TextStyle(
        fontFamily   = GamerFontFamily,
        fontWeight   = FontWeight.Normal,
        fontSize     = 12.sp,
        letterSpacing = 0.2.sp,
        color        = TextSecondary
    ),
    labelSmall = TextStyle(
        fontFamily   = GamerFontFamily,
        fontWeight   = FontWeight.Medium,
        fontSize     = 10.sp,
        letterSpacing = 0.5.sp,
        color        = TextSecondary
    )
)

// ─── Dark Color Scheme ─────────────────────────────────────────────────────────
private val DarkColorScheme = darkColorScheme(
    primary          = NeonYellow,
    onPrimary        = BackgroundDeep,
    primaryContainer = NeonYellowGlow,
    secondary        = NeonYellowDim,
    background       = BackgroundDeep,
    surface          = BackgroundMid,
    surfaceVariant   = BackgroundSurf,
    onBackground     = TextPrimary,
    onSurface        = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline          = DividerColor,
    error            = ErrorRed
)

@Composable
fun OtimizacaoWillTechTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography  = WillTechTypography,
        content     = content
    )
}
