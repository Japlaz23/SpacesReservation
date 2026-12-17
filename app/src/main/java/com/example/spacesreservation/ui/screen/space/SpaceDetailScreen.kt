package com.example.spacesreservation.ui.screen.space

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.spacesreservation.model.Space

@Composable
fun SpaceDetailScreen(
    space: Space,
    onBack: () -> Unit,
    onContinue: () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(space.name)
        Text("${space.type.label} · ${space.capacity} persones")
        Text("${space.pricePerHour} €/hora")
        Button(onClick = onBack) { Text("Tornar") }
        Button(onClick = onContinue) { Text("Continuar") }
    }
}
