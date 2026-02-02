package com.screentime.tracker.ui.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.screentime.tracker.data.entity.CategoryPolicyEntity
import com.screentime.tracker.data.repository.UsageRepository
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository = UsageRepository(application)
    
    val allPolicies: LiveData<List<CategoryPolicyEntity>> = repository.getAllPolicies()
    
    private val _saveSuccess = MutableLiveData<Boolean>()
    val saveSuccess: LiveData<Boolean> = _saveSuccess
    
    fun updatePolicy(category: String, limitMinutes: Int, isEnabled: Boolean) {
        viewModelScope.launch {
            val policy = CategoryPolicyEntity(
                category = category,
                dailyLimitMinutes = limitMinutes,
                isEnabled = isEnabled
            )
            repository.updatePolicy(policy)
            _saveSuccess.value = true
        }
    }

    fun saveAllPolicies(policies: List<CategoryPolicyEntity>) {
        viewModelScope.launch {

            // ✅ Make a safe copy to avoid ConcurrentModificationException
            val safeList = policies.toList()

            for (policy in safeList) {
                repository.updatePolicy(policy)
            }

            _saveSuccess.value = true
        }
    }

    fun resetToDefaults() {
        viewModelScope.launch {
            repository.initializeDefaultPolicies()
            _saveSuccess.value = true
        }
    }
}
