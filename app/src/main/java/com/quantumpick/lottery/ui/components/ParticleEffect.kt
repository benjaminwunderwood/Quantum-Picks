package com.quantumpick.lottery.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import com.quantumpick.lottery.ui.theme.QuantumGreen
import kotlinx.coroutines.launch
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class Particle(
    val angle: Float,
    val speed: Float,
    val radius: Float,
    val color: Color
)

@Composable
fun ParticleBurst(
    trigger: Boolean,
    particleCount: Int = 20,
    modifier: Modifier = Modifier
) {
    val particles = remember(trigger) {
        if (trigger) {
            List(particleCount) {
                Particle(
                    angle = Random.nextFloat() * 360f,
                    speed = Random.nextFloat() * 300f + 100f,
                    radius = Random.nextFloat() * 4f + 2f,
                    color = if (Random.nextBoolean()) QuantumGreen
                    else QuantumGreen.copy(alpha = 0.6f)
                )
            }
        } else emptyList()
    }

    val progress = remember(trigger) { Animatable(0f) }

    LaunchedEffect(trigger) {
        if (trigger) {
            progress.snapTo(0f)
            progress.animateTo(1f, animationSpec = tween(800))
        }
    }

    if (particles.isNotEmpty()) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val centerX = size.width / 2f
            val centerY = size.height / 2f
            val p = progress.value

            particles.forEach { particle ->
                val rad = Math.toRadians(particle.angle.toDouble())
                val dist = particle.speed * p
                val x = centerX + (cos(rad) * dist).toFloat()
                val y = centerY + (sin(rad) * dist).toFloat()
                val alpha = (1f - p).coerceIn(0f, 1f)

                drawCircle(
                    color = particle.color.copy(alpha = alpha),
                    radius = particle.radius * (1f - p * 0.5f),
                    center = Offset(x, y)
                )
            }
        }
    }
}

@Composable
fun BackgroundGrid(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val gridSize = 40f * density
        val color = Color.White.copy(alpha = 0.04f)

        var x = 0f
        while (x < size.width) {
            drawLine(
                color = color,
                start = Offset(x, 0f),
                end = Offset(x, size.height),
                strokeWidth = 1f
            )
            x += gridSize
        }

        var y = 0f
        while (y < size.height) {
            drawLine(
                color = color,
                start = Offset(0f, y),
                end = Offset(size.width, y),
                strokeWidth = 1f
            )
            y += gridSize
        }
    }
}
