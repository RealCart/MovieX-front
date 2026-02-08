package com.example.moviesearch.core.domain.usecase
import com.example.moviesearch.core.domain.repo.FavoritesRepository
class GetFavoritesUseCase(private val repo: FavoritesRepository) { suspend operator fun invoke() = repo.getFavorites() }
