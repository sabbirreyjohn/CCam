package com.ccam.core.data.di;

import android.content.Context;
import com.ccam.core.data.local.db.CcamDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class DataModule_Companion_ProvideDatabaseFactory implements Factory<CcamDatabase> {
  private final Provider<Context> contextProvider;

  public DataModule_Companion_ProvideDatabaseFactory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public CcamDatabase get() {
    return provideDatabase(contextProvider.get());
  }

  public static DataModule_Companion_ProvideDatabaseFactory create(
      javax.inject.Provider<Context> contextProvider) {
    return new DataModule_Companion_ProvideDatabaseFactory(Providers.asDaggerProvider(contextProvider));
  }

  public static DataModule_Companion_ProvideDatabaseFactory create(
      Provider<Context> contextProvider) {
    return new DataModule_Companion_ProvideDatabaseFactory(contextProvider);
  }

  public static CcamDatabase provideDatabase(Context context) {
    return Preconditions.checkNotNullFromProvides(DataModule.Companion.provideDatabase(context));
  }
}
