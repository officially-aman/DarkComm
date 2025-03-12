package com.aman.darkcomm.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Colors extracted from the logo
val NeonGreen = Color(0xFF00FF00) // Bright green
val DarkBackground = Color(0xFF000000) // Pure black
val DarkGray = Color(0xFF121212) // Dark gray
val GradientBlue = Color(0xFF00BFFF) // Sky blue from logo
val GradientPink = Color(0xFFFF1493) // Deep pink from logo
// New colors from the logo
val NeonCyan = Color(0xFF00FFFF) // Bright Cyan
val NeonRedOrange = Color(0xFFFF4500) // Red-Orange Glow
// Gradient brush for background elements
val DarkCommGradient = Brush.horizontalGradient(
    colors = listOf(GradientBlue, GradientPink)
)