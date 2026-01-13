package com.cursokotlin.SuperheroApp.network

import com.cursokotlin.SuperheroApp.data.SuperheroDataResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    // 511f8ffa3c90e4bb80a544529a3a99bc

    @GET("/api/511f8ffa3c90e4bb80a544529a3a99bc/search/{name}")
    suspend fun getSuperheroes(@Path("name") superheroName: String): Response<SuperheroDataResponse>
}