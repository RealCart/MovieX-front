package com.example.moviesearch.feature.search
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviesearch.core.domain.model.Movie
import com.example.moviesearch.core.domain.usecase.AddFavoriteUseCase
import com.example.moviesearch.core.domain.usecase.SearchMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import javax.inject.Inject
@HiltViewModel
class SearchViewModel @Inject constructor(private val searchMovies: SearchMoviesUseCase, private val addFavorite: AddFavoriteUseCase) : ViewModel() {
  private val _state = MutableStateFlow(SearchUiState())
  val state = _state.asStateFlow()
  private var job: Job? = null
  fun onQueryChange(q: String) { _state.update { it.copy(query = q, error = null) }; job?.cancel(); val qq = q.trim(); if (qq.length < 2) return; job = viewModelScope.launch { delay(350); searchNow() } }
  fun searchNow() { val q = state.value.query.trim(); if (q.isEmpty()) return; viewModelScope.launch { _state.update { it.copy(isLoading = true, error = null) }; val res = searchMovies(q); _state.update { if (res.isSuccess) it.copy(isLoading = false, movies = res.getOrDefault(emptyList())) else it.copy(isLoading = false, error = res.exceptionOrNull()?.message ?: "Search failed") } } }
  fun addToFavorites(movie: Movie) { viewModelScope.launch { val res = addFavorite(movie); _state.update { it.copy(snack = if (res.isSuccess) "Added to favorites" else "Login required") } } }
  fun consumeSnack() { _state.update { it.copy(snack = null) } }
}
