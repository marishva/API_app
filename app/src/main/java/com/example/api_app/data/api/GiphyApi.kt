package com.example.api_app.data.api

import retrofit2.http.GET
import retrofit2.http.Query

interface GiphyApi {
    @GET("gifs/search")
    suspend fun search(
        @Query("q") query: String,
        @Query("api_key") apiKey: String,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): GiphyResponse
}