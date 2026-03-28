package com.quantumpick.lottery.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.quantumpick.lottery.data.db.AppDatabase
import com.quantumpick.lottery.data.model.GeneratedPick
import com.quantumpick.lottery.data.repository.GameRepository
import com.quantumpick.lottery.data.repository.HistoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HistoryUiState(
    val picks: List<GeneratedPick> = emptyList(),
    val selectedGameFilter: String? = null,
    val isLoading: Boolean = true
)

class HistoryViewModel(application: Application) : AndroidViewModel(application) {

    private val historyRepository = HistoryRepository(
        AppDatabase.getInstance(application).pickDao()
    )

    private val _uiState = MutableStateFlow(HistoryUiState())
    val uiState: StateFlow<HistoryUiState> = _uiState.asStateFlow()

    init {
        loadPicks()
    }

    private fun loadPicks() {
        viewModelScope.launch {
            val flow = if (_uiState.value.selectedGameFilter != null) {
                historyRepository.getPicksByGame(_uiState.value.selectedGameFilter!!)
            } else {
                historyRepository.getAllPicks()
            }
            flow.collect { picks ->
                _uiState.value = _uiState.value.copy(
                    picks = picks,
                    isLoading = false
                )
            }
        }
    }

    fun setGameFilter(gameId: String?) {
        _uiState.value = _uiState.value.copy(
            selectedGameFilter = gameId,
            isLoading = true
        )
        loadPicks()
    }

    fun toggleFavorite(pick: GeneratedPick) {
        viewModelScope.launch {
            historyRepository.toggleFavorite(pick)
        }
    }

    fun deletePick(pick: GeneratedPick) {
        viewModelScope.launch {
            historyRepository.deletePick(pick)
        }
    }

    fun getGameName(gameId: String): String {
        return GameRepository.getGame(gameId)?.name ?: gameId
    }
}
