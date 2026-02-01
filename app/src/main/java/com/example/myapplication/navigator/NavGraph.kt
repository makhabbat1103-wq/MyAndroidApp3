package com.example.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.myapplication.ui.screens.CatalogScreen
import com.example.myapplication.ui.screens.DetailsScreen
import com.example.myapplication.viewmodel.CatalogViewModel

sealed class Screen(val route: String) {
    object Catalog : Screen("catalog")
    object Details : Screen("details/{itemId}") {
        fun createRoute(itemId: Int) = "details/$itemId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: CatalogViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Catalog.route
    ) {
        composable(Screen.Catalog.route) {
            CatalogScreen(
                viewModel = viewModel,
                onItemClick = { itemId ->
                    navController.navigate(Screen.Details.createRoute(itemId))
                }
            )
        }

        composable(
            route = Screen.Details.route,
            arguments = listOf(
                navArgument("itemId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: return@composable
            DetailsScreen(
                itemId = itemId,
                viewModel = viewModel,
                onNavigateBack = {
                    navController.navigateUp()
                }
            )
        }
    }
}