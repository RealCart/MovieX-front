package com.example.moviesearch.core.data.di;

import com.example.moviesearch.core.domain.repo.FavoritesRepository;
import com.example.moviesearch.core.domain.usecase.GetFavoritesUseCase;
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
public final class UseCaseModule_ProvideGetFavoritesFactory implements Factory<GetFavoritesUseCase> {
  private final Provider<FavoritesRepository> repoProvider;

  public UseCaseModule_ProvideGetFavoritesFactory(Provider<FavoritesRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public GetFavoritesUseCase get() {
    return provideGetFavorites(repoProvider.get());
  }

  public static UseCaseModule_ProvideGetFavoritesFactory create(
      Provider<FavoritesRepository> repoProvider) {
    return new UseCaseModule_ProvideGetFavoritesFactory(repoProvider);
  }

  public static GetFavoritesUseCase provideGetFavorites(FavoritesRepository repo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideGetFavorites(repo));
  }
}
