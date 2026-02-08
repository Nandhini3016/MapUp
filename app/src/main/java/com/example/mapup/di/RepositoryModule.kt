package com.example.mapup.di


import com.example.mapup.data.local.dao.TrackingDao
import com.example.mapup.repository.TrackingRepository
import com.example.mapup.repository.TrackingRepositoryImpl
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class RepositoryModule {

    @Provides
    @Singleton
    fun provideTrackingRepository(dao: TrackingDao): TrackingRepository {
        return TrackingRepositoryImpl(dao)
    }
}
