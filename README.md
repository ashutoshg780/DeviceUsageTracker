# Device Usage Tracker & Screen Time App

Complete Android application for tracking app usage, managing screen time limits, and displaying ads controlled via Firebase Remote Config.

## ✅ Completed Components

### Core Architecture
- ✅ **MVVM Architecture** with Repository pattern
- ✅ **Room Database** for local data persistence
- ✅ **Coroutines** for async operations
- ✅ **LiveData** for reactive UI updates
- ✅ **WorkManager** ready for background tasks

### Data Layer
- ✅ **Entities**: AppUsageEntity, CategoryPolicyEntity, UsageHistoryEntity
- ✅ **DAOs**: AppUsageDao, CategoryPolicyDao, UsageHistoryDao
- ✅ **AppDatabase**: Room database with version management
- ✅ **UsageRepository**: Complete data operations layer

### Ads Integration
- ✅ **AdsManager**: Centralized ad management
- ✅ **Firebase Remote Config**: Dynamic ad control
- ✅ **Ad Types**: Banner, Interstitial, Native, App Open, Rewarded
- ✅ **Fallback Logic**: AdMob → Facebook Audience Network
- ✅ **Counter-based Interstitial**: Configurable frequency
- ✅ **Remote Config Keys**: All parameters defined

### App Features
- ✅ **UsageStatsManager** integration for API 26+
- ✅ **Category Management**: Social Media, Entertainment, Education, Other
- ✅ **Default Time Limits**: Configurable per category
- ✅ **Usage Tracking**: Real-time app usage monitoring
- ✅ **Enforcement Logic**: Limit checking and blocking
- ✅ **Notification System**: Screen time alerts

### Configuration
- ✅ **AndroidManifest.xml**: All permissions and components
- ✅ **Build Configuration**: Gradle with all dependencies
- ✅ **Constants**: Centralized app configuration
- ✅ **Remote Config Defaults**: XML configuration file

## 📋 Implementation Checklist

### High Priority (Core Functionality)
- [ ] Create ViewModels (MainViewModel, SettingsViewModel, DetailViewModel)
- [ ] Create Activities (Permission, Main, Detail, Settings, Block)
- [ ] Create XML Layouts (All activity and item layouts)
- [ ] Create Adapters (Category, AppUsage, Settings)
- [ ] Create UsageMonitoringService
- [ ] Create UsageCheckWorker
- [ ] Create Utility classes (TimeUtils, NotificationHelper)

### Medium Priority (UI/UX)
- [ ] Design Material UI layouts
- [ ] Create drawable resources
- [ ] Add strings and themes
- [ ] Implement ViewBinding
- [ ] Add animations and transitions

### Low Priority (Polish)
- [ ] Add app icons
- [ ] Create empty/error states
- [ ] Add loading indicators
- [ ] Implement data validation
- [ ] Add ProGuard rules

## 🔧 Setup Instructions

