package com.ccam.core.data.di;

import com.ccam.core.data.local.dao.CameraDao;
import com.ccam.core.data.local.db.CcamDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DataModule_Companion_ProvideCameraDaoFactory implements Factory<CameraDao> {
  private final Provider<CcamDatabase> dbProvider;

  public DataModule_Companion_ProvideCameraDaoFactory(Provider<CcamDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public CameraDao get() {
    return provideCameraDao(dbProvider.get());
  }

  public static DataModule_Companion_ProvideCameraDaoFactory create(
      javax.inject.Provider<CcamDatabase> dbProvider) {
    return new DataModule_Companion_ProvideCameraDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static DataModule_Companion_ProvideCameraDaoFactory create(
      Provider<CcamDatabase> dbProvider) {
    return new DataModule_Companion_ProvideCameraDaoFactory(dbProvider);
  }

  public static CameraDao provideCameraDao(CcamDatabase db) {
    return Preconditions.checkNotNullFromProvides(DataModule.Companion.provideCameraDao(db));
  }
}
