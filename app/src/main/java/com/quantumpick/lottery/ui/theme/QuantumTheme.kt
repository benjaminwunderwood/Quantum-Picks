package com.quantumpick.lottery.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val QuantumColorScheme = darkColorScheme(
    primary = QuantumGreen,
    onPrimary = QuantumBlack,
    primaryContainer = QuantumGreenDark,
    onPrimaryContainer = QuantumTextPrimary,
    secondary = QuantumBlue,
    onSecondary = QuantumBlack,
    background = QuantumBlack,
    onBackground = QuantumTextPrimary,
    surface = QuantumSurface,
    onSurface = QuantumTextPrimary,
    surfaceVariant = QuantumBorder,
    onSurfaceVariant = QuantumTextSecondary,
    outline = QuantumBorder,
    outlineVariant = QuantumTextMuted,
    error = QuantumWarning,
    onError = QuantumBlack,
)

@Composable
fun QuantumTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = QuantumColorScheme,
        typography = QuantumTypography,
        content = content
    )
}
