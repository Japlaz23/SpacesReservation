package com.example.spacesreservation.ui.screen.bookings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spacesreservation.model.Space

@Composable
fun BookingFormScreen(
    space: Space?,
    onBack: () -> Unit,
    onConfirm: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Reserva: ${space?.name ?: "Cap espai seleccionat"}")
        Button(onClick = onBack) { Text("Tornar") }
        Button(onClick = onConfirm, enabled = space != null) { Text("Confirmar") }
    }
}
