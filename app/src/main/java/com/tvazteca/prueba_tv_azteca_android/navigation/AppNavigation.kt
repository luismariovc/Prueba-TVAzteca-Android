package com.tvazteca.prueba_tv_azteca_android.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tvazteca.prueba_tv_azteca_android.common.constants.Constants
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui.CatalogScreen
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.ui.DetailScreen
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel.CatalogViewModel
import com.tvazteca.prueba_tv_azteca_android.features.main.presentation.viewmodel.DetailViewModel

object Routes {
    fun detail(filmId: String) = "detail/$filmId"
}

@Composable
fun AppNavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Constants.CATALOG,
        modifier = modifier
    ) {
        composable(Constants.CATALOG) {
            val viewModel: CatalogViewModel = hiltViewModel()
            CatalogScreen(
                viewModel = viewModel,
                onFilmClick = { filmId -> navController.navigate(Routes.detail(filmId)) }
            )
        }
        composable(
            route = Constants.DETAIL,
            arguments = listOf(navArgument(Constants.ARG_FILM_ID) { type = NavType.StringType })
        ) { backStackEntry ->
            val viewModel: DetailViewModel = hiltViewModel(backStackEntry)
            DetailScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
