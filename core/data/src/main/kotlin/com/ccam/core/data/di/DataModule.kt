package com.ccam.core.data.di

import android.content.Context
import androidx.room.Room
import com.ccam.core.data.local.dao.CameraDao
import com.ccam.core.data.local.dao.FavoriteDao
import com.ccam.core.data.local.db.CcamDatabase
import com.ccam.core.data.repository.CameraRepositoryImpl
import com.ccam.core.data.repository.FavoritesRepositoryImpl
import com.ccam.core.data.repository.UserPreferencesRepositoryImpl
import com.ccam.core.domain.repository.CameraRepository
import com.ccam.core.domain.repository.FavoritesRepository
import com.ccam.core.domain.repository.UserPreferencesRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataModule {

    @Binds
    @Singleton
    abstract fun bindCameraRepository(impl: CameraRepositoryImpl): CameraRepository

    @Binds
    @Singleton
    abstract fun bindFavoritesRepository(impl: FavoritesRepositoryImpl): FavoritesRepository

    @Binds
    @Singleton
    abstract fun bindUserPreferencesRepository(impl: UserPreferencesRepositoryImpl): UserPreferencesRepository

    companion object {
        @Provides
        @Singleton
        fun provideDatabase(@ApplicationContext context: Context): CcamDatabase =
            Room.databaseBuilder(
                context,
                CcamDatabase::class.java,
                "ccam.db"
            ).build()

        @Provides
        fun provideCameraDao(db: CcamDatabase): CameraDao = db.cameraDao()

        @Provides
        fun provideFavoriteDao(db: CcamDatabase): FavoriteDao = db.favoriteDao()
    }
}
