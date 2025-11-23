package com.paopeye.roomcacheremote.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.paopeye.roomcacheremote.ui.screen.pokemonlistscreen.PokemonListScreen

@Composable
fun MyNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = "list"
    ) {
        composable("list") {
            PokemonListScreen(navController)
        }
    }
}
