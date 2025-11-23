package com.paopeye.data.datasource.remote

import com.paopeye.data.entity.PokemonListEntity
import com.paopeye.data.entity.ResponseEntity

interface PokemonRemoteDataSource {
    suspend fun getPokemonList(limit: Int, offset: Int): ResponseEntity<PokemonListEntity>
}
