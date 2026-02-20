package com.ccam.core.`data`.local.dao

import androidx.room.EntityInsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.ccam.core.`data`.local.entity.CameraEntity
import com.ccam.core.`data`.local.entity.FavoriteEntity
import javax.`annotation`.processing.Generated
import kotlin.Boolean
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class FavoriteDao_Impl(
  __db: RoomDatabase,
) : FavoriteDao {
  private val __db: RoomDatabase

  private val __insertAdapterOfFavoriteEntity: EntityInsertAdapter<FavoriteEntity>
  init {
    this.__db = __db
    this.__insertAdapterOfFavoriteEntity = object : EntityInsertAdapter<FavoriteEntity>() {
      protected override fun createQuery(): String =
          "INSERT OR IGNORE INTO `favorites` (`camera_id`,`added_at`) VALUES (?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: FavoriteEntity) {
        statement.bindText(1, entity.cameraId)
        statement.bindLong(2, entity.addedAt)
      }
    }
  }

  public override suspend fun insert(favorite: FavoriteEntity): Unit = performSuspending(__db,
      false, true) { _connection ->
    __insertAdapterOfFavoriteEntity.insert(_connection, favorite)
  }

  public override fun getFavoriteCameras(): Flow<List<CameraEntity>> {
    val _sql: String =
        "SELECT cameras.* FROM cameras INNER JOIN favorites ON cameras.camera_id = favorites.camera_id ORDER BY favorites.added_at DESC"
    return createFlow(__db, false, arrayOf("cameras", "favorites")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _columnIndexOfCameraId: Int = getColumnIndexOrThrow(_stmt, "camera_id")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "image_url")
        val _columnIndexOfLatitude: Int = getColumnIndexOrThrow(_stmt, "latitude")
        val _columnIndexOfLongitude: Int = getColumnIndexOrThrow(_stmt, "longitude")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfImageWidth: Int = getColumnIndexOrThrow(_stmt, "image_width")
        val _columnIndexOfImageHeight: Int = getColumnIndexOrThrow(_stmt, "image_height")
        val _columnIndexOfMd5: Int = getColumnIndexOrThrow(_stmt, "md5")
        val _columnIndexOfCachedAt: Int = getColumnIndexOrThrow(_stmt, "cached_at")
        val _result: MutableList<CameraEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: CameraEntity
          val _tmpCameraId: String
          _tmpCameraId = _stmt.getText(_columnIndexOfCameraId)
          val _tmpImageUrl: String
          _tmpImageUrl = _stmt.getText(_columnIndexOfImageUrl)
          val _tmpLatitude: Double
          _tmpLatitude = _stmt.getDouble(_columnIndexOfLatitude)
          val _tmpLongitude: Double
          _tmpLongitude = _stmt.getDouble(_columnIndexOfLongitude)
          val _tmpTimestamp: String
          _tmpTimestamp = _stmt.getText(_columnIndexOfTimestamp)
          val _tmpImageWidth: Int
          _tmpImageWidth = _stmt.getLong(_columnIndexOfImageWidth).toInt()
          val _tmpImageHeight: Int
          _tmpImageHeight = _stmt.getLong(_columnIndexOfImageHeight).toInt()
          val _tmpMd5: String
          _tmpMd5 = _stmt.getText(_columnIndexOfMd5)
          val _tmpCachedAt: Long
          _tmpCachedAt = _stmt.getLong(_columnIndexOfCachedAt)
          _item =
              CameraEntity(_tmpCameraId,_tmpImageUrl,_tmpLatitude,_tmpLongitude,_tmpTimestamp,_tmpImageWidth,_tmpImageHeight,_tmpMd5,_tmpCachedAt)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun isFavorite(cameraId: String): Flow<Boolean> {
    val _sql: String = "SELECT EXISTS(SELECT 1 FROM favorites WHERE camera_id = ?)"
    return createFlow(__db, false, arrayOf("favorites")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, cameraId)
        val _result: Boolean
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp != 0
        } else {
          _result = false
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun getFavoriteIds(): Flow<List<String>> {
    val _sql: String = "SELECT camera_id FROM favorites"
    return createFlow(__db, false, arrayOf("favorites")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun delete(cameraId: String) {
    val _sql: String = "DELETE FROM favorites WHERE camera_id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, cameraId)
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
