package com.screentime.tracker.`data`.dao

import androidx.lifecycle.LiveData
import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.screentime.tracker.`data`.entity.AppUsageEntity
import javax.`annotation`.processing.Generated
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class AppUsageDao_Impl(
  __db: RoomDatabase,
) : AppUsageDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfAppUsageEntity: EntityInsertAdapter<AppUsageEntity>

  private val __updateAdapterOfAppUsageEntity: EntityDeleteOrUpdateAdapter<AppUsageEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfAppUsageEntity = object : EntityInsertAdapter<AppUsageEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `app_usage` (`id`,`packageName`,`appName`,`category`,`usageTimeMinutes`,`date`,`lastUpdated`) VALUES (nullif(?, 0),?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: AppUsageEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.packageName)
        statement.bindText(3, entity.appName)
        statement.bindText(4, entity.category)
        statement.bindLong(5, entity.usageTimeMinutes)
        statement.bindText(6, entity.date)
        statement.bindLong(7, entity.lastUpdated)
      }
    }
    this.__updateAdapterOfAppUsageEntity = object : EntityDeleteOrUpdateAdapter<AppUsageEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `app_usage` SET `id` = ?,`packageName` = ?,`appName` = ?,`category` = ?,`usageTimeMinutes` = ?,`date` = ?,`lastUpdated` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: AppUsageEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.packageName)
        statement.bindText(3, entity.appName)
        statement.bindText(4, entity.category)
        statement.bindLong(5, entity.usageTimeMinutes)
        statement.bindText(6, entity.date)
        statement.bindLong(7, entity.lastUpdated)
        statement.bindLong(8, entity.id)
      }
    }
  }

  public override suspend fun insertUsage(usage: AppUsageEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfAppUsageEntity.insert(_connection, usage)
  }

  public override suspend fun insertAll(usageList: List<AppUsageEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfAppUsageEntity.insert(_connection, usageList)
  }

  public override suspend fun updateUsage(usage: AppUsageEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfAppUsageEntity.handle(_connection, usage)
  }

  public override fun getUsageByDate(date: String): LiveData<List<AppUsageEntity>> {
    val _sql: String = "SELECT * FROM app_usage WHERE date = ?"
    return __db.invalidationTracker.createLiveData(arrayOf("app_usage"), false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPackageName: Int = getColumnIndexOrThrow(_stmt, "packageName")
        val _columnIndexOfAppName: Int = getColumnIndexOrThrow(_stmt, "appName")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfUsageTimeMinutes: Int = getColumnIndexOrThrow(_stmt, "usageTimeMinutes")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfLastUpdated: Int = getColumnIndexOrThrow(_stmt, "lastUpdated")
        val _result: MutableList<AppUsageEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: AppUsageEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpPackageName: String
          _tmpPackageName = _stmt.getText(_columnIndexOfPackageName)
          val _tmpAppName: String
          _tmpAppName = _stmt.getText(_columnIndexOfAppName)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpUsageTimeMinutes: Long
          _tmpUsageTimeMinutes = _stmt.getLong(_columnIndexOfUsageTimeMinutes)
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpLastUpdated: Long
          _tmpLastUpdated = _stmt.getLong(_columnIndexOfLastUpdated)
          _item = AppUsageEntity(_tmpId,_tmpPackageName,_tmpAppName,_tmpCategory,_tmpUsageTimeMinutes,_tmpDate,_tmpLastUpdated)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getUsageByDateSync(date: String): List<AppUsageEntity> {
    val _sql: String = "SELECT * FROM app_usage WHERE date = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPackageName: Int = getColumnIndexOrThrow(_stmt, "packageName")
        val _columnIndexOfAppName: Int = getColumnIndexOrThrow(_stmt, "appName")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfUsageTimeMinutes: Int = getColumnIndexOrThrow(_stmt, "usageTimeMinutes")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfLastUpdated: Int = getColumnIndexOrThrow(_stmt, "lastUpdated")
        val _result: MutableList<AppUsageEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: AppUsageEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpPackageName: String
          _tmpPackageName = _stmt.getText(_columnIndexOfPackageName)
          val _tmpAppName: String
          _tmpAppName = _stmt.getText(_columnIndexOfAppName)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpUsageTimeMinutes: Long
          _tmpUsageTimeMinutes = _stmt.getLong(_columnIndexOfUsageTimeMinutes)
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpLastUpdated: Long
          _tmpLastUpdated = _stmt.getLong(_columnIndexOfLastUpdated)
          _item = AppUsageEntity(_tmpId,_tmpPackageName,_tmpAppName,_tmpCategory,_tmpUsageTimeMinutes,_tmpDate,_tmpLastUpdated)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getUsageByCategory(category: String, date: String): LiveData<List<AppUsageEntity>> {
    val _sql: String = "SELECT * FROM app_usage WHERE category = ? AND date = ? ORDER BY usageTimeMinutes DESC"
    return __db.invalidationTracker.createLiveData(arrayOf("app_usage"), false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, category)
        _argIndex = 2
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPackageName: Int = getColumnIndexOrThrow(_stmt, "packageName")
        val _columnIndexOfAppName: Int = getColumnIndexOrThrow(_stmt, "appName")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfUsageTimeMinutes: Int = getColumnIndexOrThrow(_stmt, "usageTimeMinutes")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfLastUpdated: Int = getColumnIndexOrThrow(_stmt, "lastUpdated")
        val _result: MutableList<AppUsageEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: AppUsageEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpPackageName: String
          _tmpPackageName = _stmt.getText(_columnIndexOfPackageName)
          val _tmpAppName: String
          _tmpAppName = _stmt.getText(_columnIndexOfAppName)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpUsageTimeMinutes: Long
          _tmpUsageTimeMinutes = _stmt.getLong(_columnIndexOfUsageTimeMinutes)
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpLastUpdated: Long
          _tmpLastUpdated = _stmt.getLong(_columnIndexOfLastUpdated)
          _item = AppUsageEntity(_tmpId,_tmpPackageName,_tmpAppName,_tmpCategory,_tmpUsageTimeMinutes,_tmpDate,_tmpLastUpdated)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getTotalUsageByCategory(category: String, date: String): Long? {
    val _sql: String = "SELECT SUM(usageTimeMinutes) FROM app_usage WHERE category = ? AND date = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, category)
        _argIndex = 2
        _stmt.bindText(_argIndex, date)
        val _result: Long?
        if (_stmt.step()) {
          val _tmp: Long?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(0)
          }
          _result = _tmp
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteOldData(date: String) {
    val _sql: String = "DELETE FROM app_usage WHERE date < ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun clearDailyUsage(date: String) {
    val _sql: String = "DELETE FROM app_usage WHERE date = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        _stmt.step()
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
