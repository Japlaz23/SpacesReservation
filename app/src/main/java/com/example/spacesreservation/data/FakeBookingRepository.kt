package com.example.spacesreservation.data

data class FakeBooking(
    val id: Int,
    val spaceId: Int,
    val spaceName: String,
    val hour: String,
    val userName: String,
    val attendees: Int
)