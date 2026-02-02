package com.screentime.tracker.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.screentime.tracker.data.dao.AppUsageDao
import com.screentime.tracker.data.dao.CategoryPolicyDao
import com.screentime.tracker.data.dao.UsageHistoryDao
import com.screentime.tracker.data.entity.AppUsageEntity
import com.screentime.tracker.data.entity.CategoryPolicyEntity
import com.screentime.tracker.data.entity.UsageHistoryEntity

@Database(
    entities = [
        AppUsageEntity::class,
        CategoryPolicyEntity::class,
        UsageHistoryEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun appUsageDao(): AppUsageDao
    abstract fun categoryPolicyDao(): CategoryPolicyDao
    abstract fun usageHistoryDao(): UsageHistoryDao
    
    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "screen_time_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
