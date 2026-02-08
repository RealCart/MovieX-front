package com.example.moviesearch.core.data.remote.dto
import kotlinx.serialization.Serializable
@Serializable data class FavoritesResponseDto(val favorites: List<FavoriteItemDto>)
@Serializable data class FavoriteItemDto(
  val type: String,
  val movieId: String? = null,
  val title: String,
  val year: Int? = null,
  val posterUrl: String = "",
  val provider: String? = null,
  val externalId: String? = null
)
@Serializable data class AddExternalFavoriteRequestDto(
  val provider: String,
  val externalId: String,
  val title: String,
  val year: Int? = null,
  val posterUrl: String? = null
)
@Serializable data class RemoveFavoriteRequestDto(
  val provider: String? = null,
  val externalId: String? = null,
  val movieId: String? = null
)
