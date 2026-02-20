package com.ccam.feature.map.ui;

import com.ccam.core.domain.usecase.GetCamerasUseCase;
import com.ccam.core.domain.usecase.RefreshCamerasUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class MapViewModel_Factory implements Factory<MapViewModel> {
  private final Provider<GetCamerasUseCase> getCamerasUseCaseProvider;

  private final Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider;

  public MapViewModel_Factory(Provider<GetCamerasUseCase> getCamerasUseCaseProvider,
      Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider) {
    this.getCamerasUseCaseProvider = getCamerasUseCaseProvider;
    this.refreshCamerasUseCaseProvider = refreshCamerasUseCaseProvider;
  }

  @Override
  public MapViewModel get() {
    return newInstance(getCamerasUseCaseProvider.get(), refreshCamerasUseCaseProvider.get());
  }

  public static MapViewModel_Factory create(
      javax.inject.Provider<GetCamerasUseCase> getCamerasUseCaseProvider,
      javax.inject.Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider) {
    return new MapViewModel_Factory(Providers.asDaggerProvider(getCamerasUseCaseProvider), Providers.asDaggerProvider(refreshCamerasUseCaseProvider));
  }

  public static MapViewModel_Factory create(Provider<GetCamerasUseCase> getCamerasUseCaseProvider,
      Provider<RefreshCamerasUseCase> refreshCamerasUseCaseProvider) {
    return new MapViewModel_Factory(getCamerasUseCaseProvider, refreshCamerasUseCaseProvider);
  }

  public static MapViewModel newInstance(GetCamerasUseCase getCamerasUseCase,
      RefreshCamerasUseCase refreshCamerasUseCase) {
    return new MapViewModel(getCamerasUseCase, refreshCamerasUseCase);
  }
}
