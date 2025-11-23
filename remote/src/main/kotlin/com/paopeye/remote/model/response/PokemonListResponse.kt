package com.paopeye.remote.model.response

import com.paopeye.data.entity.PokemonEntity
import com.paopeye.data.entity.PokemonListEntity
import com.paopeye.data.mapper.ToEntityMapper
import com.paopeye.kit.extensions.extractPokemonId
import com.paopeye.kit.extensions.officialArtworkUrl

data class PokemonListResponse(
    val count: Int? = null,
    val next: String? = null,
    val previous: String? = null,
    val results: List<PokemonResponse>? = null
) : ToEntityMapper<PokemonListEntity> {
    override fun toEntity() = PokemonListEntity(
        count = count,
        next = next,
        previous = previous,
        results = results?.map { it.toEntity() }
    )

    data class PokemonResponse(
        val name: String? = null,
        val url: String? = null,
    ) : ToEntityMapper<PokemonEntity> {
        override fun toEntity() = PokemonEntity(
            id = url?.extractPokemonId(),
            name = name,
            detailUrl = url,
            imageUrl = officialArtworkUrl(url.orEmpty().extractPokemonId())
        )
    }
}
