package com.example.moviesearch.core.data.repo;

import com.example.moviesearch.core.data.remote.ApiService;
import com.example.moviesearch.core.domain.repo.AuthRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class FavoritesRepositoryImpl_Factory implements Factory<FavoritesRepositoryImpl> {
  private final Provider<ApiService> apiProvider;

  private final Provider<AuthRepository> authProvider;

  public FavoritesRepositoryImpl_Factory(Provider<ApiService> apiProvider,
      Provider<AuthRepository> authProvider) {
    this.apiProvider = apiProvider;
    this.authProvider = authProvider;
  }

  @Override
  public FavoritesRepositoryImpl get() {
    return newInstance(apiProvider.get(), authProvider.get());
  }

  public static FavoritesRepositoryImpl_Factory create(Provider<ApiService> apiProvider,
      Provider<AuthRepository> authProvider) {
    return new FavoritesRepositoryImpl_Factory(apiProvider, authProvider);
  }

  public static FavoritesRepositoryImpl newInstance(ApiService api, AuthRepository auth) {
    return new FavoritesRepositoryImpl(api, auth);
  }
}
