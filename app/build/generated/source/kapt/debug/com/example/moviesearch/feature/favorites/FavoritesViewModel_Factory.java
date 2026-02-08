package com.example.moviesearch.feature.favorites;

import com.example.moviesearch.core.domain.usecase.GetFavoritesUseCase;
import com.example.moviesearch.core.domain.usecase.RemoveFavoriteUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "deprecation"
})
public final class FavoritesViewModel_Factory implements Factory<FavoritesViewModel> {
  private final Provider<GetFavoritesUseCase> getFavoritesProvider;

  private final Provider<RemoveFavoriteUseCase> removeFavoriteProvider;

  public FavoritesViewModel_Factory(Provider<GetFavoritesUseCase> getFavoritesProvider,
      Provider<RemoveFavoriteUseCase> removeFavoriteProvider) {
    this.getFavoritesProvider = getFavoritesProvider;
    this.removeFavoriteProvider = removeFavoriteProvider;
  }

  @Override
  public FavoritesViewModel get() {
    return newInstance(getFavoritesProvider.get(), removeFavoriteProvider.get());
  }

  public static FavoritesViewModel_Factory create(
      Provider<GetFavoritesUseCase> getFavoritesProvider,
      Provider<RemoveFavoriteUseCase> removeFavoriteProvider) {
    return new FavoritesViewModel_Factory(getFavoritesProvider, removeFavoriteProvider);
  }

  public static FavoritesViewModel newInstance(GetFavoritesUseCase getFavorites,
      RemoveFavoriteUseCase removeFavorite) {
    return new FavoritesViewModel(getFavorites, removeFavorite);
  }
}
