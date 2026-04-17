package com.example.restapi.network

import com.example.restapi.model.ChampionResponse
import retrofit2.http.GET

interface LoLApiService {
    @GET("cdn/14.3.1/data/en_US/champion.json")
    suspend fun getChampions(): ChampionResponse
}
