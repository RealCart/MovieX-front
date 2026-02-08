package com.example.moviesearch.feature.auth;

import com.example.moviesearch.core.domain.usecase.LoginUseCase;
import com.example.moviesearch.core.domain.usecase.RegisterUseCase;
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
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<LoginUseCase> loginProvider;

  private final Provider<RegisterUseCase> registerProvider;

  public AuthViewModel_Factory(Provider<LoginUseCase> loginProvider,
      Provider<RegisterUseCase> registerProvider) {
    this.loginProvider = loginProvider;
    this.registerProvider = registerProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(loginProvider.get(), registerProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<LoginUseCase> loginProvider,
      Provider<RegisterUseCase> registerProvider) {
    return new AuthViewModel_Factory(loginProvider, registerProvider);
  }

  public static AuthViewModel newInstance(LoginUseCase login, RegisterUseCase register) {
    return new AuthViewModel(login, register);
  }
}
