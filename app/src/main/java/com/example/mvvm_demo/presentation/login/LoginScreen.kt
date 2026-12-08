package com.example.mvvm_demo.presentation.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = hiltViewModel()
) {

    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {

        OutlinedTextField(
            value = uiState.value.email,
            onValueChange = {
                viewModel.onEvent(
                    LoginEvent.EmailChanged(it)
                )
            },
            label = {
                Text(text = "Email")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = uiState.value.password,
            onValueChange = {
                viewModel.onEvent(
                    LoginEvent.PasswordChanged(it)
                )
            },
            label = {
                Text(text = "Password")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                viewModel.onEvent(
                    LoginEvent.LoginClicked
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(text = "Login")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth()
        ) { Text(text = "Register User!") }
        Spacer(modifier = Modifier.height(16.dp))

        if (uiState.value.isLoading) {

            CircularProgressIndicator()
        }

        uiState.value.errorMessage?.let { message ->

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = message,
                color = Color.Red
            )
        }

        uiState.value.user?.let { user ->

            Spacer(modifier = Modifier.height(12.dp))

            Text(text = "Welcome ${user.name}")
        }
    }
}