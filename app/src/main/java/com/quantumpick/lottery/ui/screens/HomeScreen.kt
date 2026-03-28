package com.quantumpick.lottery.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quantumpick.lottery.data.model.GameCategory
import com.quantumpick.lottery.data.repository.GameRepository
import com.quantumpick.lottery.ui.components.BackgroundGrid
import com.quantumpick.lottery.ui.components.CategoryLabel
import com.quantumpick.lottery.ui.components.GameCard
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumTextSecondary

@Composable
fun HomeScreen(
    onGameSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        BackgroundGrid()

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "QUANTUM PICK",
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Black,
                        fontSize = 24.sp,
                        color = QuantumGreen
                    )
                    Text(
                        text = "Smart Lottery Generator",
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Normal,
                        fontSize = 12.sp,
                        color = QuantumTextSecondary
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }

            // All categories in enum order (MULTISTATE, states alphabetically, DAILY)
            GameCategory.entries.forEach { category ->
                val games = GameRepository.getGamesByCategory(category)
                if (games.isNotEmpty()) {
                    item(key = "header_${category.name}") {
                        if (category != GameCategory.MULTISTATE) {
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                        CategoryLabel(category)
                    }
                    items(games, key = { it.id }) { game ->
                        GameCard(game = game, onClick = { onGameSelected(game.id) })
                    }
                }
            }

            // Responsible gaming disclaimer
            item {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "For entertainment purposes only. Must be 18+.",
                    fontFamily = com.quantumpick.lottery.ui.theme.JetBrainsMonoFamily,
                    fontSize = 10.sp,
                    color = com.quantumpick.lottery.ui.theme.QuantumWarning,
                    modifier = Modifier.padding(bottom = 80.dp)
                )
            }
        }
    }
}
