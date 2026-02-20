package com.ccam.core.data.di;

import com.ccam.core.domain.repository.CameraRepository;
import com.ccam.core.domain.usecase.GetCameraByIdUseCase;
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
public final class UseCaseModule_ProvideGetCameraByIdUseCaseFactory implements Factory<GetCameraByIdUseCase> {
  private final Provider<CameraRepository> cameraRepositoryProvider;

  public UseCaseModule_ProvideGetCameraByIdUseCaseFactory(
      Provider<CameraRepository> cameraRepositoryProvider) {
    this.cameraRepositoryProvider = cameraRepositoryProvider;
  }

  @Override
  public GetCameraByIdUseCase get() {
    return provideGetCameraByIdUseCase(cameraRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetCameraByIdUseCaseFactory create(
      javax.inject.Provider<CameraRepository> cameraRepositoryProvider) {
    return new UseCaseModule_ProvideGetCameraByIdUseCaseFactory(Providers.asDaggerProvider(cameraRepositoryProvider));
  }

  public static UseCaseModule_ProvideGetCameraByIdUseCaseFactory create(
      Provider<CameraRepository> cameraRepositoryProvider) {
    return new UseCaseModule_ProvideGetCameraByIdUseCaseFactory(cameraRepositoryProvider);
  }

  public static GetCameraByIdUseCase provideGetCameraByIdUseCase(
      CameraRepository cameraRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetCameraByIdUseCase(cameraRepository));
  }
}
