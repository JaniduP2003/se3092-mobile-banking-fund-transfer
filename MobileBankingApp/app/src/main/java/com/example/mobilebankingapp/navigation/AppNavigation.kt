package com.example.mobilebankingapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mobilebankingapp.ui.screens.ConfirmationScreen
import com.example.mobilebankingapp.ui.screens.DashboardScreen
import com.example.mobilebankingapp.ui.screens.FundTransferScreen
import com.example.mobilebankingapp.ui.screens.LoginScreen
import com.example.mobilebankingapp.ui.screens.ResultScreen
import com.example.mobilebankingapp.ui.screens.SplashScreen
import java.net.URLDecoder
import java.net.URLEncoder

object Routes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val DASHBOARD = "dashboard"
    const val FUND_TRANSFER = "fund_transfer"
    const val CONFIRMATION = "confirmation/{recipientName}/{accountNumber}/{amount}/{note}"
    const val SUCCESS = "result/success/{recipientName}/{amount}"
    const val ERROR = "result/error/{recipientName}/{amount}"
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.SPLASH) {

        composable(Routes.SPLASH) {
            SplashScreen(
                onSplashFinished = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                onTransferClick = {
                    navController.navigate(Routes.FUND_TRANSFER)
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.DASHBOARD) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.FUND_TRANSFER) {
            FundTransferScreen(
                onConfirm = { name, account, amount, note ->
                    val encodedName = URLEncoder.encode(name, "UTF-8")
                    val encodedNote = URLEncoder.encode(note.ifBlank { "-" }, "UTF-8")
                    navController.navigate("confirmation/$encodedName/$account/$amount/$encodedNote")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.CONFIRMATION,
            arguments = listOf(
                navArgument("recipientName") { type = NavType.StringType },
                navArgument("accountNumber") { type = NavType.StringType },
                navArgument("amount") { type = NavType.StringType },
                navArgument("note") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val recipientName = URLDecoder.decode(
                backStackEntry.arguments?.getString("recipientName") ?: "", "UTF-8"
            )
            val accountNumber = backStackEntry.arguments?.getString("accountNumber") ?: ""
            val amount = backStackEntry.arguments?.getString("amount") ?: ""
            val note = URLDecoder.decode(
                backStackEntry.arguments?.getString("note") ?: "", "UTF-8"
            ).let { if (it == "-") "" else it }

            ConfirmationScreen(
                recipientName = recipientName,
                accountNumber = accountNumber,
                amount = amount,
                note = note,
                onConfirmTransfer = {
                    val encodedName = URLEncoder.encode(recipientName, "UTF-8")
                    // Simulate: amounts > 100,000 fail (insufficient balance)
                    val transferAmount = amount.toDoubleOrNull() ?: 0.0
                    if (transferAmount <= 125450.00) {
                        navController.navigate("result/success/$encodedName/$amount") {
                            popUpTo(Routes.DASHBOARD)
                        }
                    } else {
                        navController.navigate("result/error/$encodedName/$amount") {
                            popUpTo(Routes.DASHBOARD)
                        }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Routes.SUCCESS,
            arguments = listOf(
                navArgument("recipientName") { type = NavType.StringType },
                navArgument("amount") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val recipientName = URLDecoder.decode(
                backStackEntry.arguments?.getString("recipientName") ?: "", "UTF-8"
            )
            val amount = backStackEntry.arguments?.getString("amount") ?: ""

            ResultScreen(
                isSuccess = true,
                recipientName = recipientName,
                amount = amount,
                onBackToDashboard = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.DASHBOARD) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.ERROR,
            arguments = listOf(
                navArgument("recipientName") { type = NavType.StringType },
                navArgument("amount") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val recipientName = URLDecoder.decode(
                backStackEntry.arguments?.getString("recipientName") ?: "", "UTF-8"
            )
            val amount = backStackEntry.arguments?.getString("amount") ?: ""

            ResultScreen(
                isSuccess = false,
                recipientName = recipientName,
                amount = amount,
                onBackToDashboard = {
                    navController.navigate(Routes.DASHBOARD) {
                        popUpTo(Routes.DASHBOARD) { inclusive = true }
                    }
                }
            )
        }
    }
}
