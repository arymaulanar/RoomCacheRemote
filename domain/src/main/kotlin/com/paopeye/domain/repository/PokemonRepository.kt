package com.paopeye.domain.repository

import androidx.paging.PagingData
import com.paopeye.domain.model.Pokemon
import kotlinx.coroutines.flow.Flow

interface PokemonRepository {
    fun observePokemons(): Flow<PagingData<Pokemon>>
}
