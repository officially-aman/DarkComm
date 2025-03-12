package com.aman.darkcomm.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Futuristic sharp text styling
val HackerFont = FontFamily.Monospace

val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = HackerFont,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        color = NeonGreen
    ),
    titleLarge = TextStyle(
        fontFamily = HackerFont,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        color = NeonGreen
    )
)
