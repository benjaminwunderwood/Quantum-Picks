package com.quantumpick.lottery.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quantumpick.lottery.ui.theme.JetBrainsMonoFamily
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumTextMuted

@Composable
fun FilterBadge(
    text: String,
    active: Boolean = true,
    locked: Boolean = false,
    modifier: Modifier = Modifier
) {
    val bgColor = when {
        locked -> QuantumTextMuted.copy(alpha = 0.1f)
        active -> QuantumGreen.copy(alpha = 0.15f)
        else -> QuantumTextMuted.copy(alpha = 0.1f)
    }

    val textColor = when {
        locked -> QuantumTextMuted
        active -> QuantumGreen
        else -> QuantumTextMuted
    }

    val borderColor = when {
        locked -> QuantumTextMuted.copy(alpha = 0.3f)
        active -> QuantumGreen.copy(alpha = 0.4f)
        else -> QuantumTextMuted.copy(alpha = 0.3f)
    }

    Box(
        modifier = modifier
            .background(bgColor, RoundedCornerShape(4.dp))
            .border(1.dp, borderColor, RoundedCornerShape(4.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Text(
            text = if (locked) "\uD83D\uDD12 $text" else text,
            fontFamily = JetBrainsMonoFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 9.sp,
            color = textColor
        )
    }
}
