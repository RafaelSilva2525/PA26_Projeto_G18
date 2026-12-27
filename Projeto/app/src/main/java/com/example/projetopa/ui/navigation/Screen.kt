package com.example.projetopa.ui.navigation

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Início")
    object Cuidados : Screen("cuidados", "Cuidados")
    object MeuDia : Screen("meu_dia", "O meu dia")
    object Perguntar : Screen("perguntar", "Perguntar")
    object Ajuda : Screen("ajuda", "Ajuda")
    object MedicationDetail : Screen("medication_detail", "Medicação")
}
