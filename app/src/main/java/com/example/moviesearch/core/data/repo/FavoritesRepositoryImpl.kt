package com.example.moviesearch.core.data.repo
import com.example.moviesearch.core.data.mapper.toDomain
import com.example.moviesearch.core.data.remote.ApiService
import com.example.moviesearch.core.data.remote.dto.AddExternalFavoriteRequestDto
import com.example.moviesearch.core.data.remote.dto.RemoveFavoriteRequestDto
import com.example.moviesearch.core.domain.model.Movie
import com.example.moviesearch.core.domain.repo.AuthRepository
import com.example.moviesearch.core.domain.repo.FavoritesRepository
import javax.inject.Inject
import javax.inject.Singleton
@Singleton
class FavoritesRepositoryImpl @Inject constructor(private val api: ApiService, private val auth: AuthRepository) : FavoritesRepository {
  private suspend fun bearer(): String = "Bearer ${auth.getToken() ?: error("No token")}"
  override suspend fun getFavorites() = runCatching { api.getFavorites(bearer()).favorites.map { it.toDomain() } }
  override suspend fun addExternal(movie: Movie) = runCatching {
    api.addExternalFavorite(bearer(), AddExternalFavoriteRequestDto(movie.provider.name.lowercase(), movie.externalId, movie.title, movie.year, movie.posterUrl))
  }
  override suspend fun removeExternal(provider: String, externalId: String) = runCatching { api.removeFavorite(bearer(), RemoveFavoriteRequestDto(provider, externalId, null)) }
}
