package com.example.moviesearch.core.domain.repo
import com.example.moviesearch.core.domain.model.Movie
interface MoviesRepository { suspend fun searchMovies(query: String): Result<List<Movie>> }
