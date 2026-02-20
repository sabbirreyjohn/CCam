package com.ccam.core.data.repository;

import com.ccam.core.data.local.datastore.UserPreferencesDataStore;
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
public final class UserPreferencesRepositoryImpl_Factory implements Factory<UserPreferencesRepositoryImpl> {
  private final Provider<UserPreferencesDataStore> dataStoreProvider;

  public UserPreferencesRepositoryImpl_Factory(
      Provider<UserPreferencesDataStore> dataStoreProvider) {
    this.dataStoreProvider = dataStoreProvider;
  }

  @Override
  public UserPreferencesRepositoryImpl get() {
    return newInstance(dataStoreProvider.get());
  }

  public static UserPreferencesRepositoryImpl_Factory create(
      javax.inject.Provider<UserPreferencesDataStore> dataStoreProvider) {
    return new UserPreferencesRepositoryImpl_Factory(Providers.asDaggerProvider(dataStoreProvider));
  }

  public static UserPreferencesRepositoryImpl_Factory create(
      Provider<UserPreferencesDataStore> dataStoreProvider) {
    return new UserPreferencesRepositoryImpl_Factory(dataStoreProvider);
  }

  public static UserPreferencesRepositoryImpl newInstance(UserPreferencesDataStore dataStore) {
    return new UserPreferencesRepositoryImpl(dataStore);
  }
}
