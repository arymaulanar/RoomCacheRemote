package com.paopeye.cache.datasource

import androidx.paging.PagingSource
import androidx.room.withTransaction
import com.paopeye.cache.dao.PokemonDao
import com.paopeye.cache.dao.RemoteKeysDao
import com.paopeye.cache.database.AppDatabase
import com.paopeye.cache.entity.PokemonTableEntity
import com.paopeye.cache.entity.RemoteKeyTableEntity
import com.paopeye.data.datasource.cache.PokemonCacheDataSource
import com.paopeye.data.entity.PokemonEntity
import com.paopeye.data.entity.RemoteKeyEntity
import com.paopeye.data.mapper.PagingSourceMapper
import javax.inject.Inject

class PokemonCacheDataSourceImpl @Inject constructor(
    private val db: AppDatabase,
    private val pokemonDao: PokemonDao,
    private val remoteKeysDao: RemoteKeysDao
) : PokemonCacheDataSource {
    override suspend fun saveRemoteKeys(remoteKeys: List<RemoteKeyEntity>) {
        remoteKeysDao.insertAll(remoteKeys.map { RemoteKeyTableEntity.fromEntity(it) })
    }

    override fun getPagingSource(): PagingSource<Int, PokemonEntity> {
        return PagingSourceMapper(
            original = pokemonDao.getPagingSource("%%"),
            mapper = { it.toEntity() }
        )
    }

    override suspend fun savePokemon(pokemon: List<PokemonEntity>) {
        pokemonDao.insertAll(pokemon.map { PokemonTableEntity.fromEntity(it) })
    }

    override suspend fun clearAllPokemon() {
        pokemonDao.clearAll()
    }

    override suspend fun getRemoteKeyForId(id: Int): RemoteKeyEntity? {
        return remoteKeysDao.remoteKeysId(id)?.toEntity()
    }

    override suspend fun clearRemoteKeys() {
        remoteKeysDao.clearRemoteKeys()
    }

    override suspend fun <T> withTransaction(block: suspend () -> T): T {
        return db.withTransaction { block.invoke() }
    }
}
