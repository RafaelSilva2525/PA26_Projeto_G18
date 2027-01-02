package com.example.projetopa.ui.navigation

sealed class Screen(val route: String, val title: String) {
    object ProfileSelect : Screen("profile_select", "Seleção de Perfil")
    object CreateProfile : Screen("create_profile", "Criar Perfil")
    object Home : Screen("home", "Início Sénior")
    object CriancaHome : Screen("crianca_home", "Início Criança")
    object CuidadorHome : Screen("cuidador_home", "Início Cuidador")
    object Cuidados : Screen("cuidados", "Cuidados")
    object MeuDia : Screen("meu_dia", "O meu dia") {
        const val PATTERN = "meu_dia?perfilId={perfilId}"
        fun dePerfil(perfilId: Long) = "meu_dia?perfilId=$perfilId"
    }
    object Perguntar : Screen("perguntar", "Perguntar")
    object Ajuda : Screen("ajuda", "Ajuda")
    object MedicationDetail : Screen("medication_detail", "Medicação")
}
