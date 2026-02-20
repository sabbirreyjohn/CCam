package com.ccam.core.data.di;

import com.ccam.core.data.local.dao.FavoriteDao;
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
public final class DataModule_Companion_ProvideFavoriteDaoFactory implements Factory<FavoriteDao> {
  private final Provider<CcamDatabase> dbProvider;

  public DataModule_Companion_ProvideFavoriteDaoFactory(Provider<CcamDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public FavoriteDao get() {
    return provideFavoriteDao(dbProvider.get());
  }

  public static DataModule_Companion_ProvideFavoriteDaoFactory create(
      javax.inject.Provider<CcamDatabase> dbProvider) {
    return new DataModule_Companion_ProvideFavoriteDaoFactory(Providers.asDaggerProvider(dbProvider));
  }

  public static DataModule_Companion_ProvideFavoriteDaoFactory create(
      Provider<CcamDatabase> dbProvider) {
    return new DataModule_Companion_ProvideFavoriteDaoFactory(dbProvider);
  }

  public static FavoriteDao provideFavoriteDao(CcamDatabase db) {
    return Preconditions.checkNotNullFromProvides(DataModule.Companion.provideFavoriteDao(db));
  }
}
