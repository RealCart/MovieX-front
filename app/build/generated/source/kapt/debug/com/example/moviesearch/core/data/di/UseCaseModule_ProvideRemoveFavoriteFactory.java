package com.example.moviesearch.core.data.di;

import com.example.moviesearch.core.domain.repo.FavoritesRepository;
import com.example.moviesearch.core.domain.usecase.RemoveFavoriteUseCase;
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
public final class UseCaseModule_ProvideRemoveFavoriteFactory implements Factory<RemoveFavoriteUseCase> {
  private final Provider<FavoritesRepository> repoProvider;

  public UseCaseModule_ProvideRemoveFavoriteFactory(Provider<FavoritesRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public RemoveFavoriteUseCase get() {
    return provideRemoveFavorite(repoProvider.get());
  }

  public static UseCaseModule_ProvideRemoveFavoriteFactory create(
      Provider<FavoritesRepository> repoProvider) {
    return new UseCaseModule_ProvideRemoveFavoriteFactory(repoProvider);
  }

  public static RemoveFavoriteUseCase provideRemoveFavorite(FavoritesRepository repo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideRemoveFavorite(repo));
  }
}
