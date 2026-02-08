package com.example.moviesearch.presentation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.example.moviesearch.presentation.nav.NavGraph

@Composable fun AppRoot() { NavGraph(rememberNavController()) }
