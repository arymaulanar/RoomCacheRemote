package com.paopeye.domain.model

import com.paopeye.kit.extensions.emptyString

data class TypeInfo(
    val name: String = emptyString(),
    val url: String = emptyString()
)
