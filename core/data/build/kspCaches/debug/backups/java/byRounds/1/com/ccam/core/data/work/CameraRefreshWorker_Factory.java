package com.ccam.core.data.work;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.ccam.core.domain.repository.CameraRepository;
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
public final class CameraRefreshWorker_Factory {
  private final Provider<CameraRepository> cameraRepositoryProvider;

  public CameraRefreshWorker_Factory(Provider<CameraRepository> cameraRepositoryProvider) {
    this.cameraRepositoryProvider = cameraRepositoryProvider;
  }

  public CameraRefreshWorker get(Context appContext, WorkerParameters params) {
    return newInstance(appContext, params, cameraRepositoryProvider.get());
  }

  public static CameraRefreshWorker_Factory create(
      javax.inject.Provider<CameraRepository> cameraRepositoryProvider) {
    return new CameraRefreshWorker_Factory(Providers.asDaggerProvider(cameraRepositoryProvider));
  }

  public static CameraRefreshWorker_Factory create(
      Provider<CameraRepository> cameraRepositoryProvider) {
    return new CameraRefreshWorker_Factory(cameraRepositoryProvider);
  }

  public static CameraRefreshWorker newInstance(Context appContext, WorkerParameters params,
      CameraRepository cameraRepository) {
    return new CameraRefreshWorker(appContext, params, cameraRepository);
  }
}
