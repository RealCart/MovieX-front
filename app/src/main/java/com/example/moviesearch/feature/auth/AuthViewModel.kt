package com.example.moviesearch.feature.auth
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moviesearch.core.domain.usecase.LoginUseCase
import com.example.moviesearch.core.domain.usecase.RegisterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class AuthViewModel @Inject constructor(private val login: LoginUseCase, private val register: RegisterUseCase) : ViewModel() {
  private val _state = MutableStateFlow(AuthUiState())
  val state = _state.asStateFlow()
  fun toggleMode() = _state.update { it.copy(mode = if (it.mode == AuthUiState.Mode.LOGIN) AuthUiState.Mode.REGISTER else AuthUiState.Mode.LOGIN, error = null) }
  fun setEmail(v: String) = _state.update { it.copy(email = v, error = null) }
  fun setPassword(v: String) = _state.update { it.copy(password = v, error = null) }
  fun setName(v: String) = _state.update { it.copy(name = v, error = null) }
  fun submit(onDone: () -> Unit) {
    val s = state.value
    if (s.email.isBlank() || s.password.length < 6) { _state.update { it.copy(error = "Enter email and password (6+)") }; return }
    viewModelScope.launch {
      _state.update { it.copy(isLoading = true, error = null) }
      val res = if (s.mode == AuthUiState.Mode.LOGIN) login(s.email.trim(), s.password) else register(s.email.trim(), s.password, s.name.ifBlank { null })
      _state.update { it.copy(isLoading = false) }
      if (res.isSuccess) { _state.update { it.copy(snack = "Done") }; onDone() } else _state.update { it.copy(error = res.exceptionOrNull()?.message ?: "Auth failed") }
    }
  }
  fun consumeSnack() = _state.update { it.copy(snack = null) }
}
