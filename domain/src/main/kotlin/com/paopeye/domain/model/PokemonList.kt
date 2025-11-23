package com.paopeye.domain.model

import com.paopeye.kit.extensions.emptyInt
import com.paopeye.kit.extensions.emptyString

data class PokemonList(
    val count: Int = emptyInt(),
    val next: String = emptyString(),
    val previous: String = emptyString(),
    val results: List<Pokemon> = emptyList()
)
