package com.cinema.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.cinema.app.presentation.navigation.CinemaNavGraph
import com.cinema.app.presentation.theme.CinemaTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Single-Activity host for Jetpack Navigation Compose.
 * @AndroidEntryPoint enables Hilt injection in this activity.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CinemaTheme {
                CinemaNavGraph()
            }
        }
    }
}
