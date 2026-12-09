package com.example.myapplication1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.myapplication1.ui.characters.CharactersScreen
import com.example.myapplication1.ui.detail.CharacterDetailScreen

object Routes {
    const val CHARACTERS = "characters"
    const val DETAIL = "character/{characterId}"
    fun detail(id: Int) = "character/$id"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.CHARACTERS) {

        composable(Routes.CHARACTERS) {
            CharactersScreen(
                onCharacterClick = { id -> navController.navigate(Routes.detail(id)) }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("characterId") { type = NavType.IntType })
        ) { entry ->
            val id = entry.arguments?.getInt("characterId") ?: 0
            CharacterDetailScreen(
                characterId = id,
                onBack = { navController.popBackStack() }
            )
        }
    }
}