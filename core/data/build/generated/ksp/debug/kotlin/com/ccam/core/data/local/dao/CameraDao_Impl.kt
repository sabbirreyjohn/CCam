package com.ccam.core.`data`.local.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.ccam.core.`data`.local.entity.CameraEntity
import javax.`annotation`.processing.Generated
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
public class CameraDao_Impl(
  __db: RoomDatabase,
) : CameraDao {
  private val __db: RoomDatabase

  private val __upsertAdapterOfCameraEntity: EntityUpsertAdapter<CameraEntity>
  init {
    this.__db = __db
    this.__upsertAdapterOfCameraEntity = EntityUpsertAdapter<CameraEntity>(object :
        EntityInsertAdapter<CameraEntity>() {
      protected override fun createQuery(): String =
          "INSERT INTO `cameras` (`camera_id`,`image_url`,`latitude`,`longitude`,`timestamp`,`image_width`,`image_height`,`md5`,`cached_at`) VALUES (?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: CameraEntity) {
        statement.bindText(1, entity.cameraId)
        statement.bindText(2, entity.imageUrl)
        statement.bindDouble(3, entity.latitude)
        statement.bindDouble(4, entity.longitude)
        statement.bindText(5, entity.timestamp)
        statement.bindLong(6, entity.imageWidth.toLong())
        statement.bindLong(7, entity.imageHeight.toLong())
        statement.bindText(8, entity.md5)
        statement.bindLong(9, entity.cachedAt)
      }
    }, object : EntityDeleteOrUpdateAdapter<CameraEntity>() {
      protected override fun createQuery(): String =
          "UPDATE `cameras` SET `camera_id` = ?,`image_url` = ?,`latitude` = ?,`longitude` = ?,`timestamp` = ?,`image_width` = ?,`image_height` = ?,`md5` = ?,`cached_at` = ? WHERE `camera_id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: CameraEntity) {
        statement.bindText(1, entity.cameraId)
        statement.bindText(2, entity.imageUrl)
        statement.bindDouble(3, entity.latitude)
        statement.bindDouble(4, entity.longitude)
        statement.bindText(5, entity.timestamp)
        statement.bindLong(6, entity.imageWidth.toLong())
        statement.bindLong(7, entity.imageHeight.toLong())
        statement.bindText(8, entity.md5)
        statement.bindLong(9, entity.cachedAt)
        statement.bindText(10, entity.cameraId)
      }
    })
  }

  public override suspend fun upsertAll(cameras: List<CameraEntity>): Unit = performSuspending(__db,
      false, true) { _connection ->
    __upsertAdapterOfCameraEntity.upsert(_connection, cameras)
  }

  public override fun getAllCameras(): Flow<List<CameraEntity>> {
    val _sql: String = "SELECT * FROM cameras ORDER BY camera_id ASC"
    return createFlow(__db, false, arrayOf("cameras")) { _connection ->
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

  public override suspend fun getCameraById(cameraId: String): CameraEntity? {
    val _sql: String = "SELECT * FROM cameras WHERE camera_id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, cameraId)
        val _columnIndexOfCameraId: Int = getColumnIndexOrThrow(_stmt, "camera_id")
        val _columnIndexOfImageUrl: Int = getColumnIndexOrThrow(_stmt, "image_url")
        val _columnIndexOfLatitude: Int = getColumnIndexOrThrow(_stmt, "latitude")
        val _columnIndexOfLongitude: Int = getColumnIndexOrThrow(_stmt, "longitude")
        val _columnIndexOfTimestamp: Int = getColumnIndexOrThrow(_stmt, "timestamp")
        val _columnIndexOfImageWidth: Int = getColumnIndexOrThrow(_stmt, "image_width")
        val _columnIndexOfImageHeight: Int = getColumnIndexOrThrow(_stmt, "image_height")
        val _columnIndexOfMd5: Int = getColumnIndexOrThrow(_stmt, "md5")
        val _columnIndexOfCachedAt: Int = getColumnIndexOrThrow(_stmt, "cached_at")
        val _result: CameraEntity?
        if (_stmt.step()) {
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
          _result =
              CameraEntity(_tmpCameraId,_tmpImageUrl,_tmpLatitude,_tmpLongitude,_tmpTimestamp,_tmpImageWidth,_tmpImageHeight,_tmpMd5,_tmpCachedAt)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override suspend fun deleteAll() {
    val _sql: String = "DELETE FROM cameras"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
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
