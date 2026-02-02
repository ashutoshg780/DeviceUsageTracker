package com.screentime.tracker.ui.main

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.screentime.tracker.data.entity.AppUsageEntity
import com.screentime.tracker.data.entity.CategoryPolicyEntity
import com.screentime.tracker.data.repository.UsageRepository
import com.screentime.tracker.utils.Constants
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = UsageRepository(application)
    
    val allPolicies: LiveData<List<CategoryPolicyEntity>> = repository.getAllPolicies()
    val todayUsage: LiveData<List<AppUsageEntity>> = repository.getTodayUsage()
    
    private val _categoryUsageMap = MutableLiveData<Map<String, CategoryUsageInfo>>()
    val categoryUsageMap: LiveData<Map<String, CategoryUsageInfo>> = _categoryUsageMap
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    init {
        initializeApp()
    }
    
    private fun initializeApp() {
        viewModelScope.launch {
            _isLoading.value = true
            
            // Initialize default policies
            repository.initializeDefaultPolicies()
            
            // Fetch and store usage stats
            repository.fetchAndStoreUsageStats()
            
            // Calculate category usage
            calculateCategoryUsage()
            
            _isLoading.value = false
        }
    }
    
    fun refreshUsageData() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.fetchAndStoreUsageStats()
            calculateCategoryUsage()
            _isLoading.value = false
        }
    }
    
    private suspend fun calculateCategoryUsage() {
        val categories = listOf(
            Constants.CATEGORY_SOCIAL_MEDIA,
            Constants.CATEGORY_ENTERTAINMENT,
            Constants.CATEGORY_EDUCATION,
            Constants.CATEGORY_OTHER
        )
        
        val usageMap = mutableMapOf<String, CategoryUsageInfo>()
        
        categories.forEach { category ->
            val policy = repository.getPolicyByCategory(category)
            val totalUsage = repository.getTotalUsageByCategory(category)
            val remaining = repository.getRemainingTime(category)
            val isLimitExceeded = repository.checkLimitExceeded(category)
            
            usageMap[category] = CategoryUsageInfo(
                category = category,
                usedMinutes = totalUsage,
                limitMinutes = policy?.dailyLimitMinutes?.toLong() ?: 0L,
                remainingMinutes = remaining,
                isLimitExceeded = isLimitExceeded,
                isEnabled = policy?.isEnabled ?: false
            )
        }
        
        _categoryUsageMap.postValue(usageMap)
    }
    
    fun checkAndEnforceLimit(category: String, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            val isExceeded = repository.checkLimitExceeded(category)
            callback(isExceeded)
        }
    }
}

data class CategoryUsageInfo(
    val category: String,
    val usedMinutes: Long,
    val limitMinutes: Long,
    val remainingMinutes: Long,
    val isLimitExceeded: Boolean,
    val isEnabled: Boolean
)
