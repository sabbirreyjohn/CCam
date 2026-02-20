package com.ccam.core.data.di;

import com.ccam.core.domain.repository.CameraRepository;
import com.ccam.core.domain.usecase.RefreshCamerasUseCase;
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
public final class UseCaseModule_ProvideRefreshCamerasUseCaseFactory implements Factory<RefreshCamerasUseCase> {
  private final Provider<CameraRepository> cameraRepositoryProvider;

  public UseCaseModule_ProvideRefreshCamerasUseCaseFactory(
      Provider<CameraRepository> cameraRepositoryProvider) {
    this.cameraRepositoryProvider = cameraRepositoryProvider;
  }

  @Override
  public RefreshCamerasUseCase get() {
    return provideRefreshCamerasUseCase(cameraRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideRefreshCamerasUseCaseFactory create(
      javax.inject.Provider<CameraRepository> cameraRepositoryProvider) {
    return new UseCaseModule_ProvideRefreshCamerasUseCaseFactory(Providers.asDaggerProvider(cameraRepositoryProvider));
  }

  public static UseCaseModule_ProvideRefreshCamerasUseCaseFactory create(
      Provider<CameraRepository> cameraRepositoryProvider) {
    return new UseCaseModule_ProvideRefreshCamerasUseCaseFactory(cameraRepositoryProvider);
  }

  public static RefreshCamerasUseCase provideRefreshCamerasUseCase(
      CameraRepository cameraRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideRefreshCamerasUseCase(cameraRepository));
  }
}
