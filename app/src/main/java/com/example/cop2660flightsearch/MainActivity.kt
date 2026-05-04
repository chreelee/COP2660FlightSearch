package com.example.cop2660flightsearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.cop2660flightsearch.ui.HomeScreen
import com.example.cop2660flightsearch.ui.theme.COP2660FlightSearchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            COP2660FlightSearchTheme {
                HomeScreen()
            }
        }
    }
}
