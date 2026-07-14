package com.example.calcenfermagem.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.calcenfermagem.ui.screens.DilutionResultScreen
import com.example.calcenfermagem.ui.screens.DilutionScreen
import com.example.calcenfermagem.ui.screens.DilutionViewModel
import com.example.calcenfermagem.ui.screens.DripResultScreen
import com.example.calcenfermagem.ui.screens.DripScreen
import com.example.calcenfermagem.ui.screens.DripViewModel
import com.example.calcenfermagem.ui.screens.HelpScreen
import com.example.calcenfermagem.ui.screens.HomeScreen
import com.example.calcenfermagem.ui.screens.InfusionResultScreen
import com.example.calcenfermagem.ui.screens.InfusionScreen
import com.example.calcenfermagem.ui.screens.InfusionViewModel
import com.example.calcenfermagem.ui.screens.RedilutionResultScreen
import com.example.calcenfermagem.ui.screens.RedilutionScreen
import com.example.calcenfermagem.ui.screens.RedilutionViewModel
import com.example.calcenfermagem.ui.screens.SplashScreen
import org.koin.androidx.compose.koinViewModel

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Home : Screen("home")
    object DripRate : Screen("drip_rate")
    object DripRateResultado : Screen("drip_rate_resultado")
    object Diluicao : Screen("diluicao")
    object DiluicaoResultado : Screen("diluicao_resultado")
    object Rediluicao : Screen("rediluicao")
    object RediluicaoResultado : Screen("rediluicao_resultado")
    object Infusao : Screen("infusao")
    object InfusaoResultado : Screen("infusao_resultado")
    object Ajuda : Screen("ajuda")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route,
        modifier = modifier
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onContinueClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToDripRate = { navController.navigate(Screen.DripRate.route) },
                onNavigateToDiluicao = { navController.navigate(Screen.Diluicao.route) },
                onNavigateToRediluicao = { navController.navigate(Screen.Rediluicao.route) },
                onNavigateToInfusao = { navController.navigate(Screen.Infusao.route) },
                onNavigateToHelp = { navController.navigate(Screen.Ajuda.route) }
            )
        }
        composable(Screen.Diluicao.route) {
            val viewModel: DilutionViewModel = koinViewModel(
                viewModelStoreOwner = it
            )
            DilutionScreen(
                onBack = { navController.popBackStack() },
                onNavigateToResult = { navController.navigate(Screen.DiluicaoResultado.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.Rediluicao.route) {
            val viewModel: RedilutionViewModel = koinViewModel(
                viewModelStoreOwner = it
            )
            RedilutionScreen(
                onBack = { navController.popBackStack() },
                onNavigateToResult = { navController.navigate(Screen.RediluicaoResultado.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.RediluicaoResultado.route) {
            val parentEntry = remember(it) {
                navController.getBackStackEntry(Screen.Rediluicao.route)
            }
            val viewModel: RedilutionViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            RedilutionResultScreen(
                onBack = { navController.popBackStack() },
                onAjudaClick = { navController.navigate(Screen.Ajuda.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.DiluicaoResultado.route) {
            val parentEntry = remember(it) {
                navController.getBackStackEntry(Screen.Diluicao.route)
            }
            val viewModel: DilutionViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            DilutionResultScreen(
                onBack = { navController.popBackStack() },
                onAjudaClick = { navController.navigate(Screen.Ajuda.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.DripRate.route) {
            val viewModel: DripViewModel = koinViewModel(
                viewModelStoreOwner = it
            )
            DripScreen(
                onBack = { navController.popBackStack() },
                onNavigateToResult = { navController.navigate(Screen.DripRateResultado.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.DripRateResultado.route) {
            val parentEntry = remember(it) {
                navController.getBackStackEntry(Screen.DripRate.route)
            }
            val viewModel: DripViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            DripResultScreen(
                onBack = { navController.popBackStack() },
                onAjudaClick = { navController.navigate(Screen.Ajuda.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.Infusao.route) {
            val viewModel: InfusionViewModel = koinViewModel(
                viewModelStoreOwner = it
            )
            InfusionScreen(
                onBack = { navController.popBackStack() },
                onNavigateToResult = { navController.navigate(Screen.InfusaoResultado.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.InfusaoResultado.route) {
            val parentEntry = remember(it) {
                navController.getBackStackEntry(Screen.Infusao.route)
            }
            val viewModel: InfusionViewModel = koinViewModel(
                viewModelStoreOwner = parentEntry
            )
            InfusionResultScreen(
                onBack = { navController.popBackStack() },
                onAjudaClick = { navController.navigate(Screen.Ajuda.route) },
                viewModel = viewModel
            )
        }
        composable(Screen.Ajuda.route) {
            HelpScreen(navController = navController)
        }
    }
}
