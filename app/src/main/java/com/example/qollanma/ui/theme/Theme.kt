package com.example.qollanma.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = OrangeAccent,
    onPrimary = CardBg,
    primaryContainer = HeaderBg,
    onPrimaryContainer = DarkText,
    secondary = BlueAccent,
    onSecondary = CardBg,
    background = CreamBg,
    onBackground = DarkText,
    surface = CardBg,
    onSurface = DarkText,
    surfaceVariant = HeaderBg,
    onSurfaceVariant = DarkText,
    error = ErrorRed
)

@Composable
fun QollanmaAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography,
        content = content
    )
}
