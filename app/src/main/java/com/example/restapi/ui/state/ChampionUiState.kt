package com.example.restapi.ui.state

import com.example.restapi.model.Champion

sealed class ChampionUiState {
    object Loading : ChampionUiState()
    data class Success(val champions: List<Champion>) : ChampionUiState()
    data class Error(val message: String) : ChampionUiState()
}
