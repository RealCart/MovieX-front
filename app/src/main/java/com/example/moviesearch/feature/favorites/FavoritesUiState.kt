package com.example.moviesearch.feature.favorites

import com.example.moviesearch.core.domain.model.Favorite

data class FavoritesUiState(val isLoading: Boolean = false, val items: List<Favorite> = emptyList(), val error: String? = null, val snack: String? = null)
