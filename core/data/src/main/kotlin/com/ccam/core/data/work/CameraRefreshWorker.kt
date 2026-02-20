package com.ccam.core.data.work

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.ccam.core.domain.repository.CameraRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class CameraRefreshWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted params: WorkerParameters,
    private val cameraRepository: CameraRepository
) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {
        return cameraRepository.refreshCameras()
            .fold(
                onSuccess = { Result.success() },
                onFailure = { Result.retry() }
            )
    }

    companion object {
        const val WORK_NAME = "camera_refresh_work"
    }
}
