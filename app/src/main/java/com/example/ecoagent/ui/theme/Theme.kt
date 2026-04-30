package com.example.ecoagent.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF0B8F63),
    secondary = Color(0xFF44B678),
    tertiary = Color(0xFF7BC96F),
    background = Color(0xFFF3FAF6),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onBackground = Color(0xFF18382E),
    onSurface = Color(0xFF18382E)
)

@Composable
fun EcoAgentTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = LightColors, content = content)
}
