package com.ccam.core.data.di;

import com.ccam.core.domain.repository.FavoritesRepository;
import com.ccam.core.domain.usecase.ToggleFavoriteUseCase;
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
public final class UseCaseModule_ProvideToggleFavoriteUseCaseFactory implements Factory<ToggleFavoriteUseCase> {
  private final Provider<FavoritesRepository> favoritesRepositoryProvider;

  public UseCaseModule_ProvideToggleFavoriteUseCaseFactory(
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    this.favoritesRepositoryProvider = favoritesRepositoryProvider;
  }

  @Override
  public ToggleFavoriteUseCase get() {
    return provideToggleFavoriteUseCase(favoritesRepositoryProvider.get());
  }

  public static UseCaseModule_ProvideToggleFavoriteUseCaseFactory create(
      javax.inject.Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new UseCaseModule_ProvideToggleFavoriteUseCaseFactory(Providers.asDaggerProvider(favoritesRepositoryProvider));
  }

  public static UseCaseModule_ProvideToggleFavoriteUseCaseFactory create(
      Provider<FavoritesRepository> favoritesRepositoryProvider) {
    return new UseCaseModule_ProvideToggleFavoriteUseCaseFactory(favoritesRepositoryProvider);
  }

  public static ToggleFavoriteUseCase provideToggleFavoriteUseCase(
      FavoritesRepository favoritesRepository) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideToggleFavoriteUseCase(favoritesRepository));
  }
}
