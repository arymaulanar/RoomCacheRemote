package com.paopeye.data.di

import com.paopeye.data.datasource.cache.PokemonCacheDataSource
import com.paopeye.data.datasource.remote.PokemonRemoteDataSource
import com.paopeye.data.repository.PokemonRepositoryImpl
import com.paopeye.domain.repository.PokemonRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {
//
//    @Binds
//    @Singleton
//    abstract fun bindPokemonRepository(
//        impl: PokemonRepositoryImpl
//    ): PokemonRepository

    @Provides
    @Singleton
    fun providePokemonRepository(
        remoteDataSource: PokemonRemoteDataSource,
        cacheDataSource: PokemonCacheDataSource
    ): PokemonRepository = PokemonRepositoryImpl(remoteDataSource, cacheDataSource)
}
