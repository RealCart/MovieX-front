package com.example.moviesearch.core.data.remote.dto
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable data class ExternalSearchResponseDto(val query: String, val results: List<MovieDto>)
@Serializable data class MovieDto(
  val provider: String,
  @SerialName("externalId") val externalId: String,
  val title: String,
  val year: Int? = null,
  val posterUrl: String = "",
  val overview: String = ""
)
