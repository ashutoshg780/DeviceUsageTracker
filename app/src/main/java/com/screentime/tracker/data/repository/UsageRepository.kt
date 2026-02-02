package com.screentime.tracker.data.repository

import android.app.usage.UsageStats
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.pm.PackageManager
import androidx.lifecycle.LiveData
import com.screentime.tracker.ScreenTimeApp
import com.screentime.tracker.data.entity.AppUsageEntity
import com.screentime.tracker.data.entity.CategoryPolicyEntity
import com.screentime.tracker.utils.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.*

class UsageRepository(private val context: Context) {
    
    private val appUsageDao = ScreenTimeApp.database.appUsageDao()
    private val categoryPolicyDao = ScreenTimeApp.database.categoryPolicyDao()
//    private val usageStatsManager = context.getSystemService(Context.USAGE_STATS_MANAGER_SERVICE) as UsageStatsManager
    // Line 21 - Replace with:
    private val usageStatsManager = context.getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
    private val packageManager = context.packageManager
    
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    
    // ============ Usage Stats ============
    
    suspend fun fetchAndStoreUsageStats() = withContext(Dispatchers.IO) {
        val today = dateFormat.format(Date())
        val calendar = Calendar.getInstance()
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        
        val startTime = calendar.timeInMillis
        val endTime = System.currentTimeMillis()
        
        val usageStatsList = usageStatsManager.queryUsageStats(
            UsageStatsManager.INTERVAL_DAILY,
            startTime,
            endTime
        )
        
        val usageEntities = usageStatsList
            ?.filter { it.totalTimeInForeground > 0 }
            ?.mapNotNull { stats ->
                createUsageEntity(stats, today)
            } ?: emptyList()
        
        if (usageEntities.isNotEmpty()) {
            appUsageDao.insertAll(usageEntities)
        }
    }
    
    private fun createUsageEntity(stats: UsageStats, date: String): AppUsageEntity? {
        return try {
            val appInfo = packageManager.getApplicationInfo(stats.packageName, 0)
            val appName = packageManager.getApplicationLabel(appInfo).toString()
            val category = getCategoryForPackage(stats.packageName)
            val usageMinutes = (stats.totalTimeInForeground / (1000 * 60))
            
            AppUsageEntity(
                packageName = stats.packageName,
                appName = appName,
                category = category,
                usageTimeMinutes = usageMinutes,
                date = date
            )
        } catch (e: PackageManager.NameNotFoundException) {
            null
        }
    }
    
    private fun getCategoryForPackage(packageName: String): String {
        return when {
            Constants.SOCIAL_MEDIA_PACKAGES.contains(packageName) -> Constants.CATEGORY_SOCIAL_MEDIA
            Constants.ENTERTAINMENT_PACKAGES.contains(packageName) -> Constants.CATEGORY_ENTERTAINMENT
            Constants.EDUCATION_PACKAGES.contains(packageName) -> Constants.CATEGORY_EDUCATION
            else -> Constants.CATEGORY_OTHER
        }
    }
    
    // ============ App Usage ============
    
    fun getTodayUsage(): LiveData<List<AppUsageEntity>> {
        val today = dateFormat.format(Date())
        return appUsageDao.getUsageByDate(today)
    }
    
    fun getUsageByCategory(category: String): LiveData<List<AppUsageEntity>> {
        val today = dateFormat.format(Date())
        return appUsageDao.getUsageByCategory(category, today)
    }
    
    suspend fun getTotalUsageByCategory(category: String): Long {
        val today = dateFormat.format(Date())
        return appUsageDao.getTotalUsageByCategory(category, today) ?: 0L
    }
    
    suspend fun clearTodayUsage() = withContext(Dispatchers.IO) {
        val today = dateFormat.format(Date())
        appUsageDao.clearDailyUsage(today)
    }
    
    // ============ Category Policies ============
    
    suspend fun initializeDefaultPolicies() = withContext(Dispatchers.IO) {
        val existingPolicies = categoryPolicyDao.getAllPoliciesSync()
        if (existingPolicies.isEmpty()) {
            val defaultPolicies = listOf(
                CategoryPolicyEntity(
                    category = Constants.CATEGORY_SOCIAL_MEDIA,
                    dailyLimitMinutes = Constants.DEFAULT_SOCIAL_MEDIA_LIMIT
                ),
                CategoryPolicyEntity(
                    category = Constants.CATEGORY_ENTERTAINMENT,
                    dailyLimitMinutes = Constants.DEFAULT_ENTERTAINMENT_LIMIT
                ),
                CategoryPolicyEntity(
                    category = Constants.CATEGORY_EDUCATION,
                    dailyLimitMinutes = Constants.DEFAULT_EDUCATION_LIMIT
                ),
                CategoryPolicyEntity(
                    category = Constants.CATEGORY_OTHER,
                    dailyLimitMinutes = Constants.DEFAULT_OTHER_LIMIT
                )
            )
            categoryPolicyDao.insertAll(defaultPolicies)
        }
    }
    
    fun getAllPolicies(): LiveData<List<CategoryPolicyEntity>> {
        return categoryPolicyDao.getAllPolicies()
    }
    
    suspend fun updatePolicy(policy: CategoryPolicyEntity) = withContext(Dispatchers.IO) {
        categoryPolicyDao.updatePolicy(policy)
    }
    
    suspend fun getPolicyByCategory(category: String): CategoryPolicyEntity? {
        return categoryPolicyDao.getPolicyByCategory(category)
    }
    
    // ============ Enforcement Check ============
    
    suspend fun checkLimitExceeded(category: String): Boolean = withContext(Dispatchers.IO) {
        val policy = categoryPolicyDao.getPolicyByCategory(category) ?: return@withContext false
        if (!policy.isEnabled) return@withContext false
        
        val today = dateFormat.format(Date())
        val totalUsage = appUsageDao.getTotalUsageByCategory(category, today) ?: 0L
        
        totalUsage >= policy.dailyLimitMinutes
    }
    
    suspend fun getRemainingTime(category: String): Long = withContext(Dispatchers.IO) {
        val policy = categoryPolicyDao.getPolicyByCategory(category) ?: return@withContext 0L
        val today = dateFormat.format(Date())
        val totalUsage = appUsageDao.getTotalUsageByCategory(category, today) ?: 0L
        
        val remaining = policy.dailyLimitMinutes - totalUsage
        if (remaining > 0) remaining else 0L
    }
    
    // ============ Cleanup ============
    
    suspend fun cleanOldData() = withContext(Dispatchers.IO) {
        val calendar = Calendar.getInstance()
        calendar.add(Calendar.DAY_OF_YEAR, -7) // Keep last 7 days
        val cutoffDate = dateFormat.format(calendar.time)
        appUsageDao.deleteOldData(cutoffDate)
    }
}
