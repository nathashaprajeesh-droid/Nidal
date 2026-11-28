package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [LogoProjectEntity::class],
    version = 1,
    exportSchema = false
)
abstract class LogoDatabase : RoomDatabase() {
    abstract fun logoProjectDao(): LogoProjectDao

    companion object {
        @Volatile
        private var INSTANCE: LogoDatabase? = null

        fun getInstance(context: Context): LogoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    LogoDatabase::class.java,
                    "logocraft_studio.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
