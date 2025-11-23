package com.paopeye.kit.extensions

import com.paopeye.kit.constant.OFFICIAL_ARTWORK_BASE_URL

fun String.extractOffset(): Int? {
    if (this.isBlank()) return null
    return try {
        val uri = java.net.URI(this)
        val query = uri.query ?: return null

        query.split("&")
            .map { it.split("=") }
            .firstOrNull { it.first() == "offset" }
            ?.getOrNull(1)
            ?.toIntOrNull()
    } catch (e: Exception) {
        null
    }
}

fun String.extractPokemonId(): Int {
    return this.trimEnd('/').substringAfterLast("/").toIntOrNull().orEmpty()
}

fun officialArtworkUrl(id: Int): String {
    return OFFICIAL_ARTWORK_BASE_URL.replace("{id}", id.toString())
}
