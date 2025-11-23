package com.paopeye.remote.service

import com.paopeye.data.constant.Pokemon.DEFAULT_LIMIT
import com.paopeye.remote.model.response.PokemonListResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PokemonService {
    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int = DEFAULT_LIMIT,
        @Query("offset") offset: Int
    ): Response<PokemonListResponse>

//    @GET("pokemon/{name}")
//    suspend fun getPokemonDetail(@Path("name") name: String): Response<PokemonDetailResponse>
}
