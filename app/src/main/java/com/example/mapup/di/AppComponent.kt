package com.example.mapup.di

import com.example.mapup.MainActivity
import com.example.mapup.service.LocationTrackingService
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(
    modules = [
        AppModule::class,
        DatabaseModule::class,
        RepositoryModule::class,
        ViewModelModule::class
    ]
)
interface AppComponent {

    fun inject(activity: MainActivity)
    fun inject(service: LocationTrackingService)
}
