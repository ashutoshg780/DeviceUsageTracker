package com.screentime.tracker.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_usage")
data class AppUsageEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val packageName: String,
    val appName: String,
    val category: String,
    val usageTimeMinutes: Long,
    val date: String, // Format: yyyy-MM-dd
    val lastUpdated: Long = System.currentTimeMillis()
)

@Entity(tableName = "category_policy")
data class CategoryPolicyEntity(
    @PrimaryKey
    val category: String,
    val dailyLimitMinutes: Int,
    val isEnabled: Boolean = true,
    val lastModified: Long = System.currentTimeMillis()
)

@Entity(tableName = "usage_history")
data class UsageHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val packageName: String,
    val category: String,
    val usageMinutes: Long,
    val date: String,
    val timestamp: Long = System.currentTimeMillis()
)
