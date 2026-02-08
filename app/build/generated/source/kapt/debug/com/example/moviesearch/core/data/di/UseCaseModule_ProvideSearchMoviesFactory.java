package com.example.moviesearch.core.data.di;

import com.example.moviesearch.core.domain.repo.MoviesRepository;
import com.example.moviesearch.core.domain.usecase.SearchMoviesUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "deprecation"
})
public final class UseCaseModule_ProvideSearchMoviesFactory implements Factory<SearchMoviesUseCase> {
  private final Provider<MoviesRepository> repoProvider;

  public UseCaseModule_ProvideSearchMoviesFactory(Provider<MoviesRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public SearchMoviesUseCase get() {
    return provideSearchMovies(repoProvider.get());
  }

  public static UseCaseModule_ProvideSearchMoviesFactory create(
      Provider<MoviesRepository> repoProvider) {
    return new UseCaseModule_ProvideSearchMoviesFactory(repoProvider);
  }

  public static SearchMoviesUseCase provideSearchMovies(MoviesRepository repo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideSearchMovies(repo));
  }
}
