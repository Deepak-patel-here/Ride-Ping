package com.deepakjetpackcompose.rideping.ui.naviagtion

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.deepakjetpackcompose.rideping.ui.screens.HomeScreen
import com.deepakjetpackcompose.rideping.ui.screens.LoginScreen
import com.deepakjetpackcompose.rideping.ui.screens.OnBoardingScreen
import com.deepakjetpackcompose.rideping.ui.screens.SignUpScreen
import com.deepakjetpackcompose.rideping.ui.viewmodels.AuthState
import com.deepakjetpackcompose.rideping.ui.viewmodels.AuthViewModel

@Composable
fun NavApp(modifier: Modifier = Modifier, authViewModel: AuthViewModel = hiltViewModel()) {

    val navController = rememberNavController()
    val authState = authViewModel.authState.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        authViewModel.checkuser()
    }
    val startDestination = if (authState.value== AuthState.Success) Routes.Home else Routes.OnBoarding

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable<Routes.OnBoarding>(
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(700)
                )
            }
        ) {
            OnBoardingScreen(onFinish = {
                navController.navigate(Routes.Login) {
                    popUpTo(Routes.OnBoarding) {
                        inclusive = true
                    }
                }
            }, modifier = modifier)
        }

        composable<Routes.Login> (
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(700)
                )
            }
        ){
            LoginScreen(
                onLoginClick = { email, password ->
                    authViewModel.login(email = email, password = password)
                },
                onSignUpClick = { navController.navigate(Routes.Signup) },
                onForgetPasswordClick = {},
                navController = navController
            )
        }

        composable<Routes.Signup> (
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(700)
                )
            }
        ){
            SignUpScreen(
                onSignUpClick = { name, email, password ->
                    authViewModel.signUp(name = name, email = email, password = password)
                },
                onLoginClick = { navController.navigate(Routes.Login) },
                navController = navController
            )
        }
        composable<Routes.Home>(
            enterTransition = {
                slideIntoContainer(
                    towards = AnimatedContentTransitionScope.SlideDirection.Right,
                    animationSpec = tween(700)
                )
            }

        ) {
            HomeScreen()

        }
    }

}