package com.project.famlens.ui.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.project.famlens.ui.theme.auth.LoginScreen
import com.project.famlens.ui.theme.auth.RegisterScreen
import com.project.famlens.ui.theme.auth.WelcomeScreen

@Composable
fun AppNavGraph(){
    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = AppRoute.WELCOME){
        composable ( AppRoute.WELCOME ){
            WelcomeScreen(
                onLoginClick = {
                    navController.navigate(AppRoute.LOGIN)
                },
                onRegisterClick = {
                    navController.navigate(AppRoute.REGISTER)
                }
            )
        }

        composable ( AppRoute.LOGIN){

        }

        composable (AppRoute.REGISTER) {

        }

        composable (AppRoute.HOME) {
            Text("Home Screen")
        }
    }
}