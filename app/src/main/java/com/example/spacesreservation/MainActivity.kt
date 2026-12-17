package com.example.spacesreservation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.spacesreservation.ui.navigation.Navigator
import com.example.spacesreservation.ui.theme.SpacesReservationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpacesReservationTheme {
                Navigator()
            }
        }
    }
}


