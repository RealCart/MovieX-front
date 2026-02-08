package com.example.moviesearch.feature.auth
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.launch
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(onDone: () -> Unit, vm: AuthViewModel = hiltViewModel()) {
  val state by vm.state.collectAsState()
  val focus = LocalFocusManager.current
  val snackHost = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  LaunchedEffect(state.snack) { state.snack?.let { scope.launch { snackHost.showSnackbar(it) }; vm.consumeSnack() } }
  Scaffold(
    snackbarHost = { SnackbarHost(snackHost) },
    topBar = { TopAppBar(title = { Text(if (state.mode == AuthUiState.Mode.LOGIN) "Login" else "Register") }, navigationIcon = { IconButton(onClick = onDone) { Text("←") } }) }
  ) { padding ->
    Column(Modifier.padding(padding).fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
      Card(shape = RoundedCornerShape(26.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
          if (state.mode == AuthUiState.Mode.REGISTER) {
            OutlinedTextField(state.name, vm::setName, label = { Text("Name (optional)") }, singleLine = true, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth())
          }
          OutlinedTextField(state.email, vm::setEmail, label = { Text("Email") }, singleLine = true, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth())
          OutlinedTextField(state.password, vm::setPassword, label = { Text("Password") }, singleLine = true, visualTransformation = PasswordVisualTransformation(), shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth())
          state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
          Button(onClick = { focus.clearFocus(); vm.submit(onDone) }, enabled = !state.isLoading, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
            if (state.isLoading) { CircularProgressIndicator(strokeWidth = 2.dp, modifier = Modifier.size(18.dp)); Spacer(Modifier.width(10.dp)) }
            Text(if (state.mode == AuthUiState.Mode.LOGIN) "Login" else "Register")
          }
          TextButton(onClick = vm::toggleMode, modifier = Modifier.fillMaxWidth()) { Text(if (state.mode == AuthUiState.Mode.LOGIN) "Need an account? Register" else "Already have an account? Login") }
        }
      }
    }
  }
}
