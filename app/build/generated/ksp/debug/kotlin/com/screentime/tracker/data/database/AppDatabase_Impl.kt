package com.screentime.tracker.`data`.database

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.screentime.tracker.`data`.dao.AppUsageDao
import com.screentime.tracker.`data`.dao.AppUsageDao_Impl
import com.screentime.tracker.`data`.dao.CategoryPolicyDao
import com.screentime.tracker.`data`.dao.CategoryPolicyDao_Impl
import com.screentime.tracker.`data`.dao.UsageHistoryDao
import com.screentime.tracker.`data`.dao.UsageHistoryDao_Impl
import javax.`annotation`.processing.Generated
import kotlin.Lazy
import kotlin.String
import kotlin.Suppress
import kotlin.collections.List
import kotlin.collections.Map
import kotlin.collections.MutableList
import kotlin.collections.MutableMap
import kotlin.collections.MutableSet
import kotlin.collections.Set
import kotlin.collections.mutableListOf
import kotlin.collections.mutableMapOf
import kotlin.collections.mutableSetOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppDatabase_Impl : AppDatabase() {
  private val _appUsageDao: Lazy<AppUsageDao> = lazy {
    AppUsageDao_Impl(this)
  }

  private val _categoryPolicyDao: Lazy<CategoryPolicyDao> = lazy {
    CategoryPolicyDao_Impl(this)
  }

  private val _usageHistoryDao: Lazy<UsageHistoryDao> = lazy {
    UsageHistoryDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1, "7612b0784b45d16bb0dfee283e4ae16f", "a130e06e3414772d8035eac64e73f89d") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `app_usage` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `packageName` TEXT NOT NULL, `appName` TEXT NOT NULL, `category` TEXT NOT NULL, `usageTimeMinutes` INTEGER NOT NULL, `date` TEXT NOT NULL, `lastUpdated` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `category_policy` (`category` TEXT NOT NULL, `dailyLimitMinutes` INTEGER NOT NULL, `isEnabled` INTEGER NOT NULL, `lastModified` INTEGER NOT NULL, PRIMARY KEY(`category`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `usage_history` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `packageName` TEXT NOT NULL, `category` TEXT NOT NULL, `usageMinutes` INTEGER NOT NULL, `date` TEXT NOT NULL, `timestamp` INTEGER NOT NULL)")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '7612b0784b45d16bb0dfee283e4ae16f')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `app_usage`")
        connection.execSQL("DROP TABLE IF EXISTS `category_policy`")
        connection.execSQL("DROP TABLE IF EXISTS `usage_history`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection): RoomOpenDelegate.ValidationResult {
        val _columnsAppUsage: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsAppUsage.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppUsage.put("packageName", TableInfo.Column("packageName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppUsage.put("appName", TableInfo.Column("appName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppUsage.put("category", TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppUsage.put("usageTimeMinutes", TableInfo.Column("usageTimeMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppUsage.put("date", TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsAppUsage.put("lastUpdated", TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysAppUsage: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesAppUsage: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoAppUsage: TableInfo = TableInfo("app_usage", _columnsAppUsage, _foreignKeysAppUsage, _indicesAppUsage)
        val _existingAppUsage: TableInfo = read(connection, "app_usage")
        if (!_infoAppUsage.equals(_existingAppUsage)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |app_usage(com.screentime.tracker.data.entity.AppUsageEntity).
              | Expected:
              |""".trimMargin() + _infoAppUsage + """
              |
              | Found:
              |""".trimMargin() + _existingAppUsage)
        }
        val _columnsCategoryPolicy: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsCategoryPolicy.put("category", TableInfo.Column("category", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCategoryPolicy.put("dailyLimitMinutes", TableInfo.Column("dailyLimitMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCategoryPolicy.put("isEnabled", TableInfo.Column("isEnabled", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCategoryPolicy.put("lastModified", TableInfo.Column("lastModified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysCategoryPolicy: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesCategoryPolicy: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoCategoryPolicy: TableInfo = TableInfo("category_policy", _columnsCategoryPolicy, _foreignKeysCategoryPolicy, _indicesCategoryPolicy)
        val _existingCategoryPolicy: TableInfo = read(connection, "category_policy")
        if (!_infoCategoryPolicy.equals(_existingCategoryPolicy)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |category_policy(com.screentime.tracker.data.entity.CategoryPolicyEntity).
              | Expected:
              |""".trimMargin() + _infoCategoryPolicy + """
              |
              | Found:
              |""".trimMargin() + _existingCategoryPolicy)
        }
        val _columnsUsageHistory: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsUsageHistory.put("id", TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsageHistory.put("packageName", TableInfo.Column("packageName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsageHistory.put("category", TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsageHistory.put("usageMinutes", TableInfo.Column("usageMinutes", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsageHistory.put("date", TableInfo.Column("date", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        _columnsUsageHistory.put("timestamp", TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysUsageHistory: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesUsageHistory: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoUsageHistory: TableInfo = TableInfo("usage_history", _columnsUsageHistory, _foreignKeysUsageHistory, _indicesUsageHistory)
        val _existingUsageHistory: TableInfo = read(connection, "usage_history")
        if (!_infoUsageHistory.equals(_existingUsageHistory)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |usage_history(com.screentime.tracker.data.entity.UsageHistoryEntity).
              | Expected:
              |""".trimMargin() + _infoUsageHistory + """
              |
              | Found:
              |""".trimMargin() + _existingUsageHistory)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "app_usage", "category_policy", "usage_history")
  }

  public override fun clearAllTables() {
    super.performClear(false, "app_usage", "category_policy", "usage_history")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(AppUsageDao::class, AppUsageDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(CategoryPolicyDao::class, CategoryPolicyDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(UsageHistoryDao::class, UsageHistoryDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>): List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun appUsageDao(): AppUsageDao = _appUsageDao.value

  public override fun categoryPolicyDao(): CategoryPolicyDao = _categoryPolicyDao.value

  public override fun usageHistoryDao(): UsageHistoryDao = _usageHistoryDao.value
}
