package com.example.spacesreservation.ui.screen.space

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.spacesreservation.model.Space

@Composable
fun SpaceListScreen(
    uiState: SpacesUiState,
    onSearchQueryChange: (String) -> Unit,
    onSpaceClick: (Space) -> Unit,
    onMyBookingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Espais", fontSize = 25.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(
            value = uiState.searchQuery,
            label = { Text("Buscar") },
            onValueChange = onSearchQueryChange,
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = onMyBookingsClick,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Text("Les Meves Reserves")
        }
        LazyColumn {
            items(uiState.spaces, key = { it.id }) { space ->
                Card(
                    colors = CardDefaults.cardColors(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { onSpaceClick(space) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(space.name, fontWeight = FontWeight.Bold)
                        Text("${space.type.label} · ${space.capacity} persones")
                        Text("${space.pricePerHour} €/hora")
                    }
                }
            }
        }
    }
}