package com.paopeye.domain.model

import com.paopeye.kit.extensions.emptyString

data class Sprites(
    val frontDefault: String = emptyString(),
    val other: OtherSprites = OtherSprites()
)
