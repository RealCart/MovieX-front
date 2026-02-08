package com.example.moviesearch.core.domain.model
data class Favorite(
  val type: FavoriteType,
  val title: String,
  val year: Int?,
  val posterUrl: String,
  val provider: Provider?,
  val externalId: String?
)
enum class FavoriteType { LOCAL, EXTERNAL }
