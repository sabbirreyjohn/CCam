package com.ccam.core.data.di;

import com.ccam.core.domain.repository.FavoritesRepository;
import com.ccam.core.domain.usecase.GetFavoritesUseCase;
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
public final class UseCaseModule_ProvideGetFavoritesUseCaseFactory implements Factory<GetFavoritesUseCase> {
  private final Provider<FavoritesRepository> favoritesRepositoryProvider;

  public UseCaseModule_ProvideGetFavoritesUseCaseFactory(
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    this.favoritesRepositoryProvider = favoritesRepositoryProvider;
  }

  @Override
  public GetFavoritesUseCase get() {
    return provideGetFavoritesUseCase(favoritesRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideGetFavoritesUseCaseFactory create(
      javax.inject.Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new UseCaseModule_ProvideGetFavoritesUseCaseFactory(Providers.asDaggerProvider(favoritesRepositoryProvider));
  }

  public static UseCaseModule_ProvideGetFavoritesUseCaseFactory create(
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new UseCaseModule_ProvideGetFavoritesUseCaseFactory(favoritesRepositoryProvider);
  }

  public static GetFavoritesUseCase provideGetFavoritesUseCase(
      FavoritesRepository favoritesRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetFavoritesUseCase(favoritesRepository));
  }
}
