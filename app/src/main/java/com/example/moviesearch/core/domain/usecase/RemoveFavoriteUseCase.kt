package com.example.moviesearch.core.domain.usecase
import com.example.moviesearch.core.domain.repo.FavoritesRepository
class RemoveFavoriteUseCase(private val repo: FavoritesRepository) { suspend operator fun invoke(provider: String, externalId: String) = repo.removeExternal(provider, externalId) }
