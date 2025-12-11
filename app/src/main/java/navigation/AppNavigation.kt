package com.example.eventmanagement.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.eventmanagement.ui.screens.*
import com.example.eventmanagement.viewmodel.EventViewModel

sealed class Screen(val route: String) {
    object EventList : Screen("event_list")
    object EventDetail : Screen("event_detail/{eventId}") {
        fun createRoute(eventId: Int) = "event_detail/$eventId"
    }
    object AddEvent : Screen("add_event")
    object EditEvent : Screen("edit_event/{eventId}") {
        fun createRoute(eventId: Int) = "edit_event/$eventId"
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    viewModel: EventViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.EventList.route
    ) {
        // Event List Screen
        composable(Screen.EventList.route) {
            EventListScreen(
                onEventClick = { eventId ->
                    navController.navigate(Screen.EventDetail.createRoute(eventId))
                },
                onAddClick = {
                    navController.navigate(Screen.AddEvent.route)
                },
                viewModel = viewModel
            )
        }

        // Event Detail Screen
        composable(
            route = Screen.EventDetail.route,
            arguments = listOf(
                navArgument("eventId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getInt("eventId") ?: 0
            EventDetailScreen(
                eventId = eventId,
                onBack = {
                    navController.popBackStack()
                },
                onEdit = { id ->
                    navController.navigate(Screen.EditEvent.createRoute(id))
                },
                viewModel = viewModel
            )
        }

        // Add Event Screen
        composable(Screen.AddEvent.route) {
            AddEventScreen(
                onBack = {
                    navController.popBackStack()
                },
                viewModel = viewModel
            )
        }

        // Edit Event Screen
        composable(
            route = Screen.EditEvent.route,
            arguments = listOf(
                navArgument("eventId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val eventId = backStackEntry.arguments?.getInt("eventId") ?: 0
            EditEventScreen(
                eventId = eventId,
                onBack = {
                    navController.popBackStack()
                },
                viewModel = viewModel
            )
        }
    }
}