package com.example.moviesearch.feature.favorites;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0016\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0016"}, d2 = {"Lcom/example/moviesearch/feature/favorites/FavoritesViewModel;", "Landroidx/lifecycle/ViewModel;", "getFavorites", "Lcom/example/moviesearch/core/domain/usecase/GetFavoritesUseCase;", "removeFavorite", "Lcom/example/moviesearch/core/domain/usecase/RemoveFavoriteUseCase;", "(Lcom/example/moviesearch/core/domain/usecase/GetFavoritesUseCase;Lcom/example/moviesearch/core/domain/usecase/RemoveFavoriteUseCase;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/moviesearch/feature/favorites/FavoritesUiState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "consumeSnack", "", "load", "remove", "provider", "Lcom/example/moviesearch/core/domain/model/Provider;", "externalId", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class FavoritesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.domain.usecase.GetFavoritesUseCase getFavorites = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.domain.usecase.RemoveFavoriteUseCase removeFavorite = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.moviesearch.feature.favorites.FavoritesUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.moviesearch.feature.favorites.FavoritesUiState> state = null;
    
    @javax.inject.Inject()
    public FavoritesViewModel(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.usecase.GetFavoritesUseCase getFavorites, @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.usecase.RemoveFavoriteUseCase removeFavorite) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.moviesearch.feature.favorites.FavoritesUiState> getState() {
        return null;
    }
    
    public final void load() {
    }
    
    public final void remove(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.model.Provider provider, @org.jetbrains.annotations.NotNull()
    java.lang.String externalId) {
    }
    
    public final void consumeSnack() {
    }
}