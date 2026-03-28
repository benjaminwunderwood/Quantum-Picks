package com.quantumpick.lottery.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.quantumpick.lottery.ui.theme.QuantumBorder
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumSurface

@Composable
fun GlowingCard(
    modifier: Modifier = Modifier,
    glowEnabled: Boolean = true,
    shape: Shape = CardDefaults.shape,
    content: @Composable ColumnScope.() -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "glow")

    val glowElevation by infiniteTransition.animateFloat(
        initialValue = 4f,
        targetValue = if (glowEnabled) 16f else 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "glow_elevation"
    )

    Card(
        modifier = modifier
            .shadow(
                elevation = glowElevation.dp,
                shape = shape,
                ambientColor = QuantumGreen.copy(alpha = 0.3f),
                spotColor = QuantumGreen.copy(alpha = 0.2f)
            ),
        shape = shape,
        colors = CardDefaults.cardColors(containerColor = QuantumSurface),
        border = BorderStroke(1.dp, QuantumBorder),
        content = content
    )
}
