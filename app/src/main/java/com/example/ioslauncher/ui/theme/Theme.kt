package com.example.ioslauncher.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val GlassBackground = Color(0x33FFFFFF)
val GlassBorder = Color(0x55FFFFFF)
val AppTextWhite = Color(0xFFFFFFFF)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF007AFF),
    secondary = Color(0xFF5856D6),
    background = Color.Transparent,
    surface = Color.Transparent
)

@Composable
fun iOSLauncherTheme(content: @Composable () -> Unit) {
    androidx.compose.material3.MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
