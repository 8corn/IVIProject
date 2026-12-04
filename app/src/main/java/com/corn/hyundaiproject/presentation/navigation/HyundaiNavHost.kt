package com.corn.hyundaiproject.presentation.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.corn.hyundaiproject.presentation.screen.HomeScreen
import com.corn.hyundaiproject.presentation.screen.MainScreen
import com.corn.hyundaiproject.presentation.screen.PhoneScreen
import com.corn.hyundaiproject.presentation.screen.ProjectionScreen
import com.corn.hyundaiproject.presentation.screen.RadioScreen
import com.corn.hyundaiproject.presentation.screen.SearchScreen
import com.corn.hyundaiproject.presentation.screen.SettingScreen
import com.corn.hyundaiproject.presentation.screen.VehicleStatusBar
import com.corn.hyundaiproject.presentation.screen.VoiceMemoScreen
import com.corn.hyundaiproject.presentation.viewModel.CarViewModel
import com.corn.hyundaiproject.presentation.viewModel.MainViewModel

@Composable
fun HyundaiNavHost(
    navController: NavHostController,
    startDestination: String = "launcher",
    carViewModel: CarViewModel = hiltViewModel()
) {
    val outsideTemp by carViewModel.outsideTemperature.collectAsState()

    Column (
        modifier = Modifier
            .fillMaxSize()
    ) {
        VehicleStatusBar(outsideTemp = outsideTemp)

        NavHost(
            modifier = Modifier
                .weight(1f),
            navController = navController,
            startDestination = startDestination,
            enterTransition = { fadeIn() },
            exitTransition = { fadeOut() },
            popEnterTransition = { fadeIn() },
            popExitTransition = { fadeOut() },
        ) {
            composable("launcher") {
                HomeScreen(
                    onAppClick = { route ->
                        when (route) {
                            "map_screen" -> navController.navigate("main")
                            "search_screen" -> navController.navigate("search")
                            "radio_screen" -> navController.navigate("radio")
                            "phone_screen" -> navController.navigate("phone")
                            "projection_screen" -> navController.navigate("projection")
                            "voice_screen" -> navController.navigate("voice")
                            "setting_screen" -> navController.navigate("settings")
                            else -> {
                                // TODO: 다른 화면 대기
                            }
                        }
                    }
                )
            }
            composable("main") {
                VehicleNavGraph(
                    onHomeClick = {
                        navController.popBackStack(
                            route = "launcher",
                            inclusive = false
                        )
                    }
                )
                //            MainScreen(
                //                onSettingsClick = {
                //                    navController.navigate("settings")
                //                },
                //                onHomeClick = {
                //                    navController.popBackStack(
                //                        route = "launcher",
                //                        inclusive = false
                //                    )
                //                }
                //            )
            }
            composable("search") {
                val mainViewModel: MainViewModel = hiltViewModel()

                SearchScreen(
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onRouteSelect = { destination ->
                        mainViewModel.startNavigation(destination)
                        navController.navigate("main") {
                            popUpTo("launcher")
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable("radio") {
                RadioScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable("phone") {
                PhoneScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable("projection") {
                ProjectionScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable("voice") {
                VoiceMemoScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable("settings") {
                SettingScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}