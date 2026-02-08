package com.example.moviesearch.feature.favorites

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.moviesearch.core.domain.model.Favorite
import com.example.moviesearch.core.domain.model.Provider
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun FavoritesScreen(
  onBack: () -> Unit,
  onOpenAuth: () -> Unit,
  vm: FavoritesViewModel = hiltViewModel()
) {
  val state by vm.state.collectAsState()
  val snackHost = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  LaunchedEffect(Unit) { vm.load() }
  LaunchedEffect(state.snack) {
    state.snack?.let { scope.launch { snackHost.showSnackbar(it) } }
    vm.consumeSnack()
  }

  Scaffold(
    snackbarHost = { SnackbarHost(snackHost) },
    topBar = {
      TopAppBar(
        title = { Text("Favorites") },
        navigationIcon = { IconButton(onClick = onBack) { Text("←") } },
        actions = { TextButton(onClick = onOpenAuth) { Text("Login") } }
      )
    }
  ) { padding ->
    Box(Modifier.padding(padding).fillMaxSize().padding(16.dp)) {

      AnimatedContent(
        targetState = Pair(state.isLoading, state.error),
        transitionSpec = {
          fadeIn(tween(180)) togetherWith fadeOut(tween(120))
        },
        label = "fav"
      ) { (loading, error) ->
        when {
          loading -> CircularProgressIndicator()
          error != null -> Card(shape = RoundedCornerShape(22.dp)) {
            Column(Modifier.padding(16.dp)) {
              Text("Login required", style = MaterialTheme.typography.titleLarge)
              Spacer(Modifier.height(6.dp))
              Text(error, color = MaterialTheme.colorScheme.onSurfaceVariant)
              Spacer(Modifier.height(12.dp))
              Button(onClick = onOpenAuth) { Text("Open Auth") }
            }
          }
          state.items.isEmpty() -> Text("No favorites yet. Add ★ from Search.")
          else -> FavList(state.items, vm::remove)
        }
      }
    }
  }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun FavList(items: List<Favorite>, onRemove: (Provider, String) -> Unit) {
  LazyColumn(
    verticalArrangement = Arrangement.spacedBy(10.dp),
    contentPadding = PaddingValues(bottom = 18.dp)
  ) {
    items(items, key = { (it.provider?.name ?: "x") + (it.externalId ?: it.title) }) { fav ->
      Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.animateItemPlacement()) {
        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
          AsyncImage(model = fav.posterUrl, contentDescription = fav.title, modifier = Modifier.size(72.dp))
          Column(Modifier.weight(1f)) {
            Text(fav.title, style = MaterialTheme.typography.titleMedium)
            Text(
              "${fav.provider?.name?.lowercase() ?: "local"} • ${fav.year ?: "—"}",
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
          if (fav.provider != null && fav.externalId != null) {
            FilledTonalButton(
              onClick = { onRemove(fav.provider, fav.externalId) },
              shape = RoundedCornerShape(16.dp)
            ) { Text("✕") }
          }
        }
      }
    }
  }
}