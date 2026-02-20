package com.ccam.feature.favorites.ui;

import com.ccam.core.domain.usecase.GetFavoritesUseCase;
import com.ccam.core.domain.usecase.ToggleFavoriteUseCase;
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
public final class FavoritesViewModel_Factory implements Factory<FavoritesViewModel> {
  private final Provider<GetFavoritesUseCase> getFavoritesUseCaseProvider;

  private final Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider;

  public FavoritesViewModel_Factory(Provider<GetFavoritesUseCase> getFavoritesUseCaseProvider,
      Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider) {
    this.getFavoritesUseCaseProvider = getFavoritesUseCaseProvider;
    this.toggleFavoriteUseCaseProvider = toggleFavoriteUseCaseProvider;
  }

  @Override
  public FavoritesViewModel get() {
    return newInstance(getFavoritesUseCaseProvider.get(), toggleFavoriteUseCaseProvider.get());
  }

  public static FavoritesViewModel_Factory create(
      javax.inject.Provider<GetFavoritesUseCase> getFavoritesUseCaseProvider,
      javax.inject.Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider) {
    return new FavoritesViewModel_Factory(Providers.asDaggerProvider(getFavoritesUseCaseProvider), Providers.asDaggerProvider(toggleFavoriteUseCaseProvider));
  }

  public static FavoritesViewModel_Factory create(
      Provider<GetFavoritesUseCase> getFavoritesUseCaseProvider,
      Provider<ToggleFavoriteUseCase> toggleFavoriteUseCaseProvider) {
    return new FavoritesViewModel_Factory(getFavoritesUseCaseProvider, toggleFavoriteUseCaseProvider);
  }

  public static FavoritesViewModel newInstance(GetFavoritesUseCase getFavoritesUseCase,
      ToggleFavoriteUseCase toggleFavoriteUseCase) {
    return new FavoritesViewModel(getFavoritesUseCase, toggleFavoriteUseCase);
  }
}
