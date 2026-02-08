package com.example.moviesearch.feature.auth

data class AuthUiState(val mode: Mode = Mode.LOGIN, val email: String = "", val password: String = "", val name: String = "", val isLoading: Boolean = false, val error: String? = null, val snack: String? = null) { enum class Mode { LOGIN, REGISTER } }
