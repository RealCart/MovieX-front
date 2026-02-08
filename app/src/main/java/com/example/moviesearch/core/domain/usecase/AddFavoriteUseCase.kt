package com.example.moviesearch.core.domain.usecase
import com.example.moviesearch.core.domain.model.Movie
import com.example.moviesearch.core.domain.repo.FavoritesRepository
class AddFavoriteUseCase(private val repo: FavoritesRepository) { suspend operator fun invoke(movie: Movie) = repo.addExternal(movie) }
