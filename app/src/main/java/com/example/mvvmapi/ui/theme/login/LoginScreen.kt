package com.example.mvvmapi.ui.login

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mvvmapi.viewmodel.UserViewModel

@Composable
fun LoginScreen(viewModel: UserViewModel, onLoginSuccess: () -> Unit) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(Modifier.padding(20.dp)) {

        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        Spacer(Modifier.height(10.dp))

        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
        Spacer(Modifier.height(20.dp))

        Button(onClick = { viewModel.login(email, password) }) {
            Text("Login")
        }

        val user = viewModel.userState.collectAsState().value
        if (user != null) onLoginSuccess()
    }
}
