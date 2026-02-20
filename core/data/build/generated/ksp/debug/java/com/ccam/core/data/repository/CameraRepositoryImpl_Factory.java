package com.ccam.core.data.repository;

import com.ccam.core.data.local.dao.CameraDao;
import com.ccam.core.network.api.TrafficCameraApiService;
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
public final class CameraRepositoryImpl_Factory implements Factory<CameraRepositoryImpl> {
  private final Provider<CameraDao> cameraDaoProvider;

  private final Provider<TrafficCameraApiService> apiServiceProvider;

  public CameraRepositoryImpl_Factory(Provider<CameraDao> cameraDaoProvider,
      Provider<TrafficCameraApiService> apiServiceProvider) {
    this.cameraDaoProvider = cameraDaoProvider;
    this.apiServiceProvider = apiServiceProvider;
  }

  @Override
  public CameraRepositoryImpl get() {
    return newInstance(cameraDaoProvider.get(), apiServiceProvider.get());
  }

  public static CameraRepositoryImpl_Factory create(
      javax.inject.Provider<CameraDao> cameraDaoProvider,
      javax.inject.Provider<TrafficCameraApiService> apiServiceProvider) {
    return new CameraRepositoryImpl_Factory(Providers.asDaggerProvider(cameraDaoProvider), Providers.asDaggerProvider(apiServiceProvider));
  }

  public static CameraRepositoryImpl_Factory create(Provider<CameraDao> cameraDaoProvider,
      Provider<TrafficCameraApiService> apiServiceProvider) {
    return new CameraRepositoryImpl_Factory(cameraDaoProvider, apiServiceProvider);
  }

  public static CameraRepositoryImpl newInstance(CameraDao cameraDao,
      TrafficCameraApiService apiService) {
    return new CameraRepositoryImpl(cameraDao, apiService);
  }
}
