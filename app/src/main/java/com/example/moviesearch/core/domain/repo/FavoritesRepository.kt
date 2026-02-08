package com.example.moviesearch.core.domain.repo
import com.example.moviesearch.core.domain.model.Favorite
import com.example.moviesearch.core.domain.model.Movie
interface FavoritesRepository {
  suspend fun getFavorites(): Result<List<Favorite>>
  suspend fun addExternal(movie: Movie): Result<Unit>
  suspend fun removeExternal(provider: String, externalId: String): Result<Unit>
}
