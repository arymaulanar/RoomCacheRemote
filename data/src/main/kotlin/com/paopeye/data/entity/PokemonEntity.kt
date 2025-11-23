package com.paopeye.data.entity

import com.paopeye.data.mapper.FromModelMapper
import com.paopeye.data.mapper.ToModelMapper
import com.paopeye.domain.model.Pokemon
import com.paopeye.kit.extensions.extractPokemonId
import com.paopeye.kit.extensions.orEmpty
import kotlin.text.orEmpty

data class PokemonEntity(
    val id: Int? = null,
    val name: String? = null,
    val detailUrl: String? = null,
    val imageUrl: String? = null
) : ToModelMapper<Pokemon> {
    override fun toModel() = Pokemon(
        identifier = id.orEmpty().toLong(),
        name = name.orEmpty(),
        detailUrl = detailUrl.orEmpty(),
        imageUrl = imageUrl.orEmpty()
    )

    companion object : FromModelMapper<Pokemon, PokemonEntity> {
        override fun fromModel(model: Pokemon) = PokemonEntity(
            id = model.detailUrl.extractPokemonId(),
            name = model.name,
            detailUrl = model.detailUrl,
            imageUrl = model.imageUrl
        )
    }
}
