package com.paopeye.data.datasource.cache

import androidx.paging.PagingSource
import com.paopeye.data.entity.PokemonEntity
import com.paopeye.data.entity.RemoteKeyEntity

interface PokemonCacheDataSource {
    fun getPagingSource(): PagingSource<Int, PokemonEntity>
    suspend fun savePokemon(pokemon: List<PokemonEntity>)
    suspend fun clearAllPokemon()
    suspend fun saveRemoteKeys(remoteKeys: List<RemoteKeyEntity>)
    suspend fun getRemoteKeyForId(id: Int): RemoteKeyEntity?
    suspend fun clearRemoteKeys()
    suspend fun <T> withTransaction(block: suspend () -> T): T
}
