package com.example.moviesearch.core.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00a2\u0006\u0002\u0010\bJ\u0018\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u0006\u001a\u00020\u000eH\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u0012J\"\u0010\u0013\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/example/moviesearch/core/data/remote/ApiService;", "", "addExternalFavorite", "", "bearer", "", "body", "Lcom/example/moviesearch/core/data/remote/dto/AddExternalFavoriteRequestDto;", "(Ljava/lang/String;Lcom/example/moviesearch/core/data/remote/dto/AddExternalFavoriteRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFavorites", "Lcom/example/moviesearch/core/data/remote/dto/FavoritesResponseDto;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/example/moviesearch/core/data/remote/dto/LoginResponseDto;", "Lcom/example/moviesearch/core/data/remote/dto/LoginRequestDto;", "(Lcom/example/moviesearch/core/data/remote/dto/LoginRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/example/moviesearch/core/data/remote/dto/RegisterRequestDto;", "(Lcom/example/moviesearch/core/data/remote/dto/RegisterRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFavorite", "Lcom/example/moviesearch/core/data/remote/dto/RemoveFavoriteRequestDto;", "(Ljava/lang/String;Lcom/example/moviesearch/core/data/remote/dto/RemoveFavoriteRequestDto;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchExternal", "Lcom/example/moviesearch/core/data/remote/dto/ExternalSearchResponseDto;", "q", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.GET(value = "api/external/movies/search")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object searchExternal(@retrofit2.http.Query(value = "q")
    @org.jetbrains.annotations.NotNull()
    java.lang.String q, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.moviesearch.core.data.remote.dto.ExternalSearchResponseDto> $completion);
    
    @retrofit2.http.POST(value = "api/auth/register")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.remote.dto.RegisterRequestDto body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @retrofit2.http.POST(value = "api/auth/login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.remote.dto.LoginRequestDto body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.moviesearch.core.data.remote.dto.LoginResponseDto> $completion);
    
    @retrofit2.http.GET(value = "api/favorites")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getFavorites(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearer, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.example.moviesearch.core.data.remote.dto.FavoritesResponseDto> $completion);
    
    @retrofit2.http.POST(value = "api/favorites/external")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addExternalFavorite(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearer, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.remote.dto.AddExternalFavoriteRequestDto body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @retrofit2.http.HTTP(method = "DELETE", path = "api/favorites", hasBody = true)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object removeFavorite(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String bearer, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.data.remote.dto.RemoveFavoriteRequestDto body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
}