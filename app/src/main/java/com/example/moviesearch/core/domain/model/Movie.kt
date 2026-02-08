package com.example.moviesearch.core.domain.model
data class Movie(
  val provider: Provider,
  val externalId: String,
  val title: String,
  val year: Int?,
  val posterUrl: String,
  val overview: String
)
enum class Provider { TMDB, OMDB, GHIBLI }
