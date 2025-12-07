package com.example.flowease

import android.app.Application
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.flowease.di.AppContainer
import com.example.flowease.ui.notifications.NotificationHelper
import com.example.flowease.ui.notifications.NotificationWorker
import java.util.concurrent.TimeUnit

class FlowEaseApplication : Application() {
    
    // Container for manual DI
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        
        // Initialize Notification Channel
        NotificationHelper(this).createNotificationChannel()

        // Schedule Daily Check
        val workRequest = PeriodicWorkRequestBuilder<NotificationWorker>(1, TimeUnit.DAYS)
            .build()
        
        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "DailyCycleCheck",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}
