package com.example.bobsburgersapp

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface BobsBurgersApiService {
    @GET("characters")
    suspend fun getCharacters(): List<Character>
}

object RetrofitInstance {
    private const val BASE_URL = "https://bobsburgers-api.herokuapp.com/"

    val api: BobsBurgersApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BobsBurgersApiService::class.java)
    }
}