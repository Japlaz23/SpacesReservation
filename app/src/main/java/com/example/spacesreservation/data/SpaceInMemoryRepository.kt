package com.example.spacesreservation.data

import androidx.compose.ui.text.toLowerCase

enum class SpaceType(val label: String) {
    SPORT("Esport"),
    STUDY("Estudi")
}

data class Space(
    val id: Int,
    val name: String,
    val type: SpaceType,
    val capacity: Int,
    val pricePerHour: Double
)

object SpaceRepository {

    private val availableHours: List<String> = listOf(
        "09:00", "10:00", "11:00", "12:00",
        "16:00", "17:00", "18:00", "19:00"
    )

    private val spaces: List<Space> = listOf(
        Space(
            id = 1,
            name = "Pista Pàdel 1 (Cristall)",
            type = SpaceType.SPORT,
            capacity = 4,
            pricePerHour = 16.0
        ),
        Space(
            id = 2,
            name = "Pista Pàdel 2 (Mur)",
            type = SpaceType.SPORT,
            capacity = 4,
            pricePerHour = 12.0
        ),
        Space(
            id = 3,
            name = "Sala d'Estudi Silenciosa",
            type = SpaceType.STUDY,
            capacity = 12,
            pricePerHour = 0.0
        ),
        Space(
            id = 4,
            name = "Sala de Reunions i Projectes",
            type = SpaceType.STUDY,
            capacity = 6,
            pricePerHour = 5.0
        ),
        Space(
            id = 5,
            name = "Pista Poliesportiva Interior",
            type = SpaceType.SPORT,
            capacity = 10,
            pricePerHour = 25.0
        )
    )

    fun getSpaces(): List<Space> = spaces
    fun getSpaces(name: String): List<Space> = spaces.filter { it.name.contains(name, ignoreCase = true) }

    fun getSpaces(name: String? = null): List<Space> =
        if (name.isNullOrBlank()) spaces
        else spaces.filter { it.name.contains(name, ignoreCase = true) }

    fun getSpaceById(id: Int): Space? = spaces.find { it.id == id }

    fun getAvailableHours(): List<String> = availableHours
}