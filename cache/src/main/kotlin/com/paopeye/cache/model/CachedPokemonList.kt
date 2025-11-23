package com.paopeye.cache.model

import com.paopeye.kit.extensions.emptyString

data class CachedPokemonList(
    val name: String = emptyString(),
    val detailUrl: String = emptyString(),
    val imageUrl: String = emptyString(),
)
