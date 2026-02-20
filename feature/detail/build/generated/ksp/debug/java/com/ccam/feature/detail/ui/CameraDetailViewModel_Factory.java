package com.ccam.feature.detail.ui;

import com.ccam.core.domain.repository.FavoritesRepository;
import com.ccam.core.domain.usecase.GetCameraByIdUseCase;
import com.ccam.core.domain.usecase.RefreshCamerasUseCase;
import com.ccam.core.domain.usecase.ToggleFavoriteUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class CameraDetailViewModel_Factory {
  private final Provider<GetCameraByIdUseCase> getCameraByIdUseCaseProvider;

  private final Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider;

  private final Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider;

  private final Provider<FavoritesRepository> favoritesRepositoryProvider;

  public CameraDetailViewModel_Factory(Provider<GetCameraByIdUseCase> getCameraByIdUseCaseProvider,
      Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider,
      Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider,
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    this.getCameraByIdUseCaseProvider = getCameraByIdUseCaseProvider;
    this.toggleFavoriteUseCaseProvider = toggleFavoriteUseCaseProvider;
    this.refreshCamerasUseCaseProvider = refreshCamerasUseCaseProvider;
    this.favoritesRepositoryProvider = favoritesRepositoryProvider;
  }

  public CameraDetailViewModel get(String cameraId) {
    return newInstance(cameraId, getCameraByIdUseCaseProvider.get(), toggleFavoriteUseCaseProvider.get(), refreshCamerasUseCaseProvider.get(), favoritesRepositoryProvider.get());
  }

  public static CameraDetailViewModel_Factory create(
      javax.inject.Provider<GetCameraByIdUseCase> getCameraByIdUseCaseProvider,
      javax.inject.Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider,
      javax.inject.Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider,
      javax.inject.Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new CameraDetailViewModel_Factory(Providers.asDaggerProvider(getCameraByIdUseCaseProvider), Providers.asDaggerProvider(toggleFavoriteUseCaseProvider), Providers.asDaggerProvider(refreshCamerasUseCaseProvider), Providers.asDaggerProvider(favoritesRepositoryProvider));
  }

  public static CameraDetailViewModel_Factory create(
      Provider<GetCameraByIdUseCase> getCameraByIdUseCaseProvider,
      Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider,
      Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider,
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new CameraDetailViewModel_Factory(getCameraByIdUseCaseProvider, toggleFavoriteUseCaseProvider, refreshCamerasUseCaseProvider, favoritesRepositoryProvider);
  }

  public static CameraDetailViewModel newInstance(String cameraId,
      GetCameraByIdUseCase getCameraByIdUseCase, ToggleFavoriteUseCase toggleFavoriteUseCase,
      RefreshCamerasUseCase refreshCamerasUseCase, FavoritesRepository favoritesRepository) {
    return new CameraDetailViewModel(cameraId, getCameraByIdUseCase, toggleFavoriteUseCase, refreshCamerasUseCase, favoritesRepository);
  }
}
