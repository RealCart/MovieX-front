package com.example.moviesearch.core.domain.repo
import com.example.moviesearch.core.domain.model.AuthToken
interface AuthRepository {
  suspend fun register(email: String, password: String, name: String?): Result<Unit>
  suspend fun login(email: String, password: String): Result<AuthToken>
  suspend fun logout()
  suspend fun getToken(): String?
}
