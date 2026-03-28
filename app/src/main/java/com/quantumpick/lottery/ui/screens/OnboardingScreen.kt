package com.quantumpick.lottery.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.quantumpick.lottery.ui.components.BackgroundGrid
import com.quantumpick.lottery.ui.components.FilterBadge
import com.quantumpick.lottery.ui.theme.JetBrainsMonoFamily
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumBlack
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumTextMuted
import com.quantumpick.lottery.ui.theme.QuantumTextPrimary
import com.quantumpick.lottery.ui.theme.QuantumTextSecondary
import kotlinx.coroutines.launch

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(
    onFinished: () -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(QuantumBlack)
    ) {
        BackgroundGrid()

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Skip button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 48.dp, end = 16.dp),
                horizontalArrangement = Arrangement.End
            ) {
                if (pagerState.currentPage < 2) {
                    TextButton(onClick = onFinished) {
                        Text(
                            text = "SKIP",
                            fontFamily = OrbitronFamily,
                            fontWeight = FontWeight.Medium,
                            fontSize = 12.sp,
                            color = QuantumTextMuted
                        )
                    }
                }
            }

            // Pages
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                when (page) {
                    0 -> OnboardingPage1()
                    1 -> OnboardingPage2()
                    2 -> OnboardingPage3(onGetStarted = onFinished)
                }
            }

            // Page indicators
            Row(
                modifier = Modifier.padding(bottom = 32.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(3) { index ->
                    Box(
                        modifier = Modifier
                            .size(if (index == pagerState.currentPage) 10.dp else 8.dp)
                            .clip(CircleShape)
                            .background(
                                if (index == pagerState.currentPage) QuantumGreen
                                else QuantumTextMuted
                            )
                    )
                }
            }

            // Next / Get Started button
            if (pagerState.currentPage < 2) {
                Button(
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    },
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = QuantumGreen,
                        contentColor = QuantumBlack
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 16.dp)
                        .height(52.dp)
                ) {
                    Text(
                        text = "NEXT",
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = QuantumBlack
                    )
                }
            } else {
                Spacer(modifier = Modifier.height(68.dp))
            }
        }
    }
}

@Composable
private fun OnboardingPage1() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "QUANTUM PICK",
            fontFamily = OrbitronFamily,
            fontWeight = FontWeight.Black,
            fontSize = 28.sp,
            color = QuantumGreen,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "NOT JUST RANDOM",
            fontFamily = OrbitronFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = QuantumTextPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Quantum Pick uses statistical filters based on historical winning patterns \u2014 not just raw random number generation.\n\nYour picks are generated to match the distribution profiles that actually appear in real lottery drawings.",
            fontFamily = JetBrainsMonoFamily,
            fontSize = 14.sp,
            color = QuantumTextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
    }
}

@Composable
private fun OnboardingPage2() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "YOUR EDGE",
            fontFamily = OrbitronFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = QuantumTextPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(28.dp))

        // Filter explanations
        FilterExplanation(
            code = "SUM",
            title = "Sum Range",
            description = "Numbers sum to the sweet spot where 70%+ of jackpots land"
        )
        Spacer(modifier = Modifier.height(16.dp))
        FilterExplanation(
            code = "GRP",
            title = "Group Distribution",
            description = "Picks span multiple number groups, avoiding clusters"
        )
        Spacer(modifier = Modifier.height(16.dp))
        FilterExplanation(
            code = "POP",
            title = "Anti-Popular",
            description = "Avoids commonly played combos so you don't split a jackpot"
        )
        Spacer(modifier = Modifier.height(16.dp))
        FilterExplanation(
            code = "CON",
            title = "Consecutive Cap",
            description = "Limits back-to-back numbers that rarely appear in real draws"
        )
    }
}

@Composable
private fun FilterExplanation(code: String, title: String, description: String) {
    Row(
        verticalAlignment = Alignment.Top,
        modifier = Modifier.fillMaxWidth()
    ) {
        FilterBadge(text = code, active = true, locked = false)
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontFamily = OrbitronFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = QuantumGreen
            )
            Text(
                text = description,
                fontFamily = JetBrainsMonoFamily,
                fontSize = 12.sp,
                color = QuantumTextSecondary,
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
private fun OnboardingPage3(onGetStarted: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "GET STARTED",
            fontFamily = OrbitronFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = QuantumTextPrimary,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Choose a game, tap Generate, and let the wavefunction collapse.\n\nYour picks are automatically saved to History so you never lose a number.",
            fontFamily = JetBrainsMonoFamily,
            fontSize = 14.sp,
            color = QuantumTextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = onGetStarted,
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
                text = "LET'S GO",
                fontFamily = OrbitronFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = QuantumBlack
            )
        }
    }
}
