package com.example.flowease.di

import android.content.Context
import androidx.room.Room
import com.example.flowease.core.data.local.AppDatabaseV2
import com.example.flowease.core.data.repository.CycleRepository
import com.example.flowease.core.data.repository.SettingsRepository

class AppContainer(private val context: Context) {
    
    val database: AppDatabaseV2 by lazy {
        Room.databaseBuilder(context, AppDatabaseV2::class.java, "flowease-v2.db")
            .fallbackToDestructiveMigration() // Simplicity for dev
            .build()
    }

    val cycleRepository: CycleRepository by lazy {
        CycleRepository(database.dayLogDao())
    }

    val settingsRepository: SettingsRepository by lazy {
        SettingsRepository(database.userSettingsDao())
    }
}
