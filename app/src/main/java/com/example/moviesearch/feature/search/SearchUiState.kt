package com.example.moviesearch.feature.search
import com.example.moviesearch.core.domain.model.Movie
data class SearchUiState(val query: String = "", val isLoading: Boolean = false, val movies: List<Movie> = emptyList(), val error: String? = null, val snack: String? = null)
