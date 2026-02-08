package com.example.mapup

import android.app.Application
import com.example.mapup.di.AppComponent
import com.example.mapup.di.DaggerAppComponent
import com.example.mapup.di.DatabaseModule

class MapUpApp : Application() {

    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()

        appComponent = DaggerAppComponent.builder()
            .databaseModule(DatabaseModule(this))
            .build()
    }
}
