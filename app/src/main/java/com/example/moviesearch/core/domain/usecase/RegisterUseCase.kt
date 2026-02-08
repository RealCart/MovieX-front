package com.example.moviesearch.core.domain.usecase
import com.example.moviesearch.core.domain.repo.AuthRepository
class RegisterUseCase(private val repo: AuthRepository) { suspend operator fun invoke(email: String, password: String, name: String?) = repo.register(email, password, name) }
