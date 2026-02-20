package com.ccam.core.data.di

import com.ccam.core.domain.repository.CameraRepository
import com.ccam.core.domain.repository.FavoritesRepository
import com.ccam.core.domain.usecase.GetCameraByIdUseCase
import com.ccam.core.domain.usecase.GetCamerasUseCase
import com.ccam.core.domain.usecase.GetFavoritesUseCase
import com.ccam.core.domain.usecase.RefreshCamerasUseCase
import com.ccam.core.domain.usecase.ToggleFavoriteUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    @Singleton
    fun provideGetCamerasUseCase(
        cameraRepository: CameraRepository,
        favoritesRepository: FavoritesRepository
    ): GetCamerasUseCase = GetCamerasUseCase(cameraRepository, favoritesRepository)

    @Provides
    @Singleton
    fun provideRefreshCamerasUseCase(
        cameraRepository: CameraRepository
    ): RefreshCamerasUseCase = RefreshCamerasUseCase(cameraRepository)

    @Provides
    @Singleton
    fun provideGetCameraByIdUseCase(
        cameraRepository: CameraRepository
    ): GetCameraByIdUseCase = GetCameraByIdUseCase(cameraRepository)

    @Provides
    @Singleton
    fun provideGetFavoritesUseCase(
        favoritesRepository: FavoritesRepository
    ): GetFavoritesUseCase = GetFavoritesUseCase(favoritesRepository)

    @Provides
    @Singleton
    fun provideToggleFavoriteUseCase(
        favoritesRepository: FavoritesRepository
    ): ToggleFavoriteUseCase = ToggleFavoriteUseCase(favoritesRepository)
}
