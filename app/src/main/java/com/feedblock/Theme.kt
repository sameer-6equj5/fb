package com.feedblock

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Brand = Color(0xFF5B4CF0)
val BrandDeep = Color(0xFF3B2FC9)
val BrandGlow = Color(0xFF8B5CF6)

private val Light = lightColorScheme(
    primary = Brand,
    onPrimary = Color.White,
    background = Color(0xFFF5F5FA),
    onBackground = Color(0xFF16161D),
    surface = Color.White,
    onSurface = Color(0xFF16161D),
    onSurfaceVariant = Color(0xFF6B6B7B),
    surfaceVariant = Color(0xFFEDEDF4),
    outlineVariant = Color(0xFFE6E6EE),
    tertiary = Color(0xFFE8860C),
    tertiaryContainer = Color(0xFFFFF3E0),
    onTertiaryContainer = Color(0xFF5C3300),
)

private val Dark = darkColorScheme(
    primary = Color(0xFF8E84FF),
    onPrimary = Color(0xFF14102E),
    background = Color(0xFF0F0F14),
    onBackground = Color(0xFFEDEDF4),
    surface = Color(0xFF1A1A22),
    onSurface = Color(0xFFEDEDF4),
    onSurfaceVariant = Color(0xFFA3A3B5),
    surfaceVariant = Color(0xFF262630),
    outlineVariant = Color(0xFF2A2A35),
    tertiary = Color(0xFFFFB347),
    tertiaryContainer = Color(0xFF2E2112),
    onTertiaryContainer = Color(0xFFFFE0B5),
)

private val Type = Typography(
    headlineLarge = TextStyle(fontSize = 32.sp, fontWeight = FontWeight.Bold, letterSpacing = (-0.5).sp),
    titleLarge = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.SemiBold),
    titleMedium = TextStyle(fontSize = 17.sp, fontWeight = FontWeight.SemiBold),
    bodyLarge = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.Medium),
    bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp),
    labelLarge = TextStyle(fontSize = 13.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.8.sp),
)

@Composable
fun FeedBlockTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) Dark else Light,
        typography = Type,
        content = content,
    )
}
