package com.screentime.tracker.ui.detail

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.screentime.tracker.data.entity.AppUsageEntity
import com.screentime.tracker.data.repository.UsageRepository
import kotlinx.coroutines.launch

class CategoryDetailViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = UsageRepository(application)
    
    private val _appsForCategory = MutableLiveData<List<AppUsageEntity>>()
    val appsForCategory: LiveData<List<AppUsageEntity>> = _appsForCategory
    
    private val _categoryInfo = MutableLiveData<CategoryInfo>()
    val categoryInfo: LiveData<CategoryInfo> = _categoryInfo
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    fun loadCategoryData(category: String) {
        viewModelScope.launch {
            _isLoading.value = true
            
            // Get apps for category
            repository.getUsageByCategory(category).observeForever { apps ->
                _appsForCategory.value = apps
            }
            
            // Get category info
            val policy = repository.getPolicyByCategory(category)
            val totalUsage = repository.getTotalUsageByCategory(category)
            val remaining = repository.getRemainingTime(category)
            
            _categoryInfo.value = CategoryInfo(
                category = category,
                totalUsage = totalUsage,
                dailyLimit = policy?.dailyLimitMinutes?.toLong() ?: 0L,
                remainingTime = remaining,
                isEnabled = policy?.isEnabled ?: false
            )
            
            _isLoading.value = false
        }
    }
}

data class CategoryInfo(
    val category: String,
    val totalUsage: Long,
    val dailyLimit: Long,
    val remainingTime: Long,
    val isEnabled: Boolean
)
