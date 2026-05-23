package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.data.FirebaseSetup
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MainScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    FirebaseSetup.initialize(this)
    setContent {
      MyApplicationTheme {
        val viewModel: com.example.viewmodel.MainViewModel = viewModel()
        val user by viewModel.currentUser.collectAsState()
        val navController = rememberNavController()

        NavHost(
            navController = navController, 
            startDestination = if (user == null) "login" else "main"
        ) {
            composable("login") {
                LoginScreen(viewModel) {
                    navController.navigate("main") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            }
            composable("main") {
                MainScreen(viewModel)
            }
        }
      }
    }
  }
}

