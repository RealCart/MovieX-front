package com.example.moviesearch.core.data.repo;

import com.example.moviesearch.core.data.local.TokenStore;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<ApiService> apiProvider;

  private final Provider<TokenStore> storeProvider;

  public AuthRepositoryImpl_Factory(Provider<ApiService> apiProvider,
      Provider<TokenStore> storeProvider) {
    this.apiProvider = apiProvider;
    this.storeProvider = storeProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(apiProvider.get(), storeProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(Provider<ApiService> apiProvider,
      Provider<TokenStore> storeProvider) {
    return new AuthRepositoryImpl_Factory(apiProvider, storeProvider);
  }

  public static AuthRepositoryImpl newInstance(ApiService api, TokenStore store) {
    return new AuthRepositoryImpl(api, store);
  }
}
