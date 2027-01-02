package com.example.projetopa.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.projetopa.ui.ajuda.AjudaScreen
import com.example.projetopa.ui.crianca.CriancaHomeScreen
import com.example.projetopa.ui.cuidador.CuidadorHomeScreen
import com.example.projetopa.ui.cuidados.CuidadosScreen
import com.example.projetopa.ui.home.HomeScreen
import com.example.projetopa.ui.medication.MedicationScreen
import com.example.projetopa.ui.meudia.MeuDiaScreen
import com.example.projetopa.ui.perguntar.PerguntarScreen
import com.example.projetopa.ui.profile.CreateProfileScreen
import com.example.projetopa.ui.profile.ProfileSelectScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ProfileSelect.route
    ) {
        composable(Screen.ProfileSelect.route) {
            ProfileSelectScreen(
                onNavigateToSenior = { navController.navigate(Screen.Home.route) },
                onNavigateToCrianca = { navController.navigate(Screen.CriancaHome.route) },
                onNavigateToCuidador = { navController.navigate(Screen.CuidadorHome.route) },
                onCreateNewProfile = { navController.navigate(Screen.CreateProfile.route) }
            )
        }

        composable(Screen.CreateProfile.route) {
            CreateProfileScreen(
                onBackClick = { navController.popBackStack() },
                onProfileCreatedSenior = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.ProfileSelect.route) { inclusive = false }
                    }
                },
                onProfileCreatedCrianca = {
                    navController.navigate(Screen.CriancaHome.route) {
                        popUpTo(Screen.ProfileSelect.route) { inclusive = false }
                    }
                },
                onProfileCreatedCuidador = {
                    navController.navigate(Screen.CuidadorHome.route) {
                        popUpTo(Screen.ProfileSelect.route) { inclusive = false }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToCuidados = { navController.navigate(Screen.Cuidados.route) },
                onNavigateToMeuDia = { navController.navigate(Screen.MeuDia.route) },
                onNavigateToPerguntar = { navController.navigate(Screen.Perguntar.route) },
                onNavigateToAjuda = { navController.navigate(Screen.Ajuda.route) },
                onNavigateToMedication = { navController.navigate(Screen.MedicationDetail.route) }
            )
        }

        composable(Screen.CriancaHome.route) {
            CriancaHomeScreen(
                onChangeProfileClick = { navController.navigate(Screen.ProfileSelect.route) }
            )
        }

        composable(Screen.CuidadorHome.route) {
            CuidadorHomeScreen(
                onChangeProfileClick = { navController.navigate(Screen.ProfileSelect.route) },
                onPlanoClick = { id -> navController.navigate(Screen.MeuDia.dePerfil(id)) },
                onGuidesClick = { navController.navigate(Screen.Cuidados.route) }
            )
        }

        composable(Screen.Cuidados.route) {
            CuidadosScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.MeuDia.PATTERN,
            arguments = listOf(
                navArgument("perfilId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) {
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
