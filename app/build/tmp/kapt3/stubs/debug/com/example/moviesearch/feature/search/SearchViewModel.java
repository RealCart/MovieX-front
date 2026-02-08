package com.example.moviesearch.feature.search;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0011R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2 = {"Lcom/example/moviesearch/feature/search/SearchViewModel;", "Landroidx/lifecycle/ViewModel;", "searchMovies", "Lcom/example/moviesearch/core/domain/usecase/SearchMoviesUseCase;", "addFavorite", "Lcom/example/moviesearch/core/domain/usecase/AddFavoriteUseCase;", "(Lcom/example/moviesearch/core/domain/usecase/SearchMoviesUseCase;Lcom/example/moviesearch/core/domain/usecase/AddFavoriteUseCase;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/example/moviesearch/feature/search/SearchUiState;", "job", "Lkotlinx/coroutines/Job;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "addToFavorites", "", "movie", "Lcom/example/moviesearch/core/domain/model/Movie;", "consumeSnack", "onQueryChange", "q", "", "searchNow", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SearchViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.domain.usecase.SearchMoviesUseCase searchMovies = null;
    @org.jetbrains.annotations.NotNull()
    private final com.example.moviesearch.core.domain.usecase.AddFavoriteUseCase addFavorite = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.example.moviesearch.feature.search.SearchUiState> _state = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.example.moviesearch.feature.search.SearchUiState> state = null;
    @org.jetbrains.annotations.Nullable()
    private kotlinx.coroutines.Job job;
    
    @javax.inject.Inject()
    public SearchViewModel(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.usecase.SearchMoviesUseCase searchMovies, @org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.usecase.AddFavoriteUseCase addFavorite) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.example.moviesearch.feature.search.SearchUiState> getState() {
        return null;
    }
    
    public final void onQueryChange(@org.jetbrains.annotations.NotNull()
    java.lang.String q) {
    }
    
    public final void searchNow() {
    }
    
    public final void addToFavorites(@org.jetbrains.annotations.NotNull()
    com.example.moviesearch.core.domain.model.Movie movie) {
    }
    
    public final void consumeSnack() {
    }
}