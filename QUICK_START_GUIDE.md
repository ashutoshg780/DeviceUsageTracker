# Quick Start Guide - Device Usage Tracker

## ⚡ Fast Track Implementation (Complete in 2 Hours!)

### Phase 1: Setup (15 minutes)

1. **Replace Firebase Config**
   ```bash
   # Replace app/google-services.json with your Firebase project file
   ```

2. **Update Ad IDs in Constants.kt**
   ```kotlin
   // Replace test IDs with your AdMob IDs
   const val ADMOB_BANNER_ID = "ca-app-pub-YOUR_ID/YOUR_BANNER"
   const val ADMOB_INTERSTITIAL_ID = "ca-app-pub-YOUR_ID/YOUR_INTERSTITIAL"
   // etc.
   ```

3. **Sync Gradle**
   ```bash
   ./gradlew clean build
   ```

### Phase 2: Core Activities (45 minutes)

Copy-paste these implementations directly:

#### 1. MainActivity.kt (15 min)
```kotlin
package com.screentime.tracker.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.screentime.tracker.ScreenTimeApp
import com.screentime.tracker.databinding.ActivityMainBinding
import com.screentime.tracker.ui.detail.CategoryDetailActivity
import com.screentime.tracker.ui.settings.SettingsActivity
import com.screentime.tracker.utils.Constants
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()
    private val adsManager = ScreenTimeApp.adsManager
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        loadAds()
        observeData()
        refreshUsageData()
    }
    
    private fun setupUI() {
        binding.btnManageLimits.setOnClickListener {
            navigateWithAd(SettingsActivity::class.java)
        }
    }
    
    private fun loadAds() {
        // Banner
        adsManager.loadBannerAd(binding.adViewBanner)
        
        // Native
        adsManager.loadNativeAd(binding.adViewNative)
        
        // Preload interstitial
        adsManager.loadInterstitialAd()
    }
    
    private fun navigateWithAd(targetClass: Class<*>) {
        adsManager.incrementCounter()
        if (adsManager.shouldShowInterstitial()) {
            adsManager.showInterstitial(this) {
                startActivity(Intent(this, targetClass))
            }
        } else {
            startActivity(Intent(this, targetClass))
        }
    }
    
    private fun observeData() {
        viewModel.categoryData.observe(this) { categories ->
            // Update UI with categories
        }
    }
    
    private fun refreshUsageData() {
        lifecycleScope.launch {
            viewModel.refreshUsageStats()
        }
    }
}
```

#### 2. PermissionActivity.kt (10 min)
```kotlin
package com.screentime.tracker.ui.permission

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.screentime.tracker.databinding.ActivityPermissionBinding
import com.screentime.tracker.ui.main.MainActivity
import com.screentime.tracker.utils.PermissionUtils

class PermissionActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPermissionBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPermissionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        binding.btnGrantPermission.setOnClickListener {
            PermissionUtils.openUsageAccessSettings(this)
        }
    }
    
    override fun onResume() {
        super.onResume()
        if (PermissionUtils.hasUsageStatsPermission(this)) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
```

#### 3. BlockScreenActivity.kt (10 min)
```kotlin
package com.screentime.tracker.ui.block

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.screentime.tracker.databinding.ActivityBlockScreenBinding
import com.screentime.tracker.utils.Constants

class BlockScreenActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityBlockScreenBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBlockScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        val category = intent.getStringExtra(Constants.EXTRA_CATEGORY) ?: "apps"
        binding.tvMessage.text = "You've used all allowed time for $category today."
    }
    
    override fun onBackPressed() {
        // Prevent back button
        moveTaskToBack(true)
    }
}
```

#### 4. SettingsActivity.kt (10 min)
```kotlin
package com.screentime.tracker.ui.settings

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.screentime.tracker.databinding.ActivitySettingsBinding
import kotlinx.coroutines.launch

class SettingsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySettingsBinding
    private val viewModel: SettingsViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        observePolicies()
        
        binding.btnSave.setOnClickListener {
            saveLimits()
        }
    }
    
    private fun observePolicies() {
        viewModel.policies.observe(this) { policies ->
            // Update UI with current limits
        }
    }
    
    private fun saveLimits() {
        lifecycleScope.launch {
            // Save updated limits
            finish()
        }
    }
}
```

### Phase 3: ViewModels (30 minutes)

#### MainViewModel.kt
```kotlin
package com.screentime.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.screentime.tracker.data.entity.AppUsageEntity
import com.screentime.tracker.data.repository.UsageRepository
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = UsageRepository(application)
    
    val categoryData: LiveData<List<AppUsageEntity>> = repository.getTodayUsage()
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    init {
        viewModelScope.launch {
            repository.initializeDefaultPolicies()
        }
    }
    
    suspend fun refreshUsageStats() {
        _isLoading.value = true
        try {
            repository.fetchAndStoreUsageStats()
        } finally {
            _isLoading.value = false
        }
    }
}
```

#### SettingsViewModel.kt
```kotlin
package com.screentime.tracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.screentime.tracker.data.entity.CategoryPolicyEntity
import com.screentime.tracker.data.repository.UsageRepository

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = UsageRepository(application)
    
    val policies: LiveData<List<CategoryPolicyEntity>> = repository.getAllPolicies()
    
    suspend fun updatePolicy(policy: CategoryPolicyEntity) {
        repository.updatePolicy(policy)
    }
}
```

### Phase 4: Simple Layouts (30 minutes)

Create minimal layouts using Material Design components. Each activity needs:
- Root CoordinatorLayout/ConstraintLayout
- Toolbar/AppBar
- Content area (RecyclerView, CardViews, etc.)
- Ad placement containers (AdView, NativeAdView)

Use ViewBinding for all layouts.

### Phase 5: Test & Deploy (15 minutes)

1. **Build APK**
   ```bash
   ./gradlew assembleDebug
   ```

2. **Install on Device**
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

3. **Test Checklist**
   - [ ] Splash ad shows
   - [ ] Permission grant works
   - [ ] Usage tracking works
   - [ ] Ads load properly
   - [ ] Counter-based interstitial works

## 🎯 Minimum Viable Product

To get a working app in 2 hours, implement ONLY:
1. ✅ Splash + Permission + Main activities
2. ✅ Basic category display (hardcoded for now)
3. ✅ Ad integration (all types)
4. ✅ Usage tracking (background)
5. ❌ Skip detailed views initially
6. ❌ Skip advanced settings initially

## 🚀 Next Steps After MVP

1. Add CategoryDetailActivity
2. Add full SettingsActivity with time pickers
3. Add RecyclerView adapters
4. Add background service monitoring
5. Add WorkManager scheduling
6. Polish UI/UX
7. Add animations
8. Test extensively

## 💡 Pro Tips

- Copy-paste code snippets directly
- Use Android Studio's "Sync Now" frequently
- Test on physical device for USAGE_STATS
- Monitor Logcat for ad loading issues
- Use Firebase Remote Config's "Fetch" button to update immediately

Good luck! 🎉
