package hr.algebra.dnd5e.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import hr.algebra.dnd5e.ui.PlaceholderScreen
import hr.algebra.dnd5e.ui.home.HomeScreen


@Composable
fun AppNavHost(onLogout: () -> Unit) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = AppRoute.HOME) {
        composable(AppRoute.HOME) {
            HomeScreen(
                onNavigate = { navController.navigate(it) },
                onLogout = onLogout
            )
        }
        composable(AppRoute.CHARACTERS) {
            PlaceholderScreen("Characters", onBack = { navController.popBackStack() })
        }
        composable(AppRoute.CAMPAIGNS) {
            PlaceholderScreen("Campaigns", onBack = { navController.popBackStack() })
        }
        composable(AppRoute.LIBRARY) {
            PlaceholderScreen("Library", onBack = { navController.popBackStack() })
        }
        composable(AppRoute.SETTINGS) {
            PlaceholderScreen("Settings", onBack = { navController.popBackStack() })
        }
        composable(AppRoute.ABOUT) {
            PlaceholderScreen("About", onBack = { navController.popBackStack() })
        }
    }
}



