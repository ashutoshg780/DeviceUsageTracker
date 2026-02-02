package com.screentime.tracker.`data`.dao

import androidx.lifecycle.LiveData
import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.screentime.tracker.`data`.entity.CategoryPolicyEntity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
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
public class CategoryPolicyDao_Impl(
  __db: RoomDatabase,
) : CategoryPolicyDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfCategoryPolicyEntity: EntityInsertAdapter<CategoryPolicyEntity>

  private val __deleteAdapterOfCategoryPolicyEntity:
      EntityDeleteOrUpdateAdapter<CategoryPolicyEntity>

  private val __updateAdapterOfCategoryPolicyEntity:
      EntityDeleteOrUpdateAdapter<CategoryPolicyEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfCategoryPolicyEntity = object : EntityInsertAdapter<CategoryPolicyEntity>() {
      protected override fun createQuery(): String = "INSERT OR REPLACE INTO `category_policy` (`category`,`dailyLimitMinutes`,`isEnabled`,`lastModified`) VALUES (?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: CategoryPolicyEntity) {
        statement.bindText(1, entity.category)
        statement.bindLong(2, entity.dailyLimitMinutes.toLong())
        val _tmp: Int = if (entity.isEnabled) 1 else 0
        statement.bindLong(3, _tmp.toLong())
        statement.bindLong(4, entity.lastModified)
      }
    }
    this.__deleteAdapterOfCategoryPolicyEntity = object : EntityDeleteOrUpdateAdapter<CategoryPolicyEntity>() {
      protected override fun createQuery(): String = "DELETE FROM `category_policy` WHERE `category` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: CategoryPolicyEntity) {
        statement.bindText(1, entity.category)
      }
    }
    this.__updateAdapterOfCategoryPolicyEntity = object : EntityDeleteOrUpdateAdapter<CategoryPolicyEntity>() {
      protected override fun createQuery(): String = "UPDATE OR ABORT `category_policy` SET `category` = ?,`dailyLimitMinutes` = ?,`isEnabled` = ?,`lastModified` = ? WHERE `category` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: CategoryPolicyEntity) {
        statement.bindText(1, entity.category)
        statement.bindLong(2, entity.dailyLimitMinutes.toLong())
        val _tmp: Int = if (entity.isEnabled) 1 else 0
        statement.bindLong(3, _tmp.toLong())
        statement.bindLong(4, entity.lastModified)
        statement.bindText(5, entity.category)
      }
    }
  }

  public override suspend fun insertPolicy(policy: CategoryPolicyEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfCategoryPolicyEntity.insert(_connection, policy)
  }

  public override suspend fun insertAll(policies: List<CategoryPolicyEntity>): Unit = performSuspending(__db, false, true) { _connection ->
    __insertAdapterOfCategoryPolicyEntity.insert(_connection, policies)
  }

  public override suspend fun deletePolicy(policy: CategoryPolicyEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __deleteAdapterOfCategoryPolicyEntity.handle(_connection, policy)
  }

  public override suspend fun updatePolicy(policy: CategoryPolicyEntity): Unit = performSuspending(__db, false, true) { _connection ->
    __updateAdapterOfCategoryPolicyEntity.handle(_connection, policy)
  }

  public override fun getAllPolicies(): LiveData<List<CategoryPolicyEntity>> {
    val _sql: String = "SELECT * FROM category_policy"
    return __db.invalidationTracker.createLiveData(arrayOf("category_policy"), false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfDailyLimitMinutes: Int = getColumnIndexOrThrow(_stmt, "dailyLimitMinutes")
        val _columnIndexOfIsEnabled: Int = getColumnIndexOrThrow(_stmt, "isEnabled")
        val _columnIndexOfLastModified: Int = getColumnIndexOrThrow(_stmt, "lastModified")
        val _result: MutableList<CategoryPolicyEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CategoryPolicyEntity
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpDailyLimitMinutes: Int
          _tmpDailyLimitMinutes = _stmt.getLong(_columnIndexOfDailyLimitMinutes).toInt()
          val _tmpIsEnabled: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsEnabled).toInt()
          _tmpIsEnabled = _tmp != 0
          val _tmpLastModified: Long
          _tmpLastModified = _stmt.getLong(_columnIndexOfLastModified)
          _item = CategoryPolicyEntity(_tmpCategory,_tmpDailyLimitMinutes,_tmpIsEnabled,_tmpLastModified)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getAllPoliciesSync(): List<CategoryPolicyEntity> {
    val _sql: String = "SELECT * FROM category_policy"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfDailyLimitMinutes: Int = getColumnIndexOrThrow(_stmt, "dailyLimitMinutes")
        val _columnIndexOfIsEnabled: Int = getColumnIndexOrThrow(_stmt, "isEnabled")
        val _columnIndexOfLastModified: Int = getColumnIndexOrThrow(_stmt, "lastModified")
        val _result: MutableList<CategoryPolicyEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CategoryPolicyEntity
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpDailyLimitMinutes: Int
          _tmpDailyLimitMinutes = _stmt.getLong(_columnIndexOfDailyLimitMinutes).toInt()
          val _tmpIsEnabled: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsEnabled).toInt()
          _tmpIsEnabled = _tmp != 0
          val _tmpLastModified: Long
          _tmpLastModified = _stmt.getLong(_columnIndexOfLastModified)
          _item = CategoryPolicyEntity(_tmpCategory,_tmpDailyLimitMinutes,_tmpIsEnabled,_tmpLastModified)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun getPolicyByCategory(category: String): CategoryPolicyEntity? {
    val _sql: String = "SELECT * FROM category_policy WHERE category = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, category)
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfDailyLimitMinutes: Int = getColumnIndexOrThrow(_stmt, "dailyLimitMinutes")
        val _columnIndexOfIsEnabled: Int = getColumnIndexOrThrow(_stmt, "isEnabled")
        val _columnIndexOfLastModified: Int = getColumnIndexOrThrow(_stmt, "lastModified")
        val _result: CategoryPolicyEntity?
        if (_stmt.step()) {
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpDailyLimitMinutes: Int
          _tmpDailyLimitMinutes = _stmt.getLong(_columnIndexOfDailyLimitMinutes).toInt()
          val _tmpIsEnabled: Boolean
          val _tmp: Int
          _tmp = _stmt.getLong(_columnIndexOfIsEnabled).toInt()
          _tmpIsEnabled = _tmp != 0
          val _tmpLastModified: Long
          _tmpLastModified = _stmt.getLong(_columnIndexOfLastModified)
          _result = CategoryPolicyEntity(_tmpCategory,_tmpDailyLimitMinutes,_tmpIsEnabled,_tmpLastModified)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}
