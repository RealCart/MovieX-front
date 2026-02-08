package com.example.moviesearch.feature.search;

import com.example.moviesearch.core.domain.usecase.AddFavoriteUseCase;
import com.example.moviesearch.core.domain.usecase.SearchMoviesUseCase;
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
public final class SearchViewModel_Factory implements Factory<SearchViewModel> {
  private final Provider<SearchMoviesUseCase> searchMoviesProvider;

  private final Provider<AddFavoriteUseCase> addFavoriteProvider;

  public SearchViewModel_Factory(Provider<SearchMoviesUseCase> searchMoviesProvider,
      Provider<AddFavoriteUseCase> addFavoriteProvider) {
    this.searchMoviesProvider = searchMoviesProvider;
    this.addFavoriteProvider = addFavoriteProvider;
  }

  @Override
  public SearchViewModel get() {
    return newInstance(searchMoviesProvider.get(), addFavoriteProvider.get());
  }

  public static SearchViewModel_Factory create(Provider<SearchMoviesUseCase> searchMoviesProvider,
      Provider<AddFavoriteUseCase> addFavoriteProvider) {
    return new SearchViewModel_Factory(searchMoviesProvider, addFavoriteProvider);
  }

  public static SearchViewModel newInstance(SearchMoviesUseCase searchMovies,
      AddFavoriteUseCase addFavorite) {
    return new SearchViewModel(searchMovies, addFavorite);
  }
}
