package com.screentime.tracker

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
//import com.facebook.ads.AudienceNetworkAds
import com.google.android.gms.ads.MobileAds
import com.google.firebase.FirebaseApp
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
//import com.google.firebase.remoteconfig.ktx.remoteConfigSettings
import com.google.firebase.remoteconfig.remoteConfigSettings
import com.screentime.tracker.ads.AdsManager
import com.screentime.tracker.data.database.AppDatabase
import com.screentime.tracker.utils.Constants

class ScreenTimeApp : Application() {

    companion object {
        lateinit var instance: ScreenTimeApp
            private set
        
        val database: AppDatabase by lazy {
            AppDatabase.getDatabase(instance)
        }
        
        val adsManager: AdsManager by lazy {
            AdsManager(instance)
        }
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        
        // Initialize Firebase
        FirebaseApp.initializeApp(this)
        initializeRemoteConfig()
        
        // Initialize AdMob
        MobileAds.initialize(this) {}
        
        // Initialize Facebook Audience Network
//        AudienceNetworkAds.initialize(this)
        
        // Create notification channel
        createNotificationChannel()
        
        // Initialize AdsManager
        adsManager.initialize()
    }

    private fun initializeRemoteConfig() {
        val remoteConfig = FirebaseRemoteConfig.getInstance()
        val configSettings = remoteConfigSettings {
            minimumFetchIntervalInSeconds = 3600 // 1 hour
        }
        remoteConfig.setConfigSettingsAsync(configSettings)
        
        // Set default values
        remoteConfig.setDefaultsAsync(R.xml.remote_config_defaults)
        
        // Fetch and activate
        remoteConfig.fetchAndActivate()
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                Constants.NOTIFICATION_CHANNEL_ID,
                "Screen Time Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Notifications for screen time limit alerts"
                enableVibration(true)
            }
            
            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannel(channel)
        }
    }
}
