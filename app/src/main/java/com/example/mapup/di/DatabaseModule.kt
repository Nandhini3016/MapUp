package com.example.mapup.di

import android.content.Context
import com.example.mapup.data.local.AppDatabase
import com.example.mapup.data.local.dao.TrackingDao
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule(private val context: Context) {

    @Provides
    @Singleton
    fun provideDatabase(): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideTrackingDao(db: AppDatabase): TrackingDao {
        return db.trackingDao()
    }
}
