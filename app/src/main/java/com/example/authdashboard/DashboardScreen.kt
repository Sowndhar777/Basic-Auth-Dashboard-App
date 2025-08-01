package com.example.authdashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DashboardScreen(viewModel: UserViewModel = viewModel()) {
    when (val state = viewModel.userState.collectAsState().value) {
        is ApiState.Loading -> Box(
            Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

        is ApiState.Success -> LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(state.data) { user ->
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text("Name: ${user.name}")
                        Text("Email: ${user.email}")
                        Text("City: ${user.address.city}")
                    }
                }
            }
        }

        is ApiState.Error -> Box(
            Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(text = state.msg, color = MaterialTheme.colorScheme.error)
        }
    }
}