package com.example.moviesearch.core.data.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\'\u00a8\u0006\r"}, d2 = {"Lcom/example/moviesearch/core/data/di/RepoModule;", "", "()V", "bindAuthRepo", "Lcom/example/moviesearch/core/domain/repo/AuthRepository;", "impl", "Lcom/example/moviesearch/core/data/repo/AuthRepositoryImpl;", "bindFavRepo", "Lcom/example/moviesearch/core/domain/repo/FavoritesRepository;", "Lcom/example/moviesearch/core/data/repo/FavoritesRepositoryImpl;", "bindMoviesRepo", "Lcom/example/moviesearch/core/domain/repo/MoviesRepository;", "Lcom/example/moviesearch/core/data/repo/MoviesRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepoModule {
    
    public RepoModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.moviesearch.core.domain.repo.AuthRepository bindAuthRepo(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.repo.AuthRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.moviesearch.core.domain.repo.MoviesRepository bindMoviesRepo(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.repo.MoviesRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.example.moviesearch.core.domain.repo.FavoritesRepository bindFavRepo(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.repo.FavoritesRepositoryImpl impl);
}