package com.paopeye.remote.di

import com.paopeye.remote.interceptor.Network
import com.paopeye.remote.service.PokemonService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient = Network.getOkHttpClient()

    @Provides
    @Singleton
    fun provideRetrofit(
        okHttpClient: OkHttpClient,
        @Named("BaseUrl") baseUrl: String,
    ): Retrofit = Network.getRetrofit(baseUrl, okHttpClient)

    @Provides
    @Singleton
    fun providePokemonService(
        retrofit: Retrofit
    ): PokemonService = retrofit.create(PokemonService::class.java)
}
