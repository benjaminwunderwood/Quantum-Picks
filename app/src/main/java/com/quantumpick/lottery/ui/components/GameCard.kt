package com.quantumpick.lottery.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Casino
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quantumpick.lottery.data.model.GameCategory
import com.quantumpick.lottery.data.model.LotteryGame
import com.quantumpick.lottery.ui.theme.JetBrainsMonoFamily
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumBorder
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumSurface
import com.quantumpick.lottery.ui.theme.QuantumTextMuted
import com.quantumpick.lottery.ui.theme.QuantumTextSecondary

@Composable
fun GameCard(
    game: LotteryGame,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val icon = when (game.category) {
        GameCategory.MULTISTATE -> Icons.Default.Public
        GameCategory.DAILY -> Icons.Default.Today
        else -> Icons.Default.Place // State games
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = QuantumSurface),
        border = BorderStroke(1.dp, QuantumBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = QuantumGreen,
                    modifier = Modifier.size(28.dp)
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = game.name,
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = QuantumGreen
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (game.bonusPool != null) {
                            "${game.mainPickCount} from ${game.mainPool.last} + bonus"
                        } else {
                            "${game.mainPickCount} from ${game.mainPool.first}-${game.mainPool.last}"
                        },
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 12.sp,
                        color = QuantumTextSecondary
                    )
                }
                Text(
                    text = game.jackpotOdds,
                    fontFamily = JetBrainsMonoFamily,
                    fontSize = 10.sp,
                    color = QuantumTextMuted
                )
            }

            if (game.useFilters) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    FilterBadge(text = "SUM")
                    FilterBadge(text = "GRP")
                    FilterBadge(text = "POP", locked = true)
                    FilterBadge(text = "CON", locked = true)
                }
            }
        }
    }
}

@Composable
fun CategoryLabel(category: GameCategory) {
    val label = when (category) {
        GameCategory.MULTISTATE -> "MULTI-STATE"
        GameCategory.CALIFORNIA -> "CALIFORNIA"
        GameCategory.FLORIDA -> "FLORIDA"
        GameCategory.GEORGIA -> "GEORGIA"
        GameCategory.ILLINOIS -> "ILLINOIS"
        GameCategory.MICHIGAN -> "MICHIGAN"
        GameCategory.NEW_JERSEY -> "NEW JERSEY"
        GameCategory.NEW_YORK -> "NEW YORK"
        GameCategory.NORTH_CAROLINA -> "NORTH CAROLINA"
        GameCategory.OHIO -> "OHIO"
        GameCategory.PENNSYLVANIA -> "PENNSYLVANIA"
        GameCategory.TEXAS -> "TEXAS"
        GameCategory.VIRGINIA -> "VIRGINIA"
        GameCategory.WASHINGTON -> "WASHINGTON"
        GameCategory.DAILY -> "DAILY"
    }
    Text(
        text = label,
        fontFamily = OrbitronFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp,
        color = QuantumGreen,
        modifier = Modifier.padding(vertical = 8.dp)
    )
}
