package com.ccam.core.data.di;

import com.ccam.core.domain.repository.CameraRepository;
import com.ccam.core.domain.repository.FavoritesRepository;
import com.ccam.core.domain.usecase.GetCamerasUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class UseCaseModule_ProvideGetCamerasUseCaseFactory implements Factory<GetCamerasUseCase> {
  private final Provider<CameraRepository> cameraRepositoryProvider;

  private final Provider<FavoritesRepository> favoritesRepositoryProvider;

  public UseCaseModule_ProvideGetCamerasUseCaseFactory(
      Provider<CameraRepository> cameraRepositoryProvider,
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    this.cameraRepositoryProvider = cameraRepositoryProvider;
    this.favoritesRepositoryProvider = favoritesRepositoryProvider;
  }

  @Override
  public GetCamerasUseCase get() {
    return provideGetCamerasUseCase(cameraRepositoryProvider.get(), favoritesRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetCamerasUseCaseFactory create(
      javax.inject.Provider<CameraRepository> cameraRepositoryProvider,
      javax.inject.Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new UseCaseModule_ProvideGetCamerasUseCaseFactory(Providers.asDaggerProvider(cameraRepositoryProvider), Providers.asDaggerProvider(favoritesRepositoryProvider));
  }

  public static UseCaseModule_ProvideGetCamerasUseCaseFactory create(
      Provider<CameraRepository> cameraRepositoryProvider,
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new UseCaseModule_ProvideGetCamerasUseCaseFactory(cameraRepositoryProvider, favoritesRepositoryProvider);
  }

  public static GetCamerasUseCase provideGetCamerasUseCase(CameraRepository cameraRepository,
      FavoritesRepository favoritesRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetCamerasUseCase(cameraRepository, favoritesRepository));
  }
}
