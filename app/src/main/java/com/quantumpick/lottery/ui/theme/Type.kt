package com.quantumpick.lottery.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.googlefonts.Font
import androidx.compose.ui.text.googlefonts.GoogleFont
import androidx.compose.ui.unit.sp

private val fontProvider = GoogleFont.Provider(
    providerAuthority = "com.google.android.gms.fonts",
    providerPackage = "com.google.android.gms",
    certificates = com.quantumpick.lottery.R.array.com_google_android_gms_fonts_certs
)

private val orbitronFont = GoogleFont("Orbitron")
private val jetbrainsMonoFont = GoogleFont("JetBrains Mono")

val OrbitronFamily = FontFamily(
    Font(googleFont = orbitronFont, fontProvider = fontProvider, weight = FontWeight.Bold),
    Font(googleFont = orbitronFont, fontProvider = fontProvider, weight = FontWeight.Black),
    Font(googleFont = orbitronFont, fontProvider = fontProvider, weight = FontWeight.Normal),
    Font(googleFont = orbitronFont, fontProvider = fontProvider, weight = FontWeight.Medium),
)

val JetBrainsMonoFamily = FontFamily(
    Font(googleFont = jetbrainsMonoFont, fontProvider = fontProvider, weight = FontWeight.Light),
    Font(googleFont = jetbrainsMonoFont, fontProvider = fontProvider, weight = FontWeight.Normal),
    Font(googleFont = jetbrainsMonoFont, fontProvider = fontProvider, weight = FontWeight.Medium),
)

val QuantumTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Black,
        fontSize = 36.sp,
        color = QuantumTextPrimary
    ),
    displayMedium = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        color = QuantumTextPrimary
    ),
    headlineLarge = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        color = QuantumTextPrimary
    ),
    headlineMedium = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        color = QuantumTextPrimary
    ),
    headlineSmall = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        color = QuantumTextPrimary
    ),
    titleLarge = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        color = QuantumTextPrimary
    ),
    titleMedium = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        color = QuantumTextPrimary
    ),
    bodyLarge = TextStyle(
        fontFamily = JetBrainsMonoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        color = QuantumTextPrimary
    ),
    bodyMedium = TextStyle(
        fontFamily = JetBrainsMonoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        color = QuantumTextSecondary
    ),
    bodySmall = TextStyle(
        fontFamily = JetBrainsMonoFamily,
        fontWeight = FontWeight.Light,
        fontSize = 12.sp,
        color = QuantumTextSecondary
    ),
    labelLarge = TextStyle(
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        color = QuantumGreen
    ),
    labelMedium = TextStyle(
        fontFamily = JetBrainsMonoFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        color = QuantumTextSecondary
    ),
    labelSmall = TextStyle(
        fontFamily = JetBrainsMonoFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        color = QuantumTextMuted
    ),
)
