package com.paopeye.roomcacheremote.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.paopeye.roomcacheremote.ui.screen.pokemonlistscreen.PokemonListScreen

@Composable
fun MyNavGraph() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            PokemonListScreen(navController)
        }
//        composable(
//            route = "detail/{name}/{id}",
//            arguments = listOf(
//                navArgument("name") { type = NavType.StringType },
//                navArgument("id") { type = NavType.IntType }
//            )
//        ) { backStackEntry ->
//            val name = backStackEntry.arguments?.getString("name") ?: ""
//            val id = backStackEntry.arguments?.getInt("id") ?: 1
//            PokemonDetailScreen(navController, name, id)
//        }
    }
}
