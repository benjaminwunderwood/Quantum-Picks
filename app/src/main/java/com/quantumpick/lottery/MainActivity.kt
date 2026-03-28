package com.quantumpick.lottery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.lifecycleScope
import com.quantumpick.lottery.ads.AdManager
import com.quantumpick.lottery.ads.RewardedAdHelper
import com.quantumpick.lottery.billing.BillingManager
import com.quantumpick.lottery.data.PreferenceKeys
import com.quantumpick.lottery.data.dataStore
import com.quantumpick.lottery.navigation.QuantumNavGraph
import com.quantumpick.lottery.ui.screens.OnboardingScreen
import com.quantumpick.lottery.ui.theme.QuantumTheme
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private lateinit var billingManager: BillingManager
    private var showOnboarding by mutableStateOf<Boolean?>(null) // null = loading

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        billingManager = BillingManager(this)

        // Check onboarding state
        lifecycleScope.launch {
            val shown = dataStore.data.map { it[PreferenceKeys.ONBOARDING_SHOWN] ?: false }.first()
            showOnboarding = !shown
        }

        setContent {
            val isPro by billingManager.isPro.collectAsState()

            QuantumTheme {
                when (showOnboarding) {
                    null -> {} // Still loading
                    true -> OnboardingScreen(
                        onFinished = {
                            lifecycleScope.launch {
                                dataStore.edit { it[PreferenceKeys.ONBOARDING_SHOWN] = true }
                            }
                            showOnboarding = false
                        }
                    )
                    false -> QuantumNavGraph(
                        isPro = isPro,
                        onUpgradeClick = {
                            billingManager.launchPurchaseFlow(this)
                        },
                        onShowInterstitial = {
                            if (!isPro) {
                                AdManager.showInterstitial(this)
                            }
                        },
                        onShowRewarded = { onRewarded ->
                            if (isPro) {
                                onRewarded()
                            } else {
                                RewardedAdHelper.show(
                                    activity = this,
                                    onRewarded = onRewarded
                                )
                            }
                        }
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        billingManager.destroy()
    }
}
