package com.demo.userdetailsapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.demo.userdetailsapplication.ui.screens.WeatherScreen
import com.demo.userdetailsapplication.ui.theme.UserLocationApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            UserLocationApplicationTheme {
                WeatherScreen()
            }
        }
    }
}