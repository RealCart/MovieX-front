package com.example.moviesearch.core.data.di;

import com.example.moviesearch.core.domain.repo.AuthRepository;
import com.example.moviesearch.core.domain.usecase.RegisterUseCase;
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
public final class UseCaseModule_ProvideRegisterFactory implements Factory<RegisterUseCase> {
  private final Provider<AuthRepository> repoProvider;

  public UseCaseModule_ProvideRegisterFactory(Provider<AuthRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public RegisterUseCase get() {
    return provideRegister(repoProvider.get());
  }

  public static UseCaseModule_ProvideRegisterFactory create(Provider<AuthRepository> repoProvider) {
    return new UseCaseModule_ProvideRegisterFactory(repoProvider);
  }

  public static RegisterUseCase provideRegister(AuthRepository repo) {
    return Preconditions.checkNotNullFromProvides(UseCaseModule.INSTANCE.provideRegister(repo));
  }
}
