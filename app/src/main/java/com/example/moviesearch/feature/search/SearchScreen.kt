package com.example.moviesearch.feature.search

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.moviesearch.core.domain.model.Movie
import com.example.moviesearch.core.ui.components.MovieListSkeleton
import kotlinx.coroutines.launch
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun SearchScreen(onOpenAuth: () -> Unit, onOpenFavorites: () -> Unit, vm: SearchViewModel = hiltViewModel()) {
  val state by vm.state.collectAsState()
  val focus = LocalFocusManager.current
  val snackHost = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  LaunchedEffect(state.snack) { state.snack?.let { scope.launch { snackHost.showSnackbar(it) }; vm.consumeSnack() } }
  Scaffold(
    snackbarHost = { SnackbarHost(snackHost) },
    topBar = { LargeTopAppBar(title = { Text("Movie Search") }, actions = { IconButton(onClick = onOpenFavorites) { Text("★") }; TextButton(onClick = onOpenAuth) { Text("Login") } }) }
  ) { padding ->
    Column(Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
      OutlinedTextField(
        value = state.query,
        onValueChange = vm::onQueryChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(18.dp),
        placeholder = { Text("Search movies…") },
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focus.clearFocus(); vm.searchNow() }),
        trailingIcon = { TextButton(onClick = { focus.clearFocus(); vm.searchNow() }) { Text("Search") } }
      )
      Spacer(Modifier.height(12.dp))
      AnimatedContent(
        targetState = Triple(state.isLoading, state.error, state.movies),
        transitionSpec = {
          fadeIn(tween(180)) togetherWith fadeOut(tween(120))
        },
        label = "content"
      ) { (loading, error, movies) ->
        when {
          loading -> MovieListSkeleton()
          error != null -> Text(error)
          movies.isEmpty() -> Column(
            Modifier.fillMaxWidth().padding(top = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) { Text("Type 2+ letters to search.") }
          else -> MoviesList(movies, vm::addToFavorites)
        }
      }
    }
  }
}
@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun MoviesList(items: List<Movie>, onFav: (Movie) -> Unit) {
  LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 18.dp)) {
    items(items, key = { it.provider.name + it.externalId }) { movie ->
      Card(shape = RoundedCornerShape(22.dp), modifier = Modifier.animateItemPlacement()) {
        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
          AsyncImage(model = movie.posterUrl, contentDescription = movie.title, modifier = Modifier.size(78.dp).clip(RoundedCornerShape(18.dp)))
          Column(Modifier.weight(1f)) { Text(movie.title, style = MaterialTheme.typography.titleMedium); Text("${movie.provider.name.lowercase()} • ${movie.year ?: "—"}", color = MaterialTheme.colorScheme.onSurfaceVariant) }
          FilledTonalButton(onClick = { onFav(movie) }, shape = RoundedCornerShape(16.dp)) { Text("★") }
        }
      }
    }
  }
}
