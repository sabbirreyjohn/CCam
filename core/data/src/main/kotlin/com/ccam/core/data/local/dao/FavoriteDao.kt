package com.ccam.core.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ccam.core.data.local.entity.CameraEntity
import com.ccam.core.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE camera_id = :cameraId")
    suspend fun delete(cameraId: String)

    @Query("SELECT cameras.* FROM cameras INNER JOIN favorites ON cameras.camera_id = favorites.camera_id ORDER BY favorites.added_at DESC")
    fun getFavoriteCameras(): Flow<List<CameraEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE camera_id = :cameraId)")
    fun isFavorite(cameraId: String): Flow<Boolean>

    @Query("SELECT camera_id FROM favorites")
    fun getFavoriteIds(): Flow<List<String>>
}
