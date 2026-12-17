package com.example.spacesreservation.ui.navigation

sealed class Routes(val route: String) {
    data object Spaces : Routes("spaces")
    data object SpaceDetail : Routes("space_detail")
    data object BookingForm : Routes("booking_form")
    data object MyBookings : Routes("my_bookings")
}
