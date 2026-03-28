package com.quantumpick.lottery.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.quantumpick.lottery.data.model.GeneratedPick
import com.quantumpick.lottery.data.model.IntListConverter

@Database(entities = [GeneratedPick::class], version = 1, exportSchema = true)
@TypeConverters(IntListConverter::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun pickDao(): PickDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "quantum_pick_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
