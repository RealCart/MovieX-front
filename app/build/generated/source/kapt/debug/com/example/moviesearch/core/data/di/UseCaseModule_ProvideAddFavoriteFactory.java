package com.example.moviesearch.core.data.di;

import com.example.moviesearch.core.domain.repo.FavoritesRepository;
import com.example.moviesearch.core.domain.usecase.AddFavoriteUseCase;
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
public final class UseCaseModule_ProvideAddFavoriteFactory implements Factory<AddFavoriteUseCase> {
  private final Provider<FavoritesRepository> repoProvider;

  public UseCaseModule_ProvideAddFavoriteFactory(Provider<FavoritesRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public AddFavoriteUseCase get() {
    return provideAddFavorite(repoProvider.get());
  }

  public static UseCaseModule_ProvideAddFavoriteFactory create(
      Provider<FavoritesRepository> repoProvider) {
    return new UseCaseModule_ProvideAddFavoriteFactory(repoProvider);
  }

  public static AddFavoriteUseCase provideAddFavorite(FavoritesRepository repo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideAddFavorite(repo));
  }
}
