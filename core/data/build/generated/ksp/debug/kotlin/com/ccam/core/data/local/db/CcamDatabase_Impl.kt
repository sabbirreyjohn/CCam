package com.ccam.core.`data`.local.db

import androidx.room.InvalidationTracker
import androidx.room.RoomOpenDelegate
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.room.util.TableInfo
import androidx.room.util.TableInfo.Companion.read
import androidx.room.util.dropFtsSyncTriggers
import androidx.sqlite.SQLiteConnection
import androidx.sqlite.execSQL
import com.ccam.core.`data`.local.dao.CameraDao
import com.ccam.core.`data`.local.dao.CameraDao_Impl
import com.ccam.core.`data`.local.dao.FavoriteDao
import com.ccam.core.`data`.local.dao.FavoriteDao_Impl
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
public class CcamDatabase_Impl : CcamDatabase() {
  private val _cameraDao: Lazy<CameraDao> = lazy {
    CameraDao_Impl(this)
  }

  private val _favoriteDao: Lazy<FavoriteDao> = lazy {
    FavoriteDao_Impl(this)
  }

  protected override fun createOpenDelegate(): RoomOpenDelegate {
    val _openDelegate: RoomOpenDelegate = object : RoomOpenDelegate(1,
        "cc1426ad5e9145fd557f474bf2ce30e2", "1c3bb7cb38a6cde7f8528a87c4ac17d9") {
      public override fun createAllTables(connection: SQLiteConnection) {
        connection.execSQL("CREATE TABLE IF NOT EXISTS `cameras` (`camera_id` TEXT NOT NULL, `image_url` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `timestamp` TEXT NOT NULL, `image_width` INTEGER NOT NULL, `image_height` INTEGER NOT NULL, `md5` TEXT NOT NULL, `cached_at` INTEGER NOT NULL, PRIMARY KEY(`camera_id`))")
        connection.execSQL("CREATE TABLE IF NOT EXISTS `favorites` (`camera_id` TEXT NOT NULL, `added_at` INTEGER NOT NULL, PRIMARY KEY(`camera_id`), FOREIGN KEY(`camera_id`) REFERENCES `cameras`(`camera_id`) ON UPDATE NO ACTION ON DELETE CASCADE )")
        connection.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)")
        connection.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cc1426ad5e9145fd557f474bf2ce30e2')")
      }

      public override fun dropAllTables(connection: SQLiteConnection) {
        connection.execSQL("DROP TABLE IF EXISTS `cameras`")
        connection.execSQL("DROP TABLE IF EXISTS `favorites`")
      }

      public override fun onCreate(connection: SQLiteConnection) {
      }

      public override fun onOpen(connection: SQLiteConnection) {
        connection.execSQL("PRAGMA foreign_keys = ON")
        internalInitInvalidationTracker(connection)
      }

      public override fun onPreMigrate(connection: SQLiteConnection) {
        dropFtsSyncTriggers(connection)
      }

      public override fun onPostMigrate(connection: SQLiteConnection) {
      }

      public override fun onValidateSchema(connection: SQLiteConnection):
          RoomOpenDelegate.ValidationResult {
        val _columnsCameras: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsCameras.put("camera_id", TableInfo.Column("camera_id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("image_url", TableInfo.Column("image_url", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("latitude", TableInfo.Column("latitude", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("longitude", TableInfo.Column("longitude", "REAL", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("timestamp", TableInfo.Column("timestamp", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("image_width", TableInfo.Column("image_width", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("image_height", TableInfo.Column("image_height", "INTEGER", true, 0,
            null, TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("md5", TableInfo.Column("md5", "TEXT", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsCameras.put("cached_at", TableInfo.Column("cached_at", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysCameras: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        val _indicesCameras: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoCameras: TableInfo = TableInfo("cameras", _columnsCameras, _foreignKeysCameras,
            _indicesCameras)
        val _existingCameras: TableInfo = read(connection, "cameras")
        if (!_infoCameras.equals(_existingCameras)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |cameras(com.ccam.core.data.local.entity.CameraEntity).
              | Expected:
              |""".trimMargin() + _infoCameras + """
              |
              | Found:
              |""".trimMargin() + _existingCameras)
        }
        val _columnsFavorites: MutableMap<String, TableInfo.Column> = mutableMapOf()
        _columnsFavorites.put("camera_id", TableInfo.Column("camera_id", "TEXT", true, 1, null,
            TableInfo.CREATED_FROM_ENTITY))
        _columnsFavorites.put("added_at", TableInfo.Column("added_at", "INTEGER", true, 0, null,
            TableInfo.CREATED_FROM_ENTITY))
        val _foreignKeysFavorites: MutableSet<TableInfo.ForeignKey> = mutableSetOf()
        _foreignKeysFavorites.add(TableInfo.ForeignKey("cameras", "CASCADE", "NO ACTION",
            listOf("camera_id"), listOf("camera_id")))
        val _indicesFavorites: MutableSet<TableInfo.Index> = mutableSetOf()
        val _infoFavorites: TableInfo = TableInfo("favorites", _columnsFavorites,
            _foreignKeysFavorites, _indicesFavorites)
        val _existingFavorites: TableInfo = read(connection, "favorites")
        if (!_infoFavorites.equals(_existingFavorites)) {
          return RoomOpenDelegate.ValidationResult(false, """
              |favorites(com.ccam.core.data.local.entity.FavoriteEntity).
              | Expected:
              |""".trimMargin() + _infoFavorites + """
              |
              | Found:
              |""".trimMargin() + _existingFavorites)
        }
        return RoomOpenDelegate.ValidationResult(true, null)
      }
    }
    return _openDelegate
  }

  protected override fun createInvalidationTracker(): InvalidationTracker {
    val _shadowTablesMap: MutableMap<String, String> = mutableMapOf()
    val _viewTables: MutableMap<String, Set<String>> = mutableMapOf()
    return InvalidationTracker(this, _shadowTablesMap, _viewTables, "cameras", "favorites")
  }

  public override fun clearAllTables() {
    super.performClear(true, "cameras", "favorites")
  }

  protected override fun getRequiredTypeConverterClasses(): Map<KClass<*>, List<KClass<*>>> {
    val _typeConvertersMap: MutableMap<KClass<*>, List<KClass<*>>> = mutableMapOf()
    _typeConvertersMap.put(CameraDao::class, CameraDao_Impl.getRequiredConverters())
    _typeConvertersMap.put(FavoriteDao::class, FavoriteDao_Impl.getRequiredConverters())
    return _typeConvertersMap
  }

  public override fun getRequiredAutoMigrationSpecClasses(): Set<KClass<out AutoMigrationSpec>> {
    val _autoMigrationSpecsSet: MutableSet<KClass<out AutoMigrationSpec>> = mutableSetOf()
    return _autoMigrationSpecsSet
  }

  public override
      fun createAutoMigrations(autoMigrationSpecs: Map<KClass<out AutoMigrationSpec>, AutoMigrationSpec>):
      List<Migration> {
    val _autoMigrations: MutableList<Migration> = mutableListOf()
    return _autoMigrations
  }

  public override fun cameraDao(): CameraDao = _cameraDao.value

  public override fun favoriteDao(): FavoriteDao = _favoriteDao.value
}
