package com.quantumpick.lottery.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.quantumpick.lottery.ads.AdManager
import com.quantumpick.lottery.ui.components.BackgroundGrid
import com.quantumpick.lottery.ui.components.FilterBadge
import com.quantumpick.lottery.ui.components.GlowingCard
import com.quantumpick.lottery.ui.components.LotteryBall
import com.quantumpick.lottery.ui.components.ParticleBurst
import com.quantumpick.lottery.ui.theme.JetBrainsMonoFamily
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumBlack
import com.quantumpick.lottery.ui.theme.QuantumBlue
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumSurface
import com.quantumpick.lottery.ui.theme.QuantumTextMuted
import com.quantumpick.lottery.ui.theme.QuantumTextPrimary
import com.quantumpick.lottery.ui.theme.QuantumTextSecondary
import com.quantumpick.lottery.ui.theme.QuantumWarning
import com.quantumpick.lottery.ui.viewmodel.GeneratorViewModel

private data class FilterInfo(val code: String, val title: String, val description: String)

private val filterDescriptions = listOf(
    FilterInfo("SUM", "Sum Range", "Ensures the sum of your picked numbers falls within the historical sweet spot where 70%+ of real jackpot winners land."),
    FilterInfo("GRP", "Group Distribution", "Numbers are divided into groups (1-9, 10-19, 20-29, etc.). This filter ensures your picks span multiple groups instead of clustering."),
    FilterInfo("POP", "Anti-Popular Pattern", "Rejects commonly played sequences (1-2-3-4-5, evenly spaced, all under 31). If a popular combo hits, you'd split the jackpot with thousands."),
    FilterInfo("CON", "Consecutive Cap", "Limits the number of back-to-back numbers (e.g., 14-15-16 is OK but 14-15-16-17 is rejected). Runs of 4+ are statistically rare in real drawings.")
)

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun GeneratorScreen(
    gameId: String,
    isPro: Boolean,
    onBack: () -> Unit,
    onShowInterstitial: () -> Unit,
    onShowRewarded: (onRewarded: () -> Unit) -> Unit,
    viewModel: GeneratorViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()
    var selectedFilter by remember { mutableStateOf<FilterInfo?>(null) }
    val sheetState = rememberModalBottomSheetState()

    val context = LocalContext.current
    LaunchedEffect(gameId) {
        viewModel.setGame(gameId)
        // Preload interstitial on screen entry
        AdManager.loadInterstitial(context)
    }

    // Sync isPro from NavGraph → ViewModel
    LaunchedEffect(isPro) {
        viewModel.setProStatus(isPro)
    }

    val game = state.game ?: return

    // Filter tooltip bottom sheet
    if (selectedFilter != null) {
        ModalBottomSheet(
            onDismissRequest = { selectedFilter = null },
            sheetState = sheetState,
            containerColor = QuantumSurface
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = selectedFilter!!.title,
                    fontFamily = OrbitronFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = QuantumGreen
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = selectedFilter!!.description,
                    fontFamily = JetBrainsMonoFamily,
                    fontSize = 14.sp,
                    color = QuantumTextPrimary,
                    lineHeight = 22.sp
                )
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Text(
                    text = game.name,
                    fontFamily = OrbitronFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = QuantumGreen
                )
            },
            navigationIcon = {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = QuantumGreen
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(containerColor = QuantumBlack)
        )

        Box(modifier = Modifier.weight(1f)) {
            BackgroundGrid()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Filter badges with tap-to-toggle (unlocked) or tap-to-explain (locked)
                if (game.useFilters) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        filterDescriptions.forEach { info ->
                            val isActive = when (info.code) {
                                "SUM" -> state.filters.sumRangeEnabled
                                "GRP" -> state.filters.groupDistributionEnabled
                                "POP" -> state.filters.antiPopularEnabled
                                "CON" -> state.filters.consecutiveCapEnabled
                                else -> false
                            }
                            val isLocked = when (info.code) {
                                "POP", "CON" -> !state.isPro
                                else -> false
                            }
                            FilterBadge(
                                text = info.code,
                                active = isActive,
                                locked = isLocked,
                                modifier = Modifier.clickable {
                                    if (isLocked) {
                                        // Show tooltip for locked filters
                                        selectedFilter = info
                                    } else {
                                        // Toggle the filter
                                        viewModel.toggleFilter(info.code)
                                    }
                                }
                            )
                        }
                    }
                }

                // Main display area
                GlowingCard(
                    glowEnabled = state.isRevealed,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp)
                    ) {
                        // Particle burst overlay
                        ParticleBurst(trigger = state.showParticles)

                        if (state.isGenerating) {
                            WavefunctionSpinner()
                        } else if (state.currentPick != null && state.isRevealed) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Main numbers
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(
                                        8.dp,
                                        Alignment.CenterHorizontally
                                    ),
                                    verticalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    state.currentPick!!.mainNumbers.forEachIndexed { index, num ->
                                        LotteryBall(
                                            number = num,
                                            index = index,
                                            isRevealed = true
                                        )
                                    }
                                    state.currentPick!!.bonusNumber?.let { bonus ->
                                        Spacer(modifier = Modifier.width(8.dp))
                                        LotteryBall(
                                            number = bonus,
                                            index = state.currentPick!!.mainNumbers.size,
                                            isBonus = true,
                                            isRevealed = true
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                Text(
                                    text = "Sum: ${state.currentPick!!.sum}",
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 14.sp,
                                    color = QuantumTextSecondary
                                )
                                Text(
                                    text = "Odds: ${game.jackpotOdds}",
                                    fontFamily = JetBrainsMonoFamily,
                                    fontSize = 12.sp,
                                    color = QuantumTextMuted
                                )
                            }
                        } else {
                            Text(
                                text = "TAP GENERATE\nTO COLLAPSE THE\nWAVEFUNCTION",
                                fontFamily = OrbitronFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = QuantumTextMuted,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 40.dp)
                            )
                        }
                    }
                }

                // Batch picks display
                if (state.batchPicks.size > 1) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "BATCH RESULTS",
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = QuantumBlue
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    state.batchPicks.forEachIndexed { idx, pick ->
                        val nums = pick.mainNumbers.joinToString(" - ")
                        val bonus = pick.bonusNumber?.let { " + $it" } ?: ""
                        Text(
                            text = "#${idx + 1}: $nums$bonus  (sum: ${pick.sum})",
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 12.sp,
                            color = QuantumTextSecondary,
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Generate button
                Button(
                    onClick = {
                        viewModel.generate()
                        if (viewModel.shouldShowInterstitial()) {
                            viewModel.onInterstitialShown()
                            onShowInterstitial()
                        }
                    },
                    enabled = !state.isGenerating,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = QuantumGreen,
                        contentColor = QuantumBlack
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text(
                        text = "GENERATE",
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = QuantumBlack
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Batch generate button
                OutlinedButton(
                    onClick = {
                        if (state.isPro) {
                            viewModel.batchGenerate()
                        } else {
                            onShowRewarded { viewModel.batchGenerate() }
                        }
                    },
                    enabled = !state.isGenerating,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = QuantumGreen),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                ) {
                    Text(
                        text = if (state.isPro) "BATCH GENERATE (5x)" else "\u25B6 BATCH GENERATE (5x)",
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = QuantumGreen
                    )
                }

                // Disclaimer
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = "For entertainment only. Does not guarantee wins.",
                    fontFamily = JetBrainsMonoFamily,
                    fontSize = 10.sp,
                    color = QuantumWarning,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun WavefunctionSpinner() {
    val infiniteTransition = rememberInfiniteTransition(label = "spinner")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing)
        ),
        label = "spinner_rotation"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(vertical = 32.dp)
    ) {
        CircularProgressIndicator(
            color = QuantumGreen,
            strokeWidth = 3.dp,
            modifier = Modifier
                .size(48.dp)
                .rotate(rotation)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "COLLAPSING WAVEFUNCTION...",
            fontFamily = OrbitronFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 10.sp,
            color = QuantumGreen
        )
    }
}
