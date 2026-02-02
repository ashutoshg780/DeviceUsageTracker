package com.screentime.tracker.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.screentime.tracker.data.entity.AppUsageEntity
import com.screentime.tracker.data.entity.CategoryPolicyEntity
import com.screentime.tracker.data.entity.UsageHistoryEntity

@Dao
interface AppUsageDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsage(usage: AppUsageEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(usageList: List<AppUsageEntity>)
    
    @Query("SELECT * FROM app_usage WHERE date = :date")
    fun getUsageByDate(date: String): LiveData<List<AppUsageEntity>>
    
    @Query("SELECT * FROM app_usage WHERE date = :date")
    suspend fun getUsageByDateSync(date: String): List<AppUsageEntity>
    
    @Query("SELECT * FROM app_usage WHERE category = :category AND date = :date ORDER BY usageTimeMinutes DESC")
    fun getUsageByCategory(category: String, date: String): LiveData<List<AppUsageEntity>>
    
    @Query("SELECT SUM(usageTimeMinutes) FROM app_usage WHERE category = :category AND date = :date")
    suspend fun getTotalUsageByCategory(category: String, date: String): Long?
    
    @Query("DELETE FROM app_usage WHERE date < :date")
    suspend fun deleteOldData(date: String)
    
    @Query("DELETE FROM app_usage WHERE date = :date")
    suspend fun clearDailyUsage(date: String)
    
    @Update
    suspend fun updateUsage(usage: AppUsageEntity)
}

@Dao
interface CategoryPolicyDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPolicy(policy: CategoryPolicyEntity)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(policies: List<CategoryPolicyEntity>)
    
    @Query("SELECT * FROM category_policy")
    fun getAllPolicies(): LiveData<List<CategoryPolicyEntity>>
    
    @Query("SELECT * FROM category_policy")
    suspend fun getAllPoliciesSync(): List<CategoryPolicyEntity>
    
    @Query("SELECT * FROM category_policy WHERE category = :category")
    suspend fun getPolicyByCategory(category: String): CategoryPolicyEntity?
    
    @Update
    suspend fun updatePolicy(policy: CategoryPolicyEntity)
    
    @Delete
    suspend fun deletePolicy(policy: CategoryPolicyEntity)
}

@Dao
interface UsageHistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: UsageHistoryEntity)
    
    @Query("SELECT * FROM usage_history WHERE date = :date ORDER BY usageMinutes DESC")
    fun getHistoryByDate(date: String): LiveData<List<UsageHistoryEntity>>
    
    @Query("DELETE FROM usage_history WHERE date < :date")
    suspend fun deleteOldHistory(date: String)
}
