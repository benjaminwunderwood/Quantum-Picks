package com.quantumpick.lottery.ui.viewmodel

import android.app.Application
import androidx.datastore.preferences.core.edit
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.quantumpick.lottery.data.PreferenceKeys
import com.quantumpick.lottery.data.dataStore
import com.quantumpick.lottery.data.db.AppDatabase
import com.quantumpick.lottery.data.model.GeneratedPick
import com.quantumpick.lottery.data.model.LotteryGame
import com.quantumpick.lottery.data.model.StatisticalFilters
import com.quantumpick.lottery.data.repository.GameRepository
import com.quantumpick.lottery.data.repository.HistoryRepository
import com.quantumpick.lottery.domain.NumberGenerator
import android.util.Log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

data class GeneratorUiState(
    val game: LotteryGame? = null,
    val currentPick: GeneratedPick? = null,
    val batchPicks: List<GeneratedPick> = emptyList(),
    val isGenerating: Boolean = false,
    val isRevealed: Boolean = false,
    val showParticles: Boolean = false,
    val filters: StatisticalFilters = StatisticalFilters.FREE_DEFAULT,
    val generateCount: Int = 0,
    val isPro: Boolean = false,
    val totalGenerationCount: Long = 0,
    val lastInterstitialTimestamp: Long = 0
)

class GeneratorViewModel(application: Application) : AndroidViewModel(application) {

    companion object {
        private const val TAG = "GeneratorViewModel"
        private const val INTERSTITIAL_COOLDOWN_MS = 90_000L
    }

    private val historyRepository = HistoryRepository(
        AppDatabase.getInstance(application).pickDao()
    )

    private val dataStore = application.dataStore

    private val _uiState = MutableStateFlow(GeneratorUiState())
    val uiState: StateFlow<GeneratorUiState> = _uiState.asStateFlow()

    init {
        // Load persistent values from DataStore
        viewModelScope.launch {
            val prefs = dataStore.data.first()
            val totalCount = prefs[PreferenceKeys.TOTAL_GENERATION_COUNT] ?: 0L
            val lastTimestamp = prefs[PreferenceKeys.LAST_INTERSTITIAL_TIMESTAMP] ?: 0L
            val antiPopular = prefs[PreferenceKeys.PRO_ANTI_POPULAR_ENABLED] ?: false
            val consecutiveCap = prefs[PreferenceKeys.PRO_CONSECUTIVE_CAP_ENABLED] ?: false
            _uiState.value = _uiState.value.copy(
                totalGenerationCount = totalCount,
                lastInterstitialTimestamp = lastTimestamp
            )
            Log.d(TAG, "Loaded persistent state: totalCount=$totalCount, lastAdTimestamp=$lastTimestamp, antiPop=$antiPopular, conCap=$consecutiveCap")
        }
    }

    fun setGame(gameId: String) {
        val game = GameRepository.getGame(gameId)
        _uiState.value = _uiState.value.copy(
            game = game,
            currentPick = null,
            batchPicks = emptyList(),
            isRevealed = false,
            showParticles = false
        )
    }

    fun setProStatus(isPro: Boolean) {
        _uiState.value = _uiState.value.copy(isPro = isPro)
        // Sync filters based on pro status
        if (isPro) {
            loadFilterPreferences()
        } else {
            // Force pro filters off for free users
            val currentFilters = _uiState.value.filters
            _uiState.value = _uiState.value.copy(
                filters = currentFilters.copy(
                    antiPopularEnabled = false,
                    consecutiveCapEnabled = false
                )
            )
        }
    }

    private fun loadFilterPreferences() {
        viewModelScope.launch {
            val prefs = dataStore.data.first()
            val antiPopular = prefs[PreferenceKeys.PRO_ANTI_POPULAR_ENABLED] ?: false
            val consecutiveCap = prefs[PreferenceKeys.PRO_CONSECUTIVE_CAP_ENABLED] ?: false
            val currentFilters = _uiState.value.filters
            _uiState.value = _uiState.value.copy(
                filters = currentFilters.copy(
                    antiPopularEnabled = antiPopular,
                    consecutiveCapEnabled = consecutiveCap
                )
            )
            Log.d(TAG, "Loaded filter prefs: antiPopular=$antiPopular, consecutiveCap=$consecutiveCap")
        }
    }

