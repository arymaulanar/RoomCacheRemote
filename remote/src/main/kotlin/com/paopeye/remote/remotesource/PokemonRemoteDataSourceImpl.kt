package com.paopeye.remote.remotesource

import android.util.Log
import com.paopeye.data.datasource.remote.PokemonRemoteDataSource
import com.paopeye.data.entity.PokemonListEntity
import com.paopeye.data.entity.ResponseEntity
import com.paopeye.remote.extenstion.toResponseEntity
import com.paopeye.remote.service.PokemonService
import javax.inject.Inject

class PokemonRemoteDataSourceImpl @Inject constructor(
    private val service: PokemonService
) : PokemonRemoteDataSource {
    override suspend fun getPokemonList(
        limit: Int,
        offset: Int
    ): ResponseEntity<PokemonListEntity> {
        return service.getPokemonList(limit, offset).toResponseEntity { it?.toEntity() }
    }
}
