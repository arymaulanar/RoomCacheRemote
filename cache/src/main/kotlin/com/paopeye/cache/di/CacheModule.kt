package com.paopeye.cache.di

import com.paopeye.cache.dao.PokemonDao
import com.paopeye.cache.dao.RemoteKeysDao
import com.paopeye.cache.database.AppDatabase
import com.paopeye.cache.datasource.PokemonCacheDataSourceImpl
import com.paopeye.data.datasource.cache.PokemonCacheDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CacheModule {
//
//    @Binds
//    abstract fun bindCacheDataSource(
//        impl: PokemonCacheDataSourceImpl
//    ): PokemonCacheDataSource

    @Provides
    @Singleton
    fun provideCacheDataSource(
        db: AppDatabase,
        pokemonDao: PokemonDao,
        remoteKeysDao: RemoteKeysDao
    ): PokemonCacheDataSource {
        return PokemonCacheDataSourceImpl(db, pokemonDao, remoteKeysDao)
    }
}