    fun toggleFilter(code: String) {
        val filters = _uiState.value.filters
        val newFilters = when (code) {
            "SUM" -> filters.copy(sumRangeEnabled = !filters.sumRangeEnabled)
            "GRP" -> filters.copy(groupDistributionEnabled = !filters.groupDistributionEnabled)
            "POP" -> if (_uiState.value.isPro) {
                val newVal = !filters.antiPopularEnabled
                persistFilterPref(PreferenceKeys.PRO_ANTI_POPULAR_ENABLED, newVal)
                filters.copy(antiPopularEnabled = newVal)
            } else filters
            "CON" -> if (_uiState.value.isPro) {
                val newVal = !filters.consecutiveCapEnabled
                persistFilterPref(PreferenceKeys.PRO_CONSECUTIVE_CAP_ENABLED, newVal)
                filters.copy(consecutiveCapEnabled = newVal)
            } else filters
            else -> filters
        }
        _uiState.value = _uiState.value.copy(filters = newFilters)
    }

    private fun persistFilterPref(key: androidx.datastore.preferences.core.Preferences.Key<Boolean>, value: Boolean) {
        viewModelScope.launch {
            dataStore.edit { it[key] = value }
        }
    }

    private suspend fun incrementTotalCount(): Long {
        val newCount = _uiState.value.totalGenerationCount + 1
        _uiState.value = _uiState.value.copy(totalGenerationCount = newCount)
        dataStore.edit { it[PreferenceKeys.TOTAL_GENERATION_COUNT] = newCount }
        return newCount
    }

    fun generate() {
        val game = _uiState.value.game ?: return

        // Increment in-memory counter for session display
        val newCount = _uiState.value.generateCount + 1
        _uiState.value = _uiState.value.copy(generateCount = newCount)
        Log.d(TAG, "Generate #$newCount for ${game.name}")

        viewModelScope.launch {
            // Increment persistent counter
            val totalCount = incrementTotalCount()
            Log.d(TAG, "Total lifetime generates: $totalCount")

            _uiState.value = _uiState.value.copy(
                isGenerating = true,
                isRevealed = false,
                showParticles = false,
                batchPicks = emptyList()
            )

            delay(600) // Wavefunction collapse animation time

            val pick = NumberGenerator.generate(game, _uiState.value.filters)

            _uiState.value = _uiState.value.copy(
                currentPick = pick,
                isGenerating = false,
                isRevealed = true,
                showParticles = true
            )

            // Auto-save to history
            historyRepository.savePick(pick)
            if (!_uiState.value.isPro) {
                historyRepository.trimForFreeUser()
            }

            delay(1000)
            _uiState.value = _uiState.value.copy(showParticles = false)
        }
    }

    fun batchGenerate() {
        val game = _uiState.value.game ?: return

        // Batch counts as 1 generate toward interstitial counter
        val newCount = _uiState.value.generateCount + 1
        _uiState.value = _uiState.value.copy(generateCount = newCount)
        Log.d(TAG, "Batch generate #$newCount for ${game.name}")

        viewModelScope.launch {
            // Increment persistent counter
            val totalCount = incrementTotalCount()
            Log.d(TAG, "Total lifetime generates: $totalCount")

            _uiState.value = _uiState.value.copy(
                isGenerating = true,
                isRevealed = false,
                showParticles = false,
                currentPick = null
            )

            delay(600)

            val picks = NumberGenerator.generateBatch(game, _uiState.value.filters)
            _uiState.value = _uiState.value.copy(
                batchPicks = picks,
                currentPick = picks.firstOrNull(),
                isGenerating = false,
                isRevealed = true,
                showParticles = true
            )

            // Auto-save all batch picks to history
            historyRepository.savePicks(picks)
            if (!_uiState.value.isPro) {
                historyRepository.trimForFreeUser()
            }

            delay(1000)
            _uiState.value = _uiState.value.copy(showParticles = false)
        }
    }

    fun updateFilters(filters: StatisticalFilters) {
        _uiState.value = _uiState.value.copy(filters = filters)
    }

    fun shouldShowInterstitial(): Boolean {
        val totalCount = _uiState.value.totalGenerationCount
        val isPro = _uiState.value.isPro
        val lastAdTime = _uiState.value.lastInterstitialTimestamp
        val now = System.currentTimeMillis()
        val cooldownElapsed = now - lastAdTime > INTERSTITIAL_COOLDOWN_MS

        val shouldShow = !isPro &&
                totalCount % 5 == 0L &&
                totalCount > 0 &&
                cooldownElapsed

        Log.d(TAG, "shouldShowInterstitial: totalCount=$totalCount, isPro=$isPro, cooldownElapsed=$cooldownElapsed, showing=$shouldShow")
        if (shouldShow) {
            Log.d(TAG, "Interstitial shown after $totalCount lifetime generates")
        }
        return shouldShow
    }

    fun onInterstitialShown() {
        val now = System.currentTimeMillis()
        _uiState.value = _uiState.value.copy(lastInterstitialTimestamp = now)
        viewModelScope.launch {
            dataStore.edit { it[PreferenceKeys.LAST_INTERSTITIAL_TIMESTAMP] = now }
        }
        Log.d(TAG, "Interstitial timestamp saved: $now")
    }
}
