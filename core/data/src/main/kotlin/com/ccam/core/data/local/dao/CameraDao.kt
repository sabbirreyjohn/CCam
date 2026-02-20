package com.ccam.core.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.ccam.core.data.local.entity.CameraEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CameraDao {
    @Upsert
    suspend fun upsertAll(cameras: List<CameraEntity>)

    @Query("SELECT * FROM cameras ORDER BY camera_id ASC")
    fun getAllCameras(): Flow<List<CameraEntity>>

    @Query("SELECT * FROM cameras WHERE camera_id = :cameraId")
    suspend fun getCameraById(cameraId: String): CameraEntity?

    @Query("DELETE FROM cameras")
    suspend fun deleteAll()
}
