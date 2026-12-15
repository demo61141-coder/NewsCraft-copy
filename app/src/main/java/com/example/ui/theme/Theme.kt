package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.unit.dp

private val NewsCutDarkColorScheme = darkColorScheme(
    primary = NewsCrimson,
    onPrimary = TextPrimary,
    primaryContainer = NewsCrimsonDark,
    onPrimaryContainer = TextPrimary,
    secondary = BroadcastCyan,
    onSecondary = StudioBlack,
    secondaryContainer = BroadcastCyanSoft,
    onSecondaryContainer = TextPrimary,
    tertiary = BreakingAmber,
    onTertiary = StudioBlack,
    tertiaryContainer = BreakingAmberSoft,
    onTertiaryContainer = TextPrimary,
    background = StudioBlack,
    onBackground = TextPrimary,
    surface = StudioSurface,
    onSurface = TextPrimary,
    surfaceVariant = StudioSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    surfaceContainerHigh = StudioSurfaceElevated,
    surfaceContainerHighest = StudioSurfaceHighest,
    outline = StudioOutline,
    outlineVariant = StudioOutline
)

val NewsCutShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun NewsCutTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NewsCutDarkColorScheme,
        typography = NewsCutTypography,
        shapes = NewsCutShapes,
        content = content
    )
}
