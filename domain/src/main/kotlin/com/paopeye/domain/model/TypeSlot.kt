package com.paopeye.domain.model

import com.paopeye.kit.extensions.emptyInt

data class TypeSlot(
    val slot: Int = emptyInt(),
    val type: TypeInfo = TypeInfo()
)
