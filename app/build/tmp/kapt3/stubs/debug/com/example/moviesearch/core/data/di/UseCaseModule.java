package com.example.moviesearch.core.data.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u000bH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\u0007\u00a8\u0006\u0013"}, d2 = {"Lcom/example/moviesearch/core/data/di/UseCaseModule;", "", "()V", "provideAddFavorite", "Lcom/example/moviesearch/core/domain/usecase/AddFavoriteUseCase;", "repo", "Lcom/example/moviesearch/core/domain/repo/FavoritesRepository;", "provideGetFavorites", "Lcom/example/moviesearch/core/domain/usecase/GetFavoritesUseCase;", "provideLogin", "Lcom/example/moviesearch/core/domain/usecase/LoginUseCase;", "Lcom/example/moviesearch/core/domain/repo/AuthRepository;", "provideRegister", "Lcom/example/moviesearch/core/domain/usecase/RegisterUseCase;", "provideRemoveFavorite", "Lcom/example/moviesearch/core/domain/usecase/RemoveFavoriteUseCase;", "provideSearchMovies", "Lcom/example/moviesearch/core/domain/usecase/SearchMoviesUseCase;", "Lcom/example/moviesearch/core/domain/repo/MoviesRepository;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class UseCaseModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.example.moviesearch.core.data.di.UseCaseModule INSTANCE = null;
    
    private UseCaseModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.moviesearch.core.domain.usecase.SearchMoviesUseCase provideSearchMovies(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.repo.MoviesRepository repo) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.moviesearch.core.domain.usecase.GetFavoritesUseCase provideGetFavorites(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.repo.FavoritesRepository repo) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.moviesearch.core.domain.usecase.AddFavoriteUseCase provideAddFavorite(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.repo.FavoritesRepository repo) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.moviesearch.core.domain.usecase.RemoveFavoriteUseCase provideRemoveFavorite(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.repo.FavoritesRepository repo) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.moviesearch.core.domain.usecase.LoginUseCase provideLogin(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.repo.AuthRepository repo) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.example.moviesearch.core.domain.usecase.RegisterUseCase provideRegister(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.repo.AuthRepository repo) {
        return null;
    }
}