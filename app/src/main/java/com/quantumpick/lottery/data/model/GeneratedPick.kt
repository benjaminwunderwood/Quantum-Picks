package com.quantumpick.lottery.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter

@Entity(tableName = "picks")
data class GeneratedPick(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val gameId: String,
    val mainNumbers: List<Int>,
    val bonusNumber: Int? = null,
    val sum: Int,
    val timestamp: Long = System.currentTimeMillis(),
    val isFavorite: Boolean = false
)

class IntListConverter {
    @TypeConverter
    fun fromIntList(value: List<Int>): String = value.joinToString(",")

    @TypeConverter
    fun toIntList(value: String): List<Int> =
        if (value.isEmpty()) emptyList()
        else value.split(",").map { it.toInt() }
}
