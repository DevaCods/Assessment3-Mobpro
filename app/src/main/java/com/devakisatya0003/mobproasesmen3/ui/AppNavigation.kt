package com.devakisatya0003.mobproasesmen3.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devakisatya0003.mobproasesmen3.ui.add.AddStoryScreen
import com.devakisatya0003.mobproasesmen3.ui.auth.AuthViewModel
import com.devakisatya0003.mobproasesmen3.ui.auth.LoginScreen
import com.devakisatya0003.mobproasesmen3.ui.detail.DetailScreen
import com.devakisatya0003.mobproasesmen3.ui.home.HomeScreen
import com.devakisatya0003.mobproasesmen3.ui.profile.ProfileScreen
import com.devakisatya0003.mobproasesmen3.utils.ViewModelFactory
import kotlinx.coroutines.flow.first

object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val DETAIL = "detail/{storyId}"
    const val ADD_STORY = "add_story"
    const val PROFILE = "profile"

    fun detail(storyId: String) = "detail/$storyId"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val authViewModel: AuthViewModel = viewModel(factory = factory)

    var startDestination by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        val token = authViewModel.getToken().first()
        startDestination = if (token.isNotEmpty()) Routes.HOME else Routes.LOGIN
    }

    if (startDestination == null) {
        return
    }

    NavHost(navController = navController, startDestination = startDestination!!) {
        composable(Routes.LOGIN) {
            android.util.Log.d("NAV_DEBUG", "Rendering LOGIN composable")
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                viewModel = authViewModel
            )
        }
        composable(Routes.HOME) {
            android.util.Log.d("NAV_DEBUG", "Rendering HOME composable")
            HomeScreen(
                onNavigateToDetail = { storyId ->
                    navController.navigate(Routes.detail(storyId))
                },
                onNavigateToAdd = {
                    navController.navigate(Routes.ADD_STORY)
                },
                onNavigateToProfile = {
                    navController.navigate(Routes.PROFILE)
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.DETAIL) { backStackEntry ->
            android.util.Log.d("NAV_DEBUG", "Rendering DETAIL composable")
            val storyId = backStackEntry.arguments?.getString("storyId") ?: ""
            DetailScreen(
                storyId = storyId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Routes.ADD_STORY) {
            android.util.Log.d("NAV_DEBUG", "Rendering ADD_STORY composable")
            AddStoryScreen(
                onNavigateBack = { navController.popBackStack() },
                onSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }
        composable(Routes.PROFILE) {
            android.util.Log.d("NAV_DEBUG", "Rendering PROFILE composable")
            ProfileScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    authViewModel.resetState()
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}