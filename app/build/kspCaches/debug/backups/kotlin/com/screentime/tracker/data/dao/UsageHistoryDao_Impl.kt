package com.screentime.tracker.`data`.dao

import androidx.lifecycle.LiveData
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.screentime.tracker.`data`.entity.UsageHistoryEntity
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
public class UsageHistoryDao_Impl(
  __db: RoomDatabase,
) : UsageHistoryDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfUsageHistoryEntity: EntityInsertAdapter<UsageHistoryEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfUsageHistoryEntity = object : EntityInsertAdapter<UsageHistoryEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `usage_history` (`id`,`packageName`,`category`,`usageMinutes`,`date`,`timestamp`) VALUES (nullif(?, 0),?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: UsageHistoryEntity) {
        statement.bindLong(1, entity.id)
        statement.bindText(2, entity.packageName)
        statement.bindText(3, entity.category)
        statement.bindLong(4, entity.usageMinutes)
        statement.bindText(5, entity.date)
        statement.bindLong(6, entity.timestamp)
      }
    }
  }

  public override suspend fun insertHistory(history: UsageHistoryEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfUsageHistoryEntity.insert(_connection, history)
  }

  public override fun getHistoryByDate(date: String): LiveData<List<UsageHistoryEntity>> {
    val _sql: String = "SELECT * FROM usage_history WHERE date = ? ORDER BY usageMinutes DESC"
    return __db.invalidationTracker.createLiveData(arrayOf("usage_history"), false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, date)
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfPackageName: Int = getColumnIndexOrThrow(_stmt, "packageName")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfUsageMinutes: Int = getColumnIndexOrThrow(_stmt, "usageMinutes")
        val _columnIndexOfDate: Int = getColumnIndexOrThrow(_stmt, "date")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _result: MutableList<UsageHistoryEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: UsageHistoryEntity
          val _tmpId: Long
          _tmpId = _stmt.getLong(_columnIndexOfId)
          val _tmpPackageName: String
          _tmpPackageName = _stmt.getText(_columnIndexOfPackageName)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpUsageMinutes: Long
          _tmpUsageMinutes = _stmt.getLong(_columnIndexOfUsageMinutes)
          val _tmpDate: String
          _tmpDate = _stmt.getText(_columnIndexOfDate)
          val _tmpTimestamp: Long
          _tmpTimestamp = _stmt.getLong(_columnIndexOfTimestamp)
          _item = UsageHistoryEntity(_tmpId,_tmpPackageName,_tmpCategory,_tmpUsageMinutes,_tmpDate,_tmpTimestamp)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteOldHistory(date: String) {
    val _sql: String = "DELETE FROM usage_history WHERE date < ?"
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
