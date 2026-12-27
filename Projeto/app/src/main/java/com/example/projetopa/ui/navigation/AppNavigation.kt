package com.example.projetopa.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projetopa.ui.ajuda.AjudaScreen
import com.example.projetopa.ui.cuidados.CuidadosScreen
import com.example.projetopa.ui.home.HomeScreen
import com.example.projetopa.ui.medication.MedicationScreen
import com.example.projetopa.ui.meudia.MeuDiaScreen
import com.example.projetopa.ui.perguntar.PerguntarScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToCuidados = { navController.navigate(Screen.Cuidados.route) },
                onNavigateToMeuDia = { navController.navigate(Screen.MeuDia.route) },
                onNavigateToPerguntar = { navController.navigate(Screen.Perguntar.route) },
                onNavigateToAjuda = { navController.navigate(Screen.Ajuda.route) },
                onNavigateToMedication = { navController.navigate(Screen.MedicationDetail.route) }
            )
        }
        composable(Screen.Cuidados.route) {
            CuidadosScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.MeuDia.route) {
            MeuDiaScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Perguntar.route) {
            PerguntarScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.Ajuda.route) {
            AjudaScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
        composable(Screen.MedicationDetail.route) {
            MedicationScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
