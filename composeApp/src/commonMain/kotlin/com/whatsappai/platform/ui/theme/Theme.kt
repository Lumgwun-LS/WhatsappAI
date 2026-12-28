package com.whatsappai.platform.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val WhatsappGreen = Color(0xFF25D366)
val WhatsappDarkGreen = Color(0xFF128C7E)
val WhatsappTeal = Color(0xFF075E54)
val DarkBackground = Color(0xFF111B21)
val DarkSurface = Color(0xFF202C33)

private val DarkColorScheme = darkColorScheme(
    primary = WhatsappGreen,
    secondary = WhatsappDarkGreen,
    tertiary = WhatsappTeal,
    background = DarkBackground,
    surface = DarkSurface,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = WhatsappTeal,
    secondary = WhatsappDarkGreen,
    tertiary = WhatsappGreen,
    background = Color(0xFFF0F2F5),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF111B21),
    onSurface = Color(0xFF111B21)
)

@Composable
fun WhatsappAITheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
