package com.paopeye.cache.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.paopeye.cache.dao.PokemonDao
import com.paopeye.cache.dao.RemoteKeysDao
import com.paopeye.cache.entity.PokemonTableEntity
import com.paopeye.cache.entity.RemoteKeyTableEntity

@Database(
    entities = [PokemonTableEntity::class, RemoteKeyTableEntity::class], version = 1, exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pokemonDao(): PokemonDao
    abstract fun remoteKeysDao(): RemoteKeysDao
}
