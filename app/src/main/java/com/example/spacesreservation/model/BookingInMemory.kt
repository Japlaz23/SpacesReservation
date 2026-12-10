package com.example.spacesreservation.model

data class Booking(
    val id: Int,
    val spaceId: Int,
    val spaceName: String,
    val hour: String,
    val userName: String,
    val attendees: Int
)

object BookingRepository {

    private val bookings = mutableListOf(
        Booking(
            id = 1,
            spaceId = 1,
            spaceName = "Pista Pàdel 1 (Cristall)",
            hour = "10:00",
            userName = "Laura Martínez",
            attendees = 4
        ),
        Booking(
            id = 2,
            spaceId = 3,
            spaceName = "Sala d'Estudi Silenciosa",
            hour = "16:00",
            userName = "Marc Vila",
            attendees = 2
        )
    )

    private var nextBookingId = 3

    fun getBookings(): List<Booking> = bookings.toList()

    fun addBooking(
        space: Space,
        hour: String,
        userName: String,
        attendees: Int
    ): Booking {
        val newBooking = Booking(
            id = nextBookingId++,
            spaceId = space.id,
            spaceName = space.name,
            hour = hour,
            userName = userName.trim(),
            attendees = attendees
        )
        bookings.add(newBooking)
        return newBooking
    }

    fun cancelBooking(bookingId: Int) {
        bookings.removeAll { it.id == bookingId }
    }
}