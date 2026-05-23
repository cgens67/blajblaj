package com.example.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val BlueCenter = Color(0xFF007AFF)
val GreenCenter = Color(0xFF34C759)
val OrangeCenter = Color(0xFFFF9500)
val RedCenter = Color(0xFFFF3B30)
val PurpleCenter = Color(0xFFAF52DE)
val BrownCenter = Color(0xFFA2845E)

val LightColorScheme = lightColorScheme(
    primary = BlueCenter,
    background = Color(0xFFE8F0FE),
    surface = Color(0xFFFFFFFF),
    onPrimary = Color.White,
    onBackground = Color(0xFF1D1D1F),
    onSurface = Color(0xFF1D1D1F),
    surfaceVariant = Color(0xFFF2F2F7),
    onSurfaceVariant = Color(0xFF8E8E93)
)

val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF32ADE6),
    background = Color(0xFF000000),
    surface = Color(0xFF1C1C1E),
    onPrimary = Color.White,
    onBackground = Color.White,
    onSurface = Color.White,
    surfaceVariant = Color(0xFF2C2C2E),
    onSurfaceVariant = Color(0xFFAAAAAA)
)
