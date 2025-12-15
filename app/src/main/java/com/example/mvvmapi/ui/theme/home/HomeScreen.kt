package com.example.mvvmapi.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mvvmapi.viewmodel.UserViewModel

@Composable
fun HomeScreen(viewModel: UserViewModel) {
    val user = viewModel.userState.collectAsState().value

    Column(Modifier.padding(20.dp)) {
        Text("Welcome, ${user?.name}")
        Text("Email: ${user?.email}")
    }
}
