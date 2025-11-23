package com.paopeye.cache.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.paopeye.cache.entity.PokemonTableEntity

@Dao
interface PokemonDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(pokemon: List<PokemonTableEntity>)

    @Query("SELECT * FROM pokemons WHERE name LIKE :query")
    fun getPagingSource(query: String): PagingSource<Int, PokemonTableEntity>

    @Query("DELETE FROM pokemons")
    suspend fun clearAll()
}
