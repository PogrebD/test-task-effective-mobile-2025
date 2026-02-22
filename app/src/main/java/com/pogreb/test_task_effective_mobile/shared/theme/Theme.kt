package com.pogreb.test_task_effective_mobile.shared.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

private val DarkColorScheme = darkColorScheme(
    primary = Green,
    surface = DarkGray,
    background = Dark,
    onPrimary = White,
    onSurface = White,
    onBackground = White,
    outline = Stroke,
)

private val appTypography = AppTypography(
    material = materialTypography,
    headline = headline,
    button = button,
    buttonSmall = buttonSmall,
    caption = caption,
)

@Composable
fun AppTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme
    CompositionLocalProvider(
        LocalAppTypography provides appTypography
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = materialTypography,
            content = content
        )
    }
}