package com.example.restapi

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.restapi.ui.navigation.AppNavigation
import com.example.restapi.ui.theme.RestAPITheme
import com.example.restapi.viewmodel.ChampionViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: ChampionViewModel by viewModels()
    private var mediaPlayer: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Inisialisasi Musik
        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.lol_theme).apply {
                isLooping = true // Musik bakal terus muter balik ke awal
                start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }

        enableEdgeToEdge()
        setContent {
            RestAPITheme {
                AppNavigation(viewModel = viewModel)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        mediaPlayer?.start()
    }

    override fun onPause() {
        super.onPause()
        // Opsional: Musik mati pas buka app lain / home
        // mediaPlayer?.pause() 
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release() // Biar nggak boros RAM pas aplikasi ditutup total
        mediaPlayer = null
    }
}
