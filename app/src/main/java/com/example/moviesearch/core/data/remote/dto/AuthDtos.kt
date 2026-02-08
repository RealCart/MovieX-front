package com.example.moviesearch.core.data.remote.dto
import kotlinx.serialization.Serializable
@Serializable data class RegisterRequestDto(val email: String, val password: String, val name: String? = null)
@Serializable data class LoginRequestDto(val email: String, val password: String)
@Serializable data class LoginResponseDto(val token: String)
