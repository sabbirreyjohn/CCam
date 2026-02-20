package com.ccam.core.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ccam.core.data.local.dao.CameraDao
import com.ccam.core.data.local.dao.FavoriteDao
import com.ccam.core.data.local.entity.CameraEntity
import com.ccam.core.data.local.entity.FavoriteEntity

@Database(
    entities = [CameraEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class CcamDatabase : RoomDatabase() {
    abstract fun cameraDao(): CameraDao
    abstract fun favoriteDao(): FavoriteDao
}
