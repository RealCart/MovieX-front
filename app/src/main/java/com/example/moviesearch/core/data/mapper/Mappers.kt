package com.example.moviesearch.core.data.mapper
import com.example.moviesearch.core.data.remote.dto.FavoriteItemDto
import com.example.moviesearch.core.data.remote.dto.MovieDto
import com.example.moviesearch.core.domain.model.*
fun MovieDto.toDomain(): Movie {
  val p = when (provider.lowercase()) { "tmdb" -> Provider.TMDB; "omdb" -> Provider.OMDB; else -> Provider.GHIBLI }
  return Movie(p, externalId, title, year, posterUrl, overview)
}
fun FavoriteItemDto.toDomain(): Favorite {
  val p = provider?.lowercase()?.let { when (it) { "tmdb" -> Provider.TMDB; "omdb" -> Provider.OMDB; else -> Provider.GHIBLI } }
  val t = if (type.lowercase() == "local") FavoriteType.LOCAL else FavoriteType.EXTERNAL
  return Favorite(t, title, year, posterUrl, p, externalId)
}
