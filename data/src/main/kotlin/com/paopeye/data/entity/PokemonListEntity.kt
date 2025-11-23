package com.paopeye.data.entity

import com.paopeye.data.mapper.FromModelMapper
import com.paopeye.data.mapper.ToModelMapper
import com.paopeye.domain.model.PokemonList
import com.paopeye.kit.extensions.orEmpty
import kotlin.text.orEmpty

data class PokemonListEntity(
    val count: Int? = null,
    val next: String? = null,
    val previous: String? = null,
    val results: List<PokemonEntity>? = null
) : ToModelMapper<PokemonList> {
    override fun toModel() = PokemonList(
        count = count.orEmpty(),
        next = next.orEmpty(),
        previous = previous.orEmpty(),
        results = results?.map { it.toModel() }.orEmpty()
    )

    companion object : FromModelMapper<PokemonList, PokemonListEntity> {
        override fun fromModel(model: PokemonList) = PokemonListEntity(
            count = model.count,
            next = model.next,
            previous = model.previous,
            results = model.results.map { PokemonEntity.fromModel(it) }
        )
    }
}
