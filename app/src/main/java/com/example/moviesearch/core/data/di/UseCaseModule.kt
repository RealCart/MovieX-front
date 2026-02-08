package com.example.moviesearch.core.data.di
import com.example.moviesearch.core.domain.repo.*
import com.example.moviesearch.core.domain.usecase.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
  @Provides @Singleton fun provideSearchMovies(repo: MoviesRepository) = SearchMoviesUseCase(repo)
  @Provides @Singleton fun provideGetFavorites(repo: FavoritesRepository) = GetFavoritesUseCase(repo)
  @Provides @Singleton fun provideAddFavorite(repo: FavoritesRepository) = AddFavoriteUseCase(repo)
  @Provides @Singleton fun provideRemoveFavorite(repo: FavoritesRepository) = RemoveFavoriteUseCase(repo)
  @Provides @Singleton fun provideLogin(repo: AuthRepository) = LoginUseCase(repo)
  @Provides @Singleton fun provideRegister(repo: AuthRepository) = RegisterUseCase(repo)
}
