package com.paopeye.domain.model

import com.paopeye.kit.extensions.emptyInt
import com.paopeye.kit.extensions.emptyLong
import com.paopeye.kit.extensions.emptyString

data class Pokemon(
    val identifier: Long = emptyLong(),
    val detailUrl: String = emptyString(),
    val imageUrl: String = emptyString(),
    val name: String = emptyString(),
    val heightInDecimetres: Int = emptyInt(),
    val weightInHectograms: Int = emptyInt(),
    val types: List<TypeSlot> = emptyList(),
    val stats: List<StatEntry> = emptyList(),
    val sprites: Sprites = Sprites()
)
