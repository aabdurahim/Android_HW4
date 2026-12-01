package com.example.hw3_logisticsmanager.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Navy = Color(0xFF243B53)
private val Blue = Color(0xFF3976B8)
private val Background = Color(0xFFF5F7FA)
private val Mint = Color(0xFFE4F2ED)

private val AppColors = lightColorScheme(
    primary = Blue,
    onPrimary = Color.White,
    secondary = Navy,
    background = Background,
    surface = Color.White,
    surfaceVariant = Mint
)

@Composable
fun LogisticsTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = AppColors, content = content)
}
