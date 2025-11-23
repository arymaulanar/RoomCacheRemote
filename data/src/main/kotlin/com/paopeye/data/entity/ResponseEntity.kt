package com.paopeye.data.entity

data class ResponseEntity<T>(
    val responseCode: String? = null,
    val responseTitle: String? = null,
    val responseDescription: String? = null,
    val data: T? = null
)
