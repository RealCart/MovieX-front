package com.example.moviesearch.feature.favorites
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviesearch.core.domain.model.Provider
import com.example.moviesearch.core.domain.usecase.GetFavoritesUseCase
import com.example.moviesearch.core.domain.usecase.RemoveFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class FavoritesViewModel @Inject constructor(private val getFavorites: GetFavoritesUseCase, private val removeFavorite: RemoveFavoriteUseCase) : ViewModel() {
  private val _state = MutableStateFlow(FavoritesUiState())
  val state = _state.asStateFlow()
  fun load() {
    viewModelScope.launch {
      _state.update { it.copy(isLoading = true, error = null) }
      val res = getFavorites()
      _state.update { if (res.isSuccess) it.copy(isLoading = false, items = res.getOrDefault(emptyList())) else it.copy(isLoading = false, error = res.exceptionOrNull()?.message ?: "Login required") }
    }
  }
  fun remove(provider: Provider, externalId: String) {
    viewModelScope.launch {
      val res = removeFavorite(provider.name.lowercase(), externalId)
      _state.update { if (res.isSuccess) it.copy(items = it.items.filterNot { f -> f.provider == provider && f.externalId == externalId }, snack = "Removed") else it.copy(snack = "Failed") }
    }
  }
  fun consumeSnack() = _state.update { it.copy(snack = null) }
}
