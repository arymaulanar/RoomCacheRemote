package com.paopeye.domain.model

import com.paopeye.kit.extensions.emptyInt

data class StatEntry(
    val baseStat: Int = emptyInt(),
    val stat: StatInfo = StatInfo()
)
