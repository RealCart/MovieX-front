package com.example.moviesearch.core.domain.usecase
import com.example.moviesearch.core.domain.repo.AuthRepository
class LoginUseCase(private val repo: AuthRepository) { suspend operator fun invoke(email: String, password: String) = repo.login(email, password) }
