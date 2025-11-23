package com.paopeye.domain.model

import com.paopeye.kit.extensions.emptyInt

data class PokemonForm(
    val backgroundDefaultColor: Int = emptyInt(),
    val backgroundShinyColor: Int = emptyInt(),
    val backgroundDefaultFemaleColor: Int = emptyInt(),
    val backgroundShinyFemaleColor: Int = emptyInt(),
    val foregroundDefaultColor: Int = emptyInt(),
    val foregroundShinyColor: Int = emptyInt(),
    val foregroundDefaultFemaleColor: Int = emptyInt(),
    val foregroundShinyFemaleColor: Int = emptyInt(),
)
