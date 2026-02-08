package com.example.moviesearch.core.ui.theme
import android.app.Activity
import android.graphics.Color
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
private val Light = lightColorScheme()
private val Dark = darkColorScheme()
@Composable
fun MovieSearchTheme(content: @Composable () -> Unit) {
  val view = LocalView.current
  val dark = isSystemInDarkTheme()
  SideEffect {
    val window = (view.context as Activity).window
    window.statusBarColor = Color.TRANSPARENT
    window.navigationBarColor = Color.TRANSPARENT
    WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !dark
  }
  MaterialTheme(colorScheme = if (dark) Dark else Light, typography = Typography(), content = content)
}
