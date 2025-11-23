package com.paopeye.remote.di

import com.paopeye.data.datasource.remote.PokemonRemoteDataSource
import com.paopeye.remote.remotesource.PokemonRemoteDataSourceImpl
import com.paopeye.remote.service.PokemonService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RemoteModule {
//
//    @Binds
//    abstract fun bindRemoteDataSource(
//        impl: PokemonRemoteDataSourceImpl
//    ): PokemonRemoteDataSource

    @Provides
    @Singleton
    fun provideRemoteDataSource(
        service: PokemonService
    ): PokemonRemoteDataSource {
        return PokemonRemoteDataSourceImpl(service)
    }
}
