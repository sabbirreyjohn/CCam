package com.ccam.core.domain.repository

import com.ccam.core.domain.model.Camera
import kotlinx.coroutines.flow.Flow

interface CameraRepository {
    fun getCameras(): Flow<List<Camera>>
    suspend fun getCameraById(cameraId: String): Camera?
    suspend fun refreshCameras(): Result<Unit>
}
