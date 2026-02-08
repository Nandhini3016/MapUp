package com.example.mapup.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.mapup.data.local.dao.TrackingDao
import com.example.mapup.data.local.entity.TrackPointEntity
import com.example.mapup.data.local.entity.TrackingSessionEntity

@Database(
    entities = [TrackingSessionEntity::class, TrackPointEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun trackingDao(): TrackingDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tracking_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
