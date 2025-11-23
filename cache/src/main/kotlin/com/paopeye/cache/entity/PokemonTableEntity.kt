package com.paopeye.cache.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.paopeye.data.entity.PokemonEntity
import com.paopeye.data.mapper.FromEntityMapper
import com.paopeye.data.mapper.ToEntityMapper
import com.paopeye.kit.extensions.extractPokemonId
import com.paopeye.kit.extensions.orEmptyIndex

@Entity(tableName = "pokemons")
data class PokemonTableEntity(
    @PrimaryKey val id: Int,
    val name: String? = null,
    val detailUrl: String? = null,
    val imageUrl: String? = null,
) : ToEntityMapper<PokemonEntity> {
    override fun toEntity() = PokemonEntity(
        id = id,
        name = name,
        detailUrl = detailUrl,
        imageUrl = imageUrl,
    )

    companion object : FromEntityMapper<PokemonEntity, PokemonTableEntity> {
        override fun fromEntity(entity: PokemonEntity?) = PokemonTableEntity(
            id = entity?.detailUrl?.extractPokemonId().orEmptyIndex(),
            name = entity?.name,
            detailUrl = entity?.detailUrl,
            imageUrl = entity?.imageUrl,
        )
    }
}

