package com.example.moviesearch.core.data.di
import com.example.moviesearch.core.data.repo.*
import com.example.moviesearch.core.domain.repo.*
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {
  @Binds @Singleton abstract fun bindAuthRepo(impl: AuthRepositoryImpl): AuthRepository
  @Binds @Singleton abstract fun bindMoviesRepo(impl: MoviesRepositoryImpl): MoviesRepository
  @Binds @Singleton abstract fun bindFavRepo(impl: FavoritesRepositoryImpl): FavoritesRepository
}
