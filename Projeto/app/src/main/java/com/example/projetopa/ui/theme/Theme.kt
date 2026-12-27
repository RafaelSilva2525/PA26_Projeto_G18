package com.example.projetopa.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Green,
    onPrimary = Color.White,
    primaryContainer = GreenSoft,
    onPrimaryContainer = Ink,
    secondary = Rust,
    onSecondary = Color.White,
    secondaryContainer = RustSoft,
    onSecondaryContainer = Rust,
    background = Page,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
    outline = Line,
    error = Red,
    onError = Color.White
)

@Composable
fun ProjetoPATheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}