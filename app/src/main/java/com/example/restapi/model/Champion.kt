package com.example.restapi.model

import com.google.gson.annotations.SerializedName

data class ChampionResponse(
    val data: Map<String, Champion>
)

data class Champion(
    val id: String,
    val name: String,
    val title: String,
    val blurb: String,
    val tags: List<String>,
    val info: ChampionInfo,
    val image: ChampionImage
)

data class ChampionInfo(
    val attack: Int,
    val defense: Int,
    val magic: Int,
    val difficulty: Int
)

data class ChampionImage(
    val full: String
) {
    val imageUrl: String
        get() = "https://ddragon.leagueoflegends.com/cdn/14.3.1/img/champion/$full"
    
    val splashUrl: String
        get() = "https://ddragon.leagueoflegends.com/cdn/img/champion/splash/${full.replace(".png", "_0.jpg")}"
}
