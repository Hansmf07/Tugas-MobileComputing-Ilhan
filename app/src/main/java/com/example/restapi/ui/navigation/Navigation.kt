package com.example.restapi.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.restapi.ui.screens.ChampionDetailScreen
import com.example.restapi.ui.screens.ChampionListScreen
import com.example.restapi.viewmodel.ChampionViewModel

@Composable
fun AppNavigation(viewModel: ChampionViewModel) {
    val navController = rememberNavController()

    Scaffold { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "champion_list",
            modifier = Modifier.padding(paddingValues)
        ) {
            composable("champion_list") {
                val uiState by viewModel.uiState.collectAsState()

                ChampionListScreen(
                    uiState = uiState,
                    onChampionClick = { championId ->
                        navController.navigate("champion_detail/$championId")
                    },
                    onRetryClick = { viewModel.fetchChampions() }
                )
            }

            composable(
                route = "champion_detail/{championId}",
                arguments = listOf(navArgument("championId") { type = NavType.StringType })
            ) { backStackEntry ->
                val championId = backStackEntry.arguments?.getString("championId")
                val uiState by viewModel.uiState.collectAsState()
                
                // Cari champion berdasarkan ID dari state yang sudah ada
                val champion = (uiState as? com.example.restapi.ui.state.ChampionUiState.Success)
                    ?.champions?.find { it.id == championId }

                if (champion != null) {
                    ChampionDetailScreen(
                        champion = champion,
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
