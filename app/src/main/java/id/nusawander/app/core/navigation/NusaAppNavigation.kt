package id.nusawander.app.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.nusawander.app.core.navigation.AppDestinations.ACCOUNT
import id.nusawander.app.core.navigation.AppDestinations.ADMIN
import id.nusawander.app.core.navigation.AppDestinations.ADMIN_DASHBOARD
import id.nusawander.app.core.navigation.AppDestinations.AUTH
import id.nusawander.app.core.navigation.AppDestinations.CATALOG
import id.nusawander.app.core.navigation.AppDestinations.DETAIL_ROUTE
import id.nusawander.app.core.navigation.AppDestinations.HOME
import id.nusawander.app.core.navigation.AppDestinations.ITINERARY
import id.nusawander.app.core.navigation.AppDestinations.PLAN
import id.nusawander.app.core.navigation.AppDestinations.RESULT
import id.nusawander.app.feature.admin.AdminDashboardScreen
import id.nusawander.app.feature.admin.AdminPortalScreen
import id.nusawander.app.feature.auth.AuthScreen
import id.nusawander.app.feature.detail.DestinationDetailScreen
import id.nusawander.app.feature.destination.DestinationCatalogScreen
import id.nusawander.app.feature.home.HomeScreen
import id.nusawander.app.feature.itinerary.MyItineraryScreen
import id.nusawander.app.feature.planning.TripPlanningScreen
import id.nusawander.app.feature.profile.ProfileScreen
import id.nusawander.app.feature.result.ItineraryResultScreen

@Composable
fun NusaAppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = HOME) {
        composable(HOME) {
            HomeScreen(
                onNavigate = navController::navigate,
                onOpenDestination = { id -> navController.navigate(AppDestinations.detail(id)) }
            )
        }
        composable(CATALOG) {
            DestinationCatalogScreen(
                onNavigate = navController::navigate,
                onOpenDestination = { id -> navController.navigate(AppDestinations.detail(id)) }
            )
        }
        composable(
            route = DETAIL_ROUTE,
            arguments = listOf(navArgument("destinationId") { type = NavType.StringType })
        ) { backStackEntry ->
            val destinationId = backStackEntry.arguments?.getString("destinationId").orEmpty()
            DestinationDetailScreen(
                destinationId = destinationId,
                onBack = { navController.popBackStack() },
                onPlanTrip = { navController.navigate(PLAN) }
            )
        }
        composable(PLAN) {
            TripPlanningScreen(
                onNavigate = navController::navigate,
                onPlanCreated = { navController.navigate(RESULT) }
            )
        }
        composable(RESULT) {
            ItineraryResultScreen(
                onNavigate = navController::navigate,
                onBack = { navController.popBackStack() },
                onEditPlan = { navController.navigate(PLAN) }
            )
        }
        composable(ITINERARY) {
            MyItineraryScreen(
                onNavigate = navController::navigate,
                onOpenPlan = { navController.navigate(RESULT) }
            )
        }
        composable(ACCOUNT) {
            ProfileScreen(
                onNavigate = navController::navigate,
                onOpenAuth = { navController.navigate(AUTH) }
            )
        }
        composable(AUTH) {
            AuthScreen(
                onBack = { navController.popBackStack() },
                onAuthSuccess = { navController.navigate(HOME) { popUpTo(HOME) { inclusive = true } } },
                onOpenAdmin = { navController.navigate(ADMIN) }
            )
        }
        composable(ADMIN) {
            AdminPortalScreen(
                onBack = { navController.popBackStack() },
                onOpenDashboard = { navController.navigate(ADMIN_DASHBOARD) }
            )
        }
        composable(ADMIN_DASHBOARD) {
            AdminDashboardScreen(onBack = { navController.popBackStack() })
        }
    }
}
