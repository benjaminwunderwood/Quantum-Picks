package com.quantumpick.lottery.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.quantumpick.lottery.data.model.GeneratedPick
import com.quantumpick.lottery.data.repository.GameRepository
import com.quantumpick.lottery.ui.components.BackgroundGrid
import com.quantumpick.lottery.ui.theme.JetBrainsMonoFamily
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumBlue
import com.quantumpick.lottery.ui.theme.QuantumBorder
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumSurface
import com.quantumpick.lottery.ui.theme.QuantumTextMuted
import com.quantumpick.lottery.ui.theme.QuantumTextSecondary
import com.quantumpick.lottery.ui.theme.QuantumWarning
import com.quantumpick.lottery.ui.viewmodel.HistoryViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HistoryScreen(
    viewModel: HistoryViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()

    Box(modifier = modifier.fillMaxSize()) {
        BackgroundGrid()

        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Text(
                text = "HISTORY",
                fontFamily = OrbitronFamily,
                fontWeight = FontWeight.Black,
                fontSize = 24.sp,
                color = QuantumGreen,
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, bottom = 8.dp)
            )

            // Game filter chips
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = state.selectedGameFilter == null,
                        onClick = { viewModel.setGameFilter(null) },
                        label = {
                            Text("All", fontFamily = JetBrainsMonoFamily, fontSize = 12.sp)
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = QuantumGreen.copy(alpha = 0.2f),
                            selectedLabelColor = QuantumGreen,
                            containerColor = QuantumSurface,
                            labelColor = QuantumTextSecondary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = QuantumBorder,
                            selectedBorderColor = QuantumGreen,
                            enabled = true,
                            selected = state.selectedGameFilter == null
                        )
                    )
                }
                items(GameRepository.allGames) { game ->
                    FilterChip(
                        selected = state.selectedGameFilter == game.id,
                        onClick = { viewModel.setGameFilter(game.id) },
                        label = {
                            Text(game.name, fontFamily = JetBrainsMonoFamily, fontSize = 12.sp)
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = QuantumGreen.copy(alpha = 0.2f),
                            selectedLabelColor = QuantumGreen,
                            containerColor = QuantumSurface,
                            labelColor = QuantumTextSecondary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = QuantumBorder,
                            selectedBorderColor = QuantumGreen,
                            enabled = true,
                            selected = state.selectedGameFilter == game.id
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            if (state.picks.isEmpty() && !state.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No saved picks yet.\nGenerate some numbers!",
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 14.sp,
                        color = QuantumTextMuted,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(state.picks, key = { it.id }) { pick ->
                        PickHistoryItem(
                            pick = pick,
                            gameName = viewModel.getGameName(pick.gameId),
                            onToggleFavorite = { viewModel.toggleFavorite(pick) },
                            onDelete = { viewModel.deletePick(pick) }
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(80.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun PickHistoryItem(
    pick: GeneratedPick,
    gameName: String,
    onToggleFavorite: () -> Unit,
    onDelete: () -> Unit
) {
    val dateFormat = SimpleDateFormat("MMM d, yyyy h:mm a", Locale.US)
    val dateStr = dateFormat.format(Date(pick.timestamp))
    val numbersStr = pick.mainNumbers.joinToString(" - ")
    val bonusStr = pick.bonusNumber?.let { " + $it" } ?: ""

    androidx.compose.material3.Card(
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = QuantumSurface
        ),
        border = androidx.compose.foundation.BorderStroke(1.dp, QuantumBorder)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = gameName,
                    fontFamily = OrbitronFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = QuantumBlue
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$numbersStr$bonusStr",
                    fontFamily = OrbitronFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = QuantumGreen
                )
                Spacer(modifier = Modifier.height(2.dp))
                Row {
                    Text(
                        text = "Sum: ${pick.sum}",
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 11.sp,
                        color = QuantumTextSecondary
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = dateStr,
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 11.sp,
                        color = QuantumTextMuted
                    )
                }
            }

            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (pick.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                    contentDescription = "Favorite",
                    tint = if (pick.isFavorite) QuantumWarning else QuantumTextMuted
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete",
                    tint = QuantumTextMuted
                )
            }
        }
    }
}
