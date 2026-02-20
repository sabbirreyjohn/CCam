package com.ccam.core.data.repository

import com.ccam.core.data.local.dao.CameraDao
import com.ccam.core.data.mapper.toDomain
import com.ccam.core.data.mapper.toEntity
import com.ccam.core.domain.model.Camera
import com.ccam.core.domain.repository.CameraRepository
import com.ccam.core.network.api.TrafficCameraApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CameraRepositoryImpl @Inject constructor(
    private val cameraDao: CameraDao,
    private val apiService: TrafficCameraApiService
) : CameraRepository {

    override fun getCameras(): Flow<List<Camera>> =
        cameraDao.getAllCameras().map { entities ->
            entities.map { it.toDomain() }
        }

    override suspend fun getCameraById(cameraId: String): Camera? =
        cameraDao.getCameraById(cameraId)?.toDomain()

    override suspend fun refreshCameras(): Result<Unit> = runCatching {
        val response = apiService.getTrafficImages()
        val cameras = response.items.firstOrNull()?.cameras ?: emptyList()
        val cachedAt = System.currentTimeMillis()
        val entities = cameras.map { it.toEntity(cachedAt) }
        cameraDao.upsertAll(entities)
    }
}
