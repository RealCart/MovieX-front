package com.example.moviesearch.core.data.remote
import com.example.moviesearch.core.data.remote.dto.*
import retrofit2.http.*
interface ApiService {
  @GET("api/external/movies/search") suspend fun searchExternal(@Query("q") q: String): ExternalSearchResponseDto
  @POST("api/auth/register") suspend fun register(@Body body: RegisterRequestDto)
  @POST("api/auth/login") suspend fun login(@Body body: LoginRequestDto): LoginResponseDto
  @GET("api/favorites") suspend fun getFavorites(@Header("Authorization") bearer: String): FavoritesResponseDto
  @POST("api/favorites/external") suspend fun addExternalFavorite(@Header("Authorization") bearer: String, @Body body: AddExternalFavoriteRequestDto)
  @HTTP(method = "DELETE", path = "api/favorites", hasBody = true) suspend fun removeFavorite(@Header("Authorization") bearer: String, @Body body: RemoveFavoriteRequestDto)
}
