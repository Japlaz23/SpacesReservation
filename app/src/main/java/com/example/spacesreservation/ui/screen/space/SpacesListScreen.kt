package com.example.spacesreservation.ui.screen.space

import android.graphics.fonts.Font
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SpaceListScreen(){


   Column (
       horizontalAlignment = Alignment.CenterHorizontally,
       modifier = Modifier.padding(50.dp)
   ){
       Text("Les Meves Reserves", fontSize = 25.sp, fontWeight = FontWeight.Bold)

       OutlinedTextField(
           value = "",
           label = {Text("Buscar")},
           onValueChange = {}
       )
   }

    LazyColumn(
    ) {
        items(items = list, itemContent = )
    }

}