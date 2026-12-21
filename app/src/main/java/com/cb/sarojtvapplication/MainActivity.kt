package com.cb.sarojtvapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.Surface
import com.cb.sarojtvapplication.ui.screens.DetailScreen
import com.cb.sarojtvapplication.ui.screens.HomeScreen
import com.cb.sarojtvapplication.ui.screens.LiveScreen
import com.cb.sarojtvapplication.ui.screens.PlayerScreen
import com.cb.sarojtvapplication.ui.theme.SarojTvApplicationTheme

sealed class Screen {
    object Home : Screen()
    object Live : Screen()
    data class Details(val title: String) : Screen()
    data class Player(val channelName: String, val streamUrl: String) : Screen()
}

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SarojTvApplicationTheme {
                var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

                // Handle TV remote back button
                if (currentScreen !is Screen.Home) {
                    BackHandler {
                        currentScreen = when (currentScreen) {
                            is Screen.Player -> Screen.Live
                            else -> Screen.Home
                        }
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RectangleShape
                ) {
                    when (val screen = currentScreen) {
                        is Screen.Home -> {
                            HomeScreen(
                                onMovieClick = { movieTitle ->
                                    currentScreen = Screen.Details(movieTitle)
                                },
                                onLiveTvClick = {
                                    currentScreen = Screen.Live
                                }
                            )
                        }
                        is Screen.Live -> {
                            LiveScreen(
                                onChannelClick = { channel ->
                                    currentScreen = Screen.Player(
                                        channelName = channel.name,
                                        streamUrl = channel.streamUrl
                                    )
                                }
                            )
                        }
                        is Screen.Details -> {
                            DetailScreen(
                                movieTitle = screen.title,
                                onBack = { currentScreen = Screen.Home }
                            )
                        }
                        is Screen.Player -> {
                            PlayerScreen(
                                channelName = screen.channelName,
                                streamUrl = screen.streamUrl,
                                onBack = { currentScreen = Screen.Live }
                            )
                        }
                    }
                }
            }
        }
    }
}
