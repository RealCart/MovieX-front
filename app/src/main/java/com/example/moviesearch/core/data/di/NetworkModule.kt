package com.example.moviesearch.core.data.di
import android.content.Context
import com.example.moviesearch.core.data.remote.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import okhttp3.MediaType.Companion.toMediaType
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
  private val json = Json { ignoreUnknownKeys = true; isLenient = true; explicitNulls = false }
  @Provides @Singleton fun provideOkHttp(): OkHttpClient {
    val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC }
    return OkHttpClient.Builder().addInterceptor(logging).build()
  }
  @Provides @Singleton fun provideBaseUrl(@ApplicationContext context: Context): String {
    val resId = context.resources.getIdentifier("base_url", "string", context.packageName)
    return context.getString(resId)
  }
  @Provides @Singleton fun provideRetrofit(okHttp: OkHttpClient, baseUrl: String): Retrofit =
    Retrofit.Builder().baseUrl(baseUrl).client(okHttp).addConverterFactory(json.asConverterFactory("application/json".toMediaType())).build()
  @Provides @Singleton fun provideApi(retrofit: Retrofit): ApiService = retrofit.create(ApiService::class.java)
}
