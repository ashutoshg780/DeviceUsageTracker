package com.screentime.tracker.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.work.*
import com.screentime.tracker.data.repository.UsageRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class UsageMonitoringService : Service() {
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        scheduleUsageSync()
        return START_STICKY
    }
    
    private fun scheduleUsageSync() {
        val workRequest = PeriodicWorkRequestBuilder<UsageSyncWorker>(
            1, TimeUnit.HOURS
        ).build()
        
        WorkManager.getInstance(applicationContext)
            .enqueueUniquePeriodicWork(
                "usage_sync_work",
                ExistingPeriodicWorkPolicy.KEEP,
                workRequest
            )
    }
}

class UsageSyncWorker(
    context: android.content.Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {
    
    override suspend fun doWork(): Result {
        return try {
            val repository = UsageRepository(applicationContext)
            
            // Fetch and store usage stats
            repository.fetchAndStoreUsageStats()
            
            // Check limits and send notifications
            checkLimitsAndNotify(repository)
            
            // Clean old data
            repository.cleanOldData()
            
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
    
    private suspend fun checkLimitsAndNotify(repository: UsageRepository) {
        val categories = listOf(
            com.screentime.tracker.utils.Constants.CATEGORY_SOCIAL_MEDIA,
            com.screentime.tracker.utils.Constants.CATEGORY_ENTERTAINMENT,
            com.screentime.tracker.utils.Constants.CATEGORY_EDUCATION
        )
        
        val notificationHelper = NotificationHelper(applicationContext)
        
        categories.forEach { category ->
            val isExceeded = repository.checkLimitExceeded(category)
            val remaining = repository.getRemainingTime(category)
            
            if (isExceeded) {
                notificationHelper.showLimitReachedNotification(category)
            } else if (remaining in 1..10) {
                notificationHelper.showWarningNotification(category, remaining)
            }
        }
    }
}
