package com.example.mvvmapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.mvvmapi.ui.home.HomeScreen
import com.example.mvvmapi.ui.login.LoginScreen
import com.example.mvvmapi.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = UserViewModel()

        setContent {
            var loggedIn by remember { mutableStateOf(false) }

            if (!loggedIn)
                LoginScreen(viewModel) { loggedIn = true }
            else
                HomeScreen(viewModel)
        }
    }
}