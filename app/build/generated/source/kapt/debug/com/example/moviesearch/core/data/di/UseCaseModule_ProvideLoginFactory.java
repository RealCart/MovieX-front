package com.example.moviesearch.core.data.di;

import com.example.moviesearch.core.domain.repo.AuthRepository;
import com.example.moviesearch.core.domain.usecase.LoginUseCase;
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
public final class UseCaseModule_ProvideLoginFactory implements Factory<LoginUseCase> {
  private final Provider<AuthRepository> repoProvider;

  public UseCaseModule_ProvideLoginFactory(Provider<AuthRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public LoginUseCase get() {
    return provideLogin(repoProvider.get());
  }

  public static UseCaseModule_ProvideLoginFactory create(Provider<AuthRepository> repoProvider) {
    return new UseCaseModule_ProvideLoginFactory(repoProvider);
  }

  public static LoginUseCase provideLogin(AuthRepository repo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideLogin(repo));
  }
}
