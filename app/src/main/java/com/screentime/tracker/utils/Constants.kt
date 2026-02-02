package com.screentime.tracker.utils

object Constants {
    // App Categories
    const val CATEGORY_SOCIAL_MEDIA = "Social Media"
    const val CATEGORY_ENTERTAINMENT = "Entertainment"
    const val CATEGORY_EDUCATION = "Education"
    const val CATEGORY_OTHER = "Other"
    
    // Social Media Apps
    val SOCIAL_MEDIA_PACKAGES = setOf(
        "com.instagram.android",
        "com.facebook.katana",
        "com.facebook.orca",
        "com.snapchat.android",
        "com.twitter.android",
        "com.whatsapp"
    )
    
    // Entertainment Apps
    val ENTERTAINMENT_PACKAGES = setOf(
        "com.google.android.youtube",
        "com.netflix.mediaclient",
        "in.startv.hotstar",
        "com.spotify.music",
        "com.amazon.avod.thirdpartyclient"
    )
    
    // Education Apps
    val EDUCATION_PACKAGES = setOf(
        "com.google.android.apps.classroom",
        "org.khanacademy.android",
        "com.duolingo",
        "com.google.android.apps.docs"
    )
    
    // Default Time Limits (in minutes)
    const val DEFAULT_SOCIAL_MEDIA_LIMIT = 120 // 2 hours
    const val DEFAULT_ENTERTAINMENT_LIMIT = 180 // 3 hours
    const val DEFAULT_EDUCATION_LIMIT = 300 // 5 hours
    const val DEFAULT_OTHER_LIMIT = 60 // 1 hour
    
    // Time Limit Constraints
    const val MIN_LIMIT_MINUTES = 5
    const val MAX_LIMIT_MINUTES = 1440 // 24 hours
    
    // Notification
    const val NOTIFICATION_CHANNEL_ID = "screen_time_channel"
    const val NOTIFICATION_ID = 1001
    
    // SharedPreferences
    const val PREFS_NAME = "screen_time_prefs"
    const val PREFS_LAST_RESET_DATE = "last_reset_date"
    const val PREFS_INTERSTITIAL_COUNTER = "interstitial_counter"
    
    // Remote Config Keys
    const val RC_ADS_GLOBAL_ENABLE = "ads_global_enable"
    const val RC_SPLASH_AD_TYPE = "splash_ad_type"
    const val RC_HOME_INTERSTITIAL_ENABLE = "home_interstitial_enable"
    const val RC_HOME_INTERSTITIAL_COUNTER = "home_interstitial_counter"
    const val RC_BANNER_ENABLE = "banner_enable"
    const val RC_NATIVE_ENABLE = "native_enable"
    const val RC_REWARDED_ENABLE = "rewarded_enable"
    const val RC_AD_PRIORITY = "ad_priority"
    
    // Ad Types
    const val AD_TYPE_INTERSTITIAL = "interstitial"
    const val AD_TYPE_APP_OPEN = "app_open"
    const val AD_PRIORITY_ADMOB = "admob_first"
    const val AD_PRIORITY_FACEBOOK = "facebook_first"
    
    // Test Ad IDs (Replace with your real IDs in production)
    const val ADMOB_BANNER_ID = "@string/admob_banner_id"
    const val ADMOB_INTERSTITIAL_ID = "@string/admob_interstitial_id"
    const val ADMOB_NATIVE_ID = "@string/admob_native_id"
    const val ADMOB_APP_OPEN_ID = "@string/admob_app_open_id"
    const val ADMOB_REWARDED_ID = "@string/admob_rewarded_id"
    
    const val FACEBOOK_BANNER_ID = "YOUR_PLACEMENT_ID"
    const val FACEBOOK_INTERSTITIAL_ID = "YOUR_PLACEMENT_ID"
    const val FACEBOOK_NATIVE_ID = "YOUR_PLACEMENT_ID"
    
    // Intent Extras
    const val EXTRA_CATEGORY = "extra_category"
    const val EXTRA_APP_PACKAGE = "extra_app_package"
}
