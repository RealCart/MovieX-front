package com.example.moviesearch.core.data.repo;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0082@\u00a2\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\bH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0010J,\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u001a"}, d2 = {"Lcom/example/moviesearch/core/data/repo/FavoritesRepositoryImpl;", "Lcom/example/moviesearch/core/domain/repo/FavoritesRepository;", "api", "Lcom/example/moviesearch/core/data/remote/ApiService;", "auth", "Lcom/example/moviesearch/core/domain/repo/AuthRepository;", "(Lcom/example/moviesearch/core/data/remote/ApiService;Lcom/example/moviesearch/core/domain/repo/AuthRepository;)V", "addExternal", "Lkotlin/Result;", "", "movie", "Lcom/example/moviesearch/core/domain/model/Movie;", "addExternal-gIAlu-s", "(Lcom/example/moviesearch/core/domain/model/Movie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bearer", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "", "Lcom/example/moviesearch/core/domain/model/Favorite;", "getFavorites-IoAF18A", "removeExternal", "provider", "externalId", "removeExternal-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class FavoritesRepositoryImpl implements com.example.moviesearch.core.domain.repo.FavoritesRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.data.remote.ApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.domain.repo.AuthRepository auth = null;
    
    @javax.inject.Inject()
    public FavoritesRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.remote.ApiService api, @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.repo.AuthRepository auth) {
        super();
    }
    
    private final java.lang.Object bearer(kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
}