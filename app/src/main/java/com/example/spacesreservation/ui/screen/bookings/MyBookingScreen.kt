package com.example.spacesreservation.ui.screen.bookings

import android.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyBookingsScreen(onBackToSpaces: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Les meves reserves", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        Button(onClick = onBackToSpaces) {
            Text("Tornar al catàleg")
        }
    }
}
