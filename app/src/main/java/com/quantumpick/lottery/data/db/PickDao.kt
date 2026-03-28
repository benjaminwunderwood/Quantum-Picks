package com.quantumpick.lottery.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.quantumpick.lottery.data.model.GeneratedPick
import kotlinx.coroutines.flow.Flow

@Dao
interface PickDao {

    @Query("SELECT * FROM picks ORDER BY timestamp DESC")
    fun getAllPicks(): Flow<List<GeneratedPick>>

    @Query("SELECT * FROM picks WHERE gameId = :gameId ORDER BY timestamp DESC")
    fun getPicksByGame(gameId: String): Flow<List<GeneratedPick>>

    @Query("SELECT * FROM picks WHERE isFavorite = 1 ORDER BY timestamp DESC")
    fun getFavorites(): Flow<List<GeneratedPick>>

    @Query("SELECT COUNT(*) FROM picks")
    suspend fun getPickCount(): Int

    @Insert
    suspend fun insert(pick: GeneratedPick): Long

    @Insert
    suspend fun insertAll(picks: List<GeneratedPick>)

    @Update
    suspend fun update(pick: GeneratedPick)

    @Delete
    suspend fun delete(pick: GeneratedPick)

    @Query("DELETE FROM picks WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM picks WHERE isFavorite = 0 AND id NOT IN (SELECT id FROM picks ORDER BY timestamp DESC LIMIT :keepCount)")
    suspend fun trimOldPicks(keepCount: Int = 20)
}
