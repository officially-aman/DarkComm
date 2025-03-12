package com.aman.darkcomm.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.TextStyle

val HackerFont = FontFamily.Monospace

val Typography = androidx.compose.material3.Typography(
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