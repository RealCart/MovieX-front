package com.example.moviesearch.core.data.repo
import com.example.moviesearch.core.data.local.TokenStore
import com.example.moviesearch.core.data.remote.ApiService
import com.example.moviesearch.core.data.remote.dto.LoginRequestDto
import com.example.moviesearch.core.data.remote.dto.RegisterRequestDto
import com.example.moviesearch.core.domain.model.AuthToken
import com.example.moviesearch.core.domain.repo.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton
@Singleton
class AuthRepositoryImpl @Inject constructor(private val api: ApiService, private val store: TokenStore) : AuthRepository {
  override suspend fun register(email: String, password: String, name: String?) = runCatching { api.register(RegisterRequestDto(email, password, name)) }
  override suspend fun login(email: String, password: String) = runCatching {
    val res = api.login(LoginRequestDto(email, password)); store.save(res.token); AuthToken(res.token)
  }
  override suspend fun logout() { store.clear() }
  override suspend fun getToken(): String? = store.read()
}
