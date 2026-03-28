package com.quantumpick.lottery.data.repository

import com.quantumpick.lottery.data.db.PickDao
import com.quantumpick.lottery.data.model.GeneratedPick
import kotlinx.coroutines.flow.Flow

class HistoryRepository(private val pickDao: PickDao) {

    fun getAllPicks(): Flow<List<GeneratedPick>> = pickDao.getAllPicks()

    fun getPicksByGame(gameId: String): Flow<List<GeneratedPick>> =
        pickDao.getPicksByGame(gameId)

    fun getFavorites(): Flow<List<GeneratedPick>> = pickDao.getFavorites()

    suspend fun savePick(pick: GeneratedPick): Long = pickDao.insert(pick)

    suspend fun savePicks(picks: List<GeneratedPick>) = pickDao.insertAll(picks)

    suspend fun toggleFavorite(pick: GeneratedPick) {
        pickDao.update(pick.copy(isFavorite = !pick.isFavorite))
    }

    suspend fun deletePick(pick: GeneratedPick) = pickDao.delete(pick)

    suspend fun getPickCount(): Int = pickDao.getPickCount()

    suspend fun trimForFreeUser() = pickDao.trimOldPicks(keepCount = 20)
}
