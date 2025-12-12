package com.example.myapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val VerdeColorScheme = lightColorScheme(
    primary = Forest,
    onPrimary = Sand,
    secondary = TealDeep,
    onSecondary = Sand,
    tertiary = AccentYellow,
    background = Sand,
    onBackground = CardDark,
    surface = CardLight,
    onSurface = CardDark,
    surfaceVariant = CardLight,
    onSurfaceVariant = CardDark,
    outline = GrayBorder,
)

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = VerdeColorScheme,
        typography = Typography,
        content = content
    )
}