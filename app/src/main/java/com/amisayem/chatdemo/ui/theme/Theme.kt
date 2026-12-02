package com.amisayem.chatdemo.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Premium real-chat palette — WhatsApp-style neutrals, one teal accent.
// No purple gradient, no glow. Richness comes from bubbles, avatars and status rings.

private val LightColors = lightColorScheme(
    primary = Color(0xFF128C7E),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD9FDD3),
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFF0F2F5),
    onBackground = Color(0xFF111B21),
    onSurface = Color(0xFF111B21),
    onSurfaceVariant = Color(0xFF667781),
    outlineVariant = Color(0xFFE9EDEF)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF00A884),
    onPrimary = Color(0xFF06281F),
    primaryContainer = Color(0xFF005C4B),
    background = Color(0xFF0B141A),
    surface = Color(0xFF111B21),
    surfaceVariant = Color(0xFF202C33),
    onBackground = Color(0xFFE9EDEF),
    onSurface = Color(0xFFE9EDEF),
    onSurfaceVariant = Color(0xFF8696A0),
    outlineVariant = Color(0xFF222D34)
)

object ChatColors {
    // Real WhatsApp bubble colours — instantly reads as a real chat app.
    val outgoingBubbleLight = Color(0xFFD9FDD3)
    val outgoingBubbleDark = Color(0xFF005C4B)
    val incomingBubbleLight = Color(0xFFFFFFFF)
    val incomingBubbleDark = Color(0xFF202C33)
    val chatBackgroundLight = Color(0xFFEFEAE2)
    val chatBackgroundDark = Color(0xFF0B141A)
    val readTick = Color(0xFF53BDEB)
    val onlineDot = Color(0xFF25D366)
    val statusRing = Color(0xFF25D366)
    val chipSelected = Color(0xFF128C7E)
}

@Composable
fun ChatDemoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(colorScheme = colors, content = content)
}
