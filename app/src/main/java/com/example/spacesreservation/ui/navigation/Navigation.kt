package com.example.spacesreservation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spacesreservation.ui.screen.bookings.BookingFormScreen
import com.example.spacesreservation.ui.screen.bookings.MyBookingsScreen
import com.example.spacesreservation.ui.screen.space.SpaceDetailScreen
import com.example.spacesreservation.ui.screen.space.SpaceListScreen
import com.example.spacesreservation.ui.screen.space.SpacesViewModel

@Composable
fun Navigator() {
    val navController = rememberNavController()
    val spacesViewModel: SpacesViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.Spaces.route
    ) {

        composable(Routes.Spaces.route) {
            val state by spacesViewModel.uiState.collectAsState()

            SpaceListScreen(
                uiState = state,
                onSearchQueryChange = { spacesViewModel.onSearchQueryChange(it) },
                onSpaceClick = {
                    spacesViewModel.onSelectSpace(it)
                    navController.navigate(Routes.SpaceDetail.route)
                },
                onMyBookingsClick = {
                    navController.navigate(Routes.MyBookings.route)
                }
            )
        }

        composable(Routes.SpaceDetail.route) {
            val state by spacesViewModel.uiState.collectAsState()

            if (state.selectedSpace != null) {
                SpaceDetailScreen(
                    space = state.selectedSpace!!,
                    onBack = {
                        navController.popBackStack()
                    },
                    onContinue = {
                        navController.navigate(Routes.BookingForm.route)
                    }
                )
            }
        }

        composable(Routes.BookingForm.route) {
            val state by spacesViewModel.uiState.collectAsState()

            BookingFormScreen(
                space = state.selectedSpace,
                onBack = {
                    navController.popBackStack()
                },
                onConfirm = {
                    navController.navigate(Routes.MyBookings.route) {
                        popUpTo(Routes.Spaces.route)
                    }
                }
            )
        }

        composable(Routes.MyBookings.route) {
            MyBookingsScreen(
                onBackToSpaces = {
                    navController.popBackStack(Routes.Spaces.route, false)
                }
            )
        }
    }
}