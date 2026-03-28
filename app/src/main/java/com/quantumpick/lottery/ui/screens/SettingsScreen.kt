package com.quantumpick.lottery.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.datastore.preferences.core.edit
import com.quantumpick.lottery.data.PreferenceKeys
import com.quantumpick.lottery.data.dataStore
import com.quantumpick.lottery.ui.components.BackgroundGrid
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import com.quantumpick.lottery.ui.theme.JetBrainsMonoFamily
import com.quantumpick.lottery.ui.theme.OrbitronFamily
import com.quantumpick.lottery.ui.theme.QuantumBlack
import com.quantumpick.lottery.ui.theme.QuantumBlue
import com.quantumpick.lottery.ui.theme.QuantumBorder
import com.quantumpick.lottery.ui.theme.QuantumGreen
import com.quantumpick.lottery.ui.theme.QuantumGreenDark
import com.quantumpick.lottery.ui.theme.QuantumSurface
import com.quantumpick.lottery.ui.theme.QuantumTextMuted
import com.quantumpick.lottery.ui.theme.QuantumTextPrimary
import com.quantumpick.lottery.ui.theme.QuantumTextSecondary
import com.quantumpick.lottery.ui.theme.QuantumWarning

private const val PRIVACY_POLICY_URL = "https://benjaminwunderwood.github.io/Quantum-Picks/privacy-policy"

@Composable
fun SettingsScreen(
    isPro: Boolean,
    onUpgradeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var sumRangeEnabled by remember { mutableStateOf(true) }
    var groupDistEnabled by remember { mutableStateOf(true) }
    val antiPopularEnabled by context.dataStore.data
        .map { it[PreferenceKeys.PRO_ANTI_POPULAR_ENABLED] ?: false }
        .collectAsState(initial = false)
    val consecutiveCapEnabled by context.dataStore.data
        .map { it[PreferenceKeys.PRO_CONSECUTIVE_CAP_ENABLED] ?: false }
        .collectAsState(initial = false)

    Box(modifier = modifier.fillMaxSize()) {
        BackgroundGrid()

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "SETTINGS",
                fontFamily = OrbitronFamily,
                fontWeight = FontWeight.Black,
                fontSize = 24.sp,
                color = QuantumGreen
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Pro Upgrade Card
            if (!isPro) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = QuantumSurface),
                    border = BorderStroke(1.dp, QuantumGreen.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "QUANTUM PICK PRO",
                            fontFamily = OrbitronFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = QuantumGreen
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Remove all ads and unlock advanced statistical filters",
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 13.sp,
                            color = QuantumTextSecondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))

                        val features = listOf(
                            "No banner, interstitial, or rewarded ads",
                            "Anti-Popular Pattern filter",
                            "Consecutive Cap filter",
                            "Unlimited saved history",
                            "Enhanced particle animations"
                        )
                        features.forEach { feature ->
                            Text(
                                text = "  \u2713  $feature",
                                fontFamily = JetBrainsMonoFamily,
                                fontSize = 12.sp,
                                color = QuantumTextPrimary,
                                modifier = Modifier.padding(vertical = 2.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = onUpgradeClick,
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = QuantumGreen,
                                contentColor = QuantumBlack
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                        ) {
                            Text(
                                text = "UPGRADE — \$2.99",
                                fontFamily = OrbitronFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = QuantumBlack
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }

            // Filter Settings
            Text(
                text = "STATISTICAL FILTERS",
                fontFamily = OrbitronFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = QuantumBlue
            )

            Spacer(modifier = Modifier.height(12.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = QuantumSurface),
                border = BorderStroke(1.dp, QuantumBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    FilterToggle(
                        title = "Sum Range",
                        description = "Numbers sum to the historical sweet spot",
                        enabled = sumRangeEnabled,
                        onToggle = { sumRangeEnabled = it },
                        locked = false
                    )
                    FilterToggle(
                        title = "Group Distribution",
                        description = "Picks span multiple number groups",
                        enabled = groupDistEnabled,
                        onToggle = { groupDistEnabled = it },
                        locked = false
                    )
                    FilterToggle(
                        title = "Anti-Popular Pattern",
                        description = "Avoids commonly played combinations",
                        enabled = antiPopularEnabled,
                        onToggle = { newVal ->
                            if (isPro) {
                                scope.launch {
                                    context.dataStore.edit { it[PreferenceKeys.PRO_ANTI_POPULAR_ENABLED] = newVal }
                                }
                            }
                        },
                        locked = !isPro
                    )
                    FilterToggle(
                        title = "Consecutive Cap",
                        description = "Limits back-to-back numbers",
                        enabled = consecutiveCapEnabled,
                        onToggle = { newVal ->
                            if (isPro) {
                                scope.launch {
                                    context.dataStore.edit { it[PreferenceKeys.PRO_CONSECUTIVE_CAP_ENABLED] = newVal }
                                }
                            }
                        },
                        locked = !isPro
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // About
            Text(
                text = "ABOUT",
                fontFamily = OrbitronFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = QuantumBlue
            )
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                colors = CardDefaults.cardColors(containerColor = QuantumSurface),
                border = BorderStroke(1.dp, QuantumBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Quantum Pick v1.0.2",
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 13.sp,
                        color = QuantumTextPrimary
                    )
                    Text(
                        text = "Developed by Ourania Labs",
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 12.sp,
                        color = QuantumTextSecondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Privacy Policy",
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 12.sp,
                        color = QuantumBlue,
                        modifier = Modifier.clickable {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(PRIVACY_POLICY_URL))
                            context.startActivity(intent)
                        }
                    )
                }
            }

            // Responsible gaming
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "For entertainment purposes only. Generated numbers do not guarantee wins. All outcomes are determined by official lottery drawings. You must be 18+ to use this app. If you or someone you know has a gambling problem, call 1-800-GAMBLER.",
                fontFamily = JetBrainsMonoFamily,
                fontSize = 10.sp,
                color = QuantumWarning,
                modifier = Modifier.padding(bottom = 80.dp)
            )
        }
    }
}

@Composable
private fun FilterToggle(
    title: String,
    description: String,
    enabled: Boolean,
    onToggle: (Boolean) -> Unit,
    locked: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = title,
                    fontFamily = OrbitronFamily,
                    fontWeight = FontWeight.Medium,
                    fontSize = 13.sp,
                    color = if (locked) QuantumTextMuted else QuantumTextPrimary
                )
                if (locked) {
                    Text(
                        text = "  PRO",
                        fontFamily = OrbitronFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.sp,
                        color = QuantumWarning
                    )
                }
            }
            Text(
                text = description,
                fontFamily = JetBrainsMonoFamily,
                fontSize = 11.sp,
                color = QuantumTextMuted
            )
        }

        Switch(
            checked = enabled,
            onCheckedChange = onToggle,
            enabled = !locked,
            colors = SwitchDefaults.colors(
                checkedThumbColor = QuantumGreen,
                checkedTrackColor = QuantumGreenDark.copy(alpha = 0.4f),
                uncheckedThumbColor = QuantumTextMuted,
                uncheckedTrackColor = QuantumBorder
            )
        )
    }
}
