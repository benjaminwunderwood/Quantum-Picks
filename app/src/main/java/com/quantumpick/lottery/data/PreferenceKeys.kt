package com.quantumpick.lottery.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "settings")

object PreferenceKeys {
    val ONBOARDING_SHOWN = booleanPreferencesKey("onboarding_shown")
    val TOTAL_GENERATION_COUNT = longPreferencesKey("total_generation_count")
    val LAST_INTERSTITIAL_TIMESTAMP = longPreferencesKey("last_interstitial_shown_timestamp")
    val PRO_ANTI_POPULAR_ENABLED = booleanPreferencesKey("pro_anti_popular_enabled")
    val PRO_CONSECUTIVE_CAP_ENABLED = booleanPreferencesKey("pro_consecutive_cap_enabled")
}
