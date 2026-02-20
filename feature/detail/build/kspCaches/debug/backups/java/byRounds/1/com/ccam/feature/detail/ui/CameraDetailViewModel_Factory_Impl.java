package com.ccam.feature.detail.ui;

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
public final class CameraDetailViewModel_Factory_Impl implements CameraDetailViewModel.Factory {
  private final CameraDetailViewModel_Factory delegateFactory;

  CameraDetailViewModel_Factory_Impl(CameraDetailViewModel_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public CameraDetailViewModel create(String cameraId) {
    return delegateFactory.get(cameraId);
  }

  public static Provider<CameraDetailViewModel.Factory> create(
      CameraDetailViewModel_Factory delegateFactory) {
    return InstanceFactory.create(new CameraDetailViewModel_Factory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<CameraDetailViewModel.Factory> createFactoryProvider(
      CameraDetailViewModel_Factory delegateFactory) {
    return InstanceFactory.create(new CameraDetailViewModel_Factory_Impl(delegateFactory));
  }
}
