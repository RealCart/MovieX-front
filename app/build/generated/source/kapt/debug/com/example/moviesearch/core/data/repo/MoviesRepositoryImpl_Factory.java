package com.example.moviesearch.core.data.repo;

import com.example.moviesearch.core.data.remote.ApiService;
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
public final class MoviesRepositoryImpl_Factory implements Factory<MoviesRepositoryImpl> {
  private final Provider<ApiService> apiProvider;

  public MoviesRepositoryImpl_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public MoviesRepositoryImpl get() {
    return newInstance(apiProvider.get());
  }

  public static MoviesRepositoryImpl_Factory create(Provider<ApiService> apiProvider) {
    return new MoviesRepositoryImpl_Factory(apiProvider);
  }

  public static MoviesRepositoryImpl newInstance(ApiService api) {
    return new MoviesRepositoryImpl(api);
  }
}
