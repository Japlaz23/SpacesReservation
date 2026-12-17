package com.example.spacesreservation.ui.viewmodel

import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import com.example.spacesreservation.model.Booking
import com.example.spacesreservation.model.BookingRepository
import com.example.spacesreservation.model.Space
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class BookingUiState(
    val bookings: List<Booking> = emptyList()
)

class BookingViewModel(
    private val bookingRepository: BookingRepository = BookingRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(
        BookingUiState(BookingRepository.getBookings())
    )

    val uiState: StateFlow<BookingUiState> = _uiState.asStateFlow()

    fun addBooking(space: Space, hour: String, userName: String, attendees: Int) {
        bookingRepository.addBooking(space, hour, userName, attendees)
        refreshBookings()
    }

    fun cancelBooking(bookingId: Int) {
        bookingRepository.cancelBooking(bookingId)
        refreshBookings()
    }

    private fun refreshBookings() {
        _uiState.update {
            it.copy(bookings = bookingRepository.getBookings())
        }
    }
}