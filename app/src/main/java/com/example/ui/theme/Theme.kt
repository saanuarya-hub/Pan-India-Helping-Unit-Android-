package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = PihuPrimary,
    onPrimary = PihuOnPrimary,
    primaryContainer = PihuPrimaryContainer,
    onPrimaryContainer = PihuOnPrimaryContainer,
    secondary = PihuSecondary,
    onSecondary = PihuOnSecondary,
    secondaryContainer = PihuSecondaryContainer,
    onSecondaryContainer = PihuOnSecondaryContainer,
    tertiary = PihuTertiary,
    onTertiary = PihuOnTertiary,
    tertiaryContainer = PihuTertiaryFixed,
    onTertiaryContainer = PihuOnTertiaryFixed,
    background = PihuBackground,
    onBackground = PihuOnBackground,
    surface = PihuSurface,
    onSurface = PihuOnSurface,
    surfaceVariant = PihuSurfaceContainerHigh,
    onSurfaceVariant = PihuOnSurfaceVariant,
    surfaceContainerLowest = PihuSurfaceContainerLowest,
    surfaceContainerLow = PihuSurfaceContainerLow,
    surfaceContainer = PihuSurfaceContainer,
    surfaceContainerHigh = PihuSurfaceContainerHigh,
    surfaceContainerHighest = PihuSurfaceContainerHighest,
    outline = PihuOutline,
    outlineVariant = PihuOutlineVariant,
    error = PihuError,
    onError = PihuOnError,
    errorContainer = PihuErrorContainer,
    onErrorContainer = PihuOnErrorContainer,
)

private val DarkColorScheme = darkColorScheme(
    primary = PihuDarkPrimary,
    onPrimary = PihuDarkOnPrimary,
    primaryContainer = PihuDarkPrimaryContainer,
    onPrimaryContainer = PihuDarkOnPrimaryContainer,
    secondary = PihuDarkSecondary,
    onSecondary = PihuDarkOnSecondary,
    secondaryContainer = PihuDarkSecondaryContainer,
    onSecondaryContainer = PihuDarkOnSecondaryContainer,
    tertiary = PihuSaffronGold,
    onTertiary = PihuDarkOnPrimary,
    background = PihuDarkBackground,
    onBackground = PihuDarkOnSurface,
    surface = PihuDarkSurface,
    onSurface = PihuDarkOnSurface,
    surfaceContainerLowest = PihuDarkBackground,
    surfaceContainerLow = PihuDarkSurface,
    surfaceContainer = PihuDarkSurfaceContainer,
    surfaceContainerHigh = Color(0xFF262F40),
    surfaceContainerHighest = Color(0xFF303B50),
    onSurfaceVariant = PihuDarkOnSurfaceVariant,
    outlineVariant = Color(0xFF4A3E35),
)

private val PihuShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(18.dp),
    extraLarge = RoundedCornerShape(24.dp),
)

@Composable
fun PihuTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = PihuTypography,
        shapes = PihuShapes,
        content = content,
    )
}
