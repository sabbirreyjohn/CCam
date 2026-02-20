package com.ccam.core.domain.usecase

import com.ccam.core.domain.model.Camera
import com.ccam.core.domain.repository.CameraRepository

class GetCameraByIdUseCase(
    private val cameraRepository: CameraRepository
) {
    suspend operator fun invoke(cameraId: String): Camera? =
        cameraRepository.getCameraById(cameraId)
}
