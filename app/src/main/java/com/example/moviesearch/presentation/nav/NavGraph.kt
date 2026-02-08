package com.example.moviesearch.presentation.nav
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.moviesearch.feature.auth.AuthScreen
import com.example.moviesearch.feature.favorites.FavoritesScreen
import com.example.moviesearch.feature.search.SearchScreen
@Composable
fun NavGraph(navController: NavHostController) {
  NavHost(navController = navController, startDestination = Routes.SEARCH) {
    composable(Routes.SEARCH) { SearchScreen(onOpenAuth = { navController.navigate(Routes.AUTH) }, onOpenFavorites = { navController.navigate(Routes.FAVORITES) }) }
    composable(Routes.FAVORITES) { FavoritesScreen(onBack = { navController.popBackStack() }, onOpenAuth = { navController.navigate(Routes.AUTH) }) }
    composable(Routes.AUTH) { AuthScreen(onDone = { navController.popBackStack() }) }
  }
}
