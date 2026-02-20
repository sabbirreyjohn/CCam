package com.ccam.core.data.work;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class CameraRefreshWorker_AssistedFactory_Impl implements CameraRefreshWorker_AssistedFactory {
  private final CameraRefreshWorker_Factory delegateFactory;

  CameraRefreshWorker_AssistedFactory_Impl(CameraRefreshWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public CameraRefreshWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<CameraRefreshWorker_AssistedFactory> create(
      CameraRefreshWorker_Factory delegateFactory) {
    return InstanceFactory.create(new CameraRefreshWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<CameraRefreshWorker_AssistedFactory> createFactoryProvider(
      CameraRefreshWorker_Factory delegateFactory) {
    return InstanceFactory.create(new CameraRefreshWorker_AssistedFactory_Impl(delegateFactory));
  }
}
