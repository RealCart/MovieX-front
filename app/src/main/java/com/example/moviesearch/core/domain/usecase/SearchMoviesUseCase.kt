package com.example.moviesearch.core.domain.usecase
import com.example.moviesearch.core.domain.repo.MoviesRepository
class SearchMoviesUseCase(private val repo: MoviesRepository) { suspend operator fun invoke(query: String) = repo.searchMovies(query) }
