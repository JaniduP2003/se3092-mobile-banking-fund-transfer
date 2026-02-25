package com.example.mobilebankingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mobilebankingapp.navigation.AppNavigation
import com.example.mobilebankingapp.ui.theme.MobileBankingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MobileBankingAppTheme {
                AppNavigation()
            }
        }
    }
}
