package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val StudioLightColorScheme = lightColorScheme(
    primary = CobaltPrimary,
    onPrimary = StudioSurface,
    primaryContainer = CobaltContainer,
    onPrimaryContainer = OnCobaltContainer,
    secondary = VermilionSecondary,
    onSecondary = StudioSurface,
    secondaryContainer = VermilionContainer,
    onSecondaryContainer = OnVermilionContainer,
    tertiary = EmeraldTertiary,
    onTertiary = StudioSurface,
    tertiaryContainer = EmeraldContainer,
    onTertiaryContainer = OnEmeraldContainer,
    background = StudioPaper,
    onBackground = StudioInk,
    surface = StudioSurface,
    onSurface = StudioInk,
    surfaceVariant = StudioSurfaceAlt,
    onSurfaceVariant = StudioSlate,
    outline = StudioBorder,
    outlineVariant = StudioBorder.copy(alpha = 0.6f)
)

private val StudioDarkColorScheme = darkColorScheme(
    primary = DarkCobalt,
    onPrimary = DarkObsidian,
    primaryContainer = DarkCobaltContainer,
    onPrimaryContainer = DarkInk,
    secondary = DarkVermilion,
    onSecondary = DarkObsidian,
    secondaryContainer = DarkVermilionContainer,
    onSecondaryContainer = DarkInk,
    tertiary = DarkEmerald,
    onTertiary = DarkObsidian,
    tertiaryContainer = DarkEmeraldContainer,
    onTertiaryContainer = DarkInk,
    background = DarkObsidian,
    onBackground = DarkInk,
    surface = DarkSurface,
    onSurface = DarkInk,
    surfaceVariant = DarkSurfaceElevated,
    onSurfaceVariant = DarkSlate,
    outline = DarkBorder,
    outlineVariant = DarkBorder.copy(alpha = 0.6f)
)

val StudioShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun LogoCraftTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) StudioDarkColorScheme else StudioLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = LogoCraftTypography,
        shapes = StudioShapes,
        content = content
    )
}
