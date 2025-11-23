package com.paopeye.remote.extenstion

import com.paopeye.data.entity.ResponseEntity
import retrofit2.Response

fun <REMOTE, ENTITY> Response<REMOTE>.toResponseEntity(
    mapper: (REMOTE?) -> ENTITY?
): ResponseEntity<ENTITY> {
    return if (isSuccessful) {
        ResponseEntity(
            responseCode = code().toString(),
            responseTitle = message(),
            data = mapper(body())
        )
    } else {
        ResponseEntity(
            responseCode = code().toString(),
            responseTitle = "Error",
            responseDescription = errorBody()?.string(),
            data = null
        )
    }
}
