package com.example.lab4mobiki.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab4mobiki.ui.screen.ShipDetailScreen
import com.example.lab4mobiki.ui.screen.ShipListScreen

sealed class Screen(val route: String) {
    object ShipList : Screen("ship_list")
    object ShipDetail : Screen("ship_detail/{shipId}") {
        fun createRoute(shipId: String) = "ship_detail/$shipId"
    }
}

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.ShipList.route
    ) {
        composable(Screen.ShipList.route) {
            ShipListScreen(
                onShipClick = { shipId ->
                    navController.navigate(Screen.ShipDetail.createRoute(shipId))
                }
            )
        }
        
        composable(
            route = Screen.ShipDetail.route,
            arguments = listOf(navArgument("shipId") { type = NavType.StringType })
        ) { backStackEntry ->
            val shipId = backStackEntry.arguments?.getString("shipId") ?: ""
            ShipDetailScreen(
                shipId = shipId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}

