package com.example.restapi.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restapi.network.ApiClient
import com.example.restapi.ui.state.ChampionUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChampionViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<ChampionUiState>(ChampionUiState.Loading)
    val uiState: StateFlow<ChampionUiState> = _uiState.asStateFlow()

    init {
        fetchChampions()
    }

    fun fetchChampions() {
        viewModelScope.launch {
            _uiState.value = ChampionUiState.Loading
            try {
                val response = ApiClient.api.getChampions()
                _uiState.value = ChampionUiState.Success(response.data.values.toList())
            } catch (e: Exception) {
                _uiState.value = ChampionUiState.Error("Gagal memuat champion: ${e.message}")
            }
        }
    }
}