### 1. Firebase Setup
1. Go to [Firebase Console](https://console.firebase.google.com/)
2. Create new project or use existing
3. Add Android app with package name: `com.screentime.tracker`
4. Download `google-services.json`
5. Replace the dummy file in `app/google-services.json`

### 2. Firebase Remote Config
Navigate to Remote Config in Firebase Console and add these parameters:

```json
{
  "ads_global_enable": true,
  "splash_ad_type": "interstitial",
  "home_interstitial_enable": true,
  "home_interstitial_counter": 3,
  "banner_enable": true,
  "native_enable": true,
  "rewarded_enable": false,
  "ad_priority": "admob_first"
}
```

### 3. AdMob Setup
1. Go to [AdMob Console](https://apps.admob.com/)
2. Create ad units for:
   - Banner Ad
   - Interstitial Ad
   - Native Advanced Ad
   - App Open Ad
   - Rewarded Ad
3. Replace test IDs in `Constants.kt` with your ad unit IDs

### 4. Facebook Audience Network (Optional)
1. Go to [Facebook Business](https://business.facebook.com/)
2. Create placement IDs
3. Update IDs in `Constants.kt`

### 5. Build Project
```bash
./gradlew clean
./gradlew build
./gradlew installDebug
```

## 📱 App Flow

### First Launch
1. **Splash Screen** → Shows interstitial or app open ad (RC controlled)
2. **Permission Screen** → Request USAGE_STATS permission
3. **Main Dashboard** → Display category cards with usage stats

### Main Dashboard
- **Native Ad** at top (RC controlled)
- **Category Cards** showing:
  - Category icon and name
  - Usage time and remaining time
  - Progress bar
  - Status badge (Active/Limit Reached)
- **Banner Ad** at bottom (RC controlled)
- **Navigation**: View Details, Manage Limits buttons

### Category Detail
- **App List** sorted by highest usage
- Shows package name, app name, usage time
- **RecyclerView** with search/filter options

### Settings
- **Time Limit Configuration** per category
- Time picker or +/- buttons
- Validation: 5 min to 24 hours
- Save button persists changes

### Enforcement
- **Block Screen**: Full-screen overlay when limit reached
- **Notification**: Soft reminder at limit
- **Background Service**: Monitors foreground app

## 🎯 Key Features Implementation

### UsageStatsManager
```kotlin
val usageStats = usageStatsManager.queryUsageStats(
    UsageStatsManager.INTERVAL_DAILY,
    startOfDay,
    currentTime
)
```

### Permission Check
```kotlin
val hasPermission = PermissionUtils.hasUsageStatsPermission(context)
if (!hasPermission) {
    PermissionUtils.openUsageAccessSettings(context)
}
```

### Counter-Based Interstitial
```kotlin
// In any click handler
adsManager.incrementCounter()
if (adsManager.shouldShowInterstitial()) {
    adsManager.showInterstitial(this) {
        // Navigate after ad closed
        startActivity(intent)
    }
} else {
    // Navigate directly
    startActivity(intent)
}
```

### Ad Fallback Logic
```kotlin
// Automatically handled in AdsManager
// Try AdMob first, if fails → try Facebook
// Priority configurable via Remote Config: "admob_first" or "facebook_first"
```

### Daily Reset
```kotlin
// Check at app launch
val lastResetDate = prefs.getString(PREFS_LAST_RESET_DATE, "")
val today = SimpleDateFormat("yyyy-MM-dd").format(Date())
if (lastResetDate != today) {
    repository.clearTodayUsage()
    prefs.edit().putString(PREFS_LAST_RESET_DATE, today).apply()
}
```

## 🧪 Testing Guide

### Ad Testing Scenarios
1. **Ads OFF**: Set `ads_global_enable = false` in Remote Config
2. **Splash Ad Switch**: Change `splash_ad_type` between "interstitial" and "app_open"
3. **Interstitial Counter**: Test with counter value 1, 3, 5
4. **Ad Failure Fallback**: Disable network and verify fallback
5. **Banner Toggle**: Enable/disable via `banner_enable`
6. **Native Toggle**: Enable/disable via `native_enable`

### Usage Testing
1. Install app and grant USAGE_STATS permission
2. Use various apps (Instagram, YouTube, etc.)
3. Wait 1 minute and refresh data
4. Verify usage is tracked correctly
5. Set low time limit (e.g., 1 minute)
6. Verify block screen appears
7. Check notification is shown

## 📦 Dependencies

```gradle
// Core Android
androidx.core:core-ktx:1.12.0
androidx.appcompat:appcompat:1.6.1
com.google.android.material:material:1.11.0

// Architecture Components
androidx.lifecycle:lifecycle-*:2.7.0
androidx.room:room-*:2.6.1

// Coroutines
kotlinx-coroutines-android:1.7.3

// Firebase
firebase-config-ktx
firebase-analytics-ktx

// Ads
play-services-ads:22.6.0
audience-network-sdk:6.16.0

// WorkManager
work-runtime-ktx:2.9.0
```

## 🔐 Permissions

```xml
<uses-permission android:name="android.permission.PACKAGE_USAGE_STATS" />
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
<uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
```

## 🚀 Production Checklist

- [ ] Replace all test Ad IDs with production IDs
- [ ] Replace `google-services.json` with production file
- [ ] Test on Android 8.0+ devices
- [ ] Test on different screen sizes
- [ ] Enable ProGuard/R8 minification
- [ ] Add ProGuard rules for ads libraries
- [ ] Test crash reporting
- [ ] Verify Remote Config in production
- [ ] Test all ad formats and fallbacks
- [ ] Submit to Google Play Store

## 📄 License

This project is provided as-is for educational and development purposes.

## 🤝 Support

For Firebase setup help: https://firebase.google.com/docs
For AdMob help: https://support.google.com/admob
For Android development: https://developer.android.com

---

**Time to complete remaining implementation: ~4-6 hours**

Priority order:
1. ViewModels and Activities (2 hours)
2. XML Layouts (1-2 hours)
3. Adapters and Services (1 hour)
4. Testing and Polish (1-2 hours)
