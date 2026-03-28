package com.quantumpick.lottery.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumBlack
import com.quantumpick.lottery.ui.theme.QuantumBlue
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumGreenDark
import kotlinx.coroutines.delay

@Composable
fun LotteryBall(
    number: Int,
    index: Int,
    isBonus: Boolean = false,
    isRevealed: Boolean = false,
    modifier: Modifier = Modifier
) {
    var triggered by remember { mutableStateOf(false) }

    LaunchedEffect(isRevealed) {
        if (isRevealed) {
            delay(index * 250L)
            triggered = true
        } else {
            triggered = false
        }
    }

    val scale by animateFloatAsState(
        targetValue = if (triggered) 1f else 0f,
        animationSpec = spring(
            dampingRatio = 0.6f,
            stiffness = 300f
        ),
        label = "ball_scale"
    )

    val rotation by animateFloatAsState(
        targetValue = if (triggered) 0f else -180f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = 300f
        ),
        label = "ball_rotation"
    )

    val gradient = if (isBonus) {
        Brush.radialGradient(listOf(QuantumBlue, QuantumBlue.copy(alpha = 0.7f)))
    } else {
        Brush.radialGradient(listOf(QuantumGreen, QuantumGreenDark))
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(56.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                rotationZ = rotation
            }
            .shadow(
                elevation = if (triggered) 12.dp else 0.dp,
                shape = CircleShape,
                ambientColor = if (isBonus) QuantumBlue else QuantumGreen,
                spotColor = if (isBonus) QuantumBlue else QuantumGreen
            )
            .clip(CircleShape)
            .background(gradient)
    ) {
        Text(
            text = number.toString(),
            fontFamily = OrbitronFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = QuantumBlack
        )
    }
}
