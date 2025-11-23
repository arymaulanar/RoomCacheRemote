package com.paopeye.data.repository

import PokemonListRemoteMediator
import androidx.paging.*
import com.paopeye.data.constant.Pokemon.DEFAULT_LIMIT
import com.paopeye.data.datasource.cache.PokemonCacheDataSource
import com.paopeye.data.datasource.remote.PokemonRemoteDataSource
import com.paopeye.domain.model.Pokemon
import com.paopeye.domain.repository.PokemonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val remoteDataSource: PokemonRemoteDataSource,
    private val cacheDataSource: PokemonCacheDataSource
) : PokemonRepository {
    @OptIn(ExperimentalPagingApi::class)
    override fun observePokemons(): Flow<PagingData<Pokemon>> {
        return Pager(
            config = PagingConfig(pageSize = DEFAULT_LIMIT),
            remoteMediator = PokemonListRemoteMediator(remoteDataSource, cacheDataSource),
            pagingSourceFactory = { cacheDataSource.getPagingSource() }
        ).flow.map { pagingData -> pagingData.map { it.toModel() } }
    }
}
