package com.example.lab4mobiki.di

import android.app.Application
import com.example.lab4mobiki.data.database.AppDatabase
import com.example.lab4mobiki.data.repository.ShipRepository

object AppModule {
    lateinit var database: AppDatabase
        private set
    
    lateinit var repository: ShipRepository
        private set
    
    fun initialize(application: Application) {
        database = AppDatabase.getDatabase(application)
        repository = ShipRepository(database.shipDao())
    }
}

