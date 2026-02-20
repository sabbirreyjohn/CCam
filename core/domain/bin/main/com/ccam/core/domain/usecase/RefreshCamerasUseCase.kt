package com.ccam.core.domain.usecase

import com.ccam.core.domain.repository.CameraRepository

class RefreshCamerasUseCase(
    private val cameraRepository: CameraRepository
) {
    suspend operator fun invoke(): Result<Unit> = cameraRepository.refreshCameras()
}
