package com.example.bai_tap_tuan04

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun MyAppNavigation() {
    val navController = rememberNavController()

    // NavHost đăng ký "địa chỉ" cho từng màn hình
    // Vì tất cả các hàm (SplashScreen, OnboardingScreen1,...)
    // đều nằm trong cùng package, chúng ta không cần import
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController = navController)
        }
        composable("onboarding1") {
            OnboardingScreen1(navController = navController)
        }
        composable("onboarding2") {
            OnboardingScreen2(navController = navController)
        }
        composable("onboarding3") {
            OnboardingScreen3(navController = navController)
        }
        composable("home") {
            HomeScreen()
        }
    }
}