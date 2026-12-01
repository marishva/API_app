package com.example.api_app.util

import com.example.api_app.BuildConfig
import com.example.api_app.data.api.GiphyApi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModule {
    private const val BASE_URL = "https://api.giphy.com/v1/"

    private val client = OkHttpClient.Builder().build()

    val api: GiphyApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GiphyApi::class.java)
    }

    //const val API_KEY = BuildConfig.GIPHY_API_KEY
    const val API_KEY = "BjW8FYIVn28JuOy0RyJnkt7hjlgIWul9"
}