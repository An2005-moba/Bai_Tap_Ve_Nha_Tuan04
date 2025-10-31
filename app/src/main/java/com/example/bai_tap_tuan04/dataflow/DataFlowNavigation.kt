package com.example.bai_tap_tuan04.dataflow

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun DataFlowNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "forgot_password" // 1. Màn hình bắt đầu
    ) {

        // --- Màn 1: Forgot Password ---
        // Địa chỉ (route) đơn giản
        composable("forgot_password") {
            // Chúng ta sẽ code màn hình này ở bước sau
            // Nó sẽ nhận navController để có thể chuyển đi
            ForgotPasswordScreen(navController = navController)
        }

        // --- Màn 2: Verification ---
        // YÊU CẦU DATA FLOW: Cần nhận "email"
        // Ta định nghĩa địa chỉ là "verification/{email}"
        // {email} là một "tham số" (argument)
        composable(
            route = "verification/{email}",
            arguments = listOf(navArgument("email") { type = NavType.StringType })
        ) { navBackStackEntry ->
            // Lấy email ra từ tham số
            val email = navBackStackEntry.arguments?.getString("email") ?: ""

            // Chúng ta sẽ code màn hình này sau
            // Ta truyền email nhận được vào cho nó
            VerificationScreen(navController = navController, email = email)
        }

        // --- Màn 3: Reset Password ---
        // YÊU CẦU DATA FLOW: Cần nhận "email" (để lát nữa gửi đi cùng mật khẩu)
        composable(
            route = "reset_password/{email}",
            arguments = listOf(navArgument("email") { type = NavType.StringType })
        ) { navBackStackEntry ->
            // Lấy email ra từ tham số
            val email = navBackStackEntry.arguments?.getString("email") ?: ""

            // Chúng ta sẽ code màn hình này sau
            ResetPasswordScreen(navController = navController, email = email)
        }

        // --- Màn 4: Confirm ---
        // YÊU CẦU DATA FLOW: Cần nhận "email" VÀ "password"
        // Ta định nghĩa địa chỉ là "confirm/{email}/{password}"
        composable(
            route = "confirm/{email}/{password}",
            arguments = listOf(
                navArgument("email") { type = NavType.StringType },
                navArgument("password") { type = NavType.StringType }
            )
        ) { navBackStackEntry ->
            // Lấy cả 2 tham số ra
            val email = navBackStackEntry.arguments?.getString("email") ?: ""
            val password = navBackStackEntry.arguments?.getString("password") ?: ""

            // Chúng ta sẽ code màn hình này sau
            ConfirmScreen(navController = navController, email = email, password = password)
        }
    }
}