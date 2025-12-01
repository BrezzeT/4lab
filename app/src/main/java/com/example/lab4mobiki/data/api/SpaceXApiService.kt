package com.example.lab4mobiki.data.api

import com.example.lab4mobiki.data.model.Ship
import retrofit2.Response
import retrofit2.http.GET

interface SpaceXApiService {
    @GET("v3/ships")
    suspend fun getShips(): Response<List<Ship>>
}

