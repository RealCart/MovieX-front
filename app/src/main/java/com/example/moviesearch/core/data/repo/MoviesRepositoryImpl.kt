package com.example.moviesearch.core.data.repo
import com.example.moviesearch.core.data.mapper.toDomain
import com.example.moviesearch.core.data.remote.ApiService
import com.example.moviesearch.core.domain.repo.MoviesRepository
import javax.inject.Inject
import javax.inject.Singleton
@Singleton
class MoviesRepositoryImpl @Inject constructor(private val api: ApiService) : MoviesRepository {
  override suspend fun searchMovies(query: String) = runCatching { api.searchExternal(query).results.map { it.toDomain() } }
}
