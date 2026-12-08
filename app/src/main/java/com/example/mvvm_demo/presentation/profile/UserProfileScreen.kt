package com.example.mvvm_demo.presentation.profile

import androidx.compose.runtime.Composable

// ui/profile/UserProfileScreen.kt
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun UserProfileScreen(
    viewModel: UserProfileViewModel,
    onNavigateBack: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val state by viewModel.uiState.collectAsState()

    // Trigger initial state load
    LaunchedEffect(Unit) {
        viewModel.handleIntent(UserProfileIntent.LoadProfile)
    }

    // Handle incoming MVI Side Effects safely
    LaunchedEffect(viewModel.uiEffect) {
        viewModel.uiEffect.collect { effect ->
            when (effect) {
                is UserProfileUiEffect.NavigateBack -> onNavigateBack()
                is UserProfileUiEffect.ShowSnackBar -> snackbarHostState.showSnackbar(effect.message)
            }
        }
    }

    Box(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        if (state.isLoading) {
            CircularProgressIndicator()
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "User: ${state.userName}", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = state.email,
                    onValueChange = { viewModel.handleIntent(UserProfileIntent.EmailChanged(it)) },
                    label = { Text("Email") },
                    enabled = !state.isSaving
                )
                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { viewModel.handleIntent(UserProfileIntent.SaveClicked) },
                    enabled = !state.isSaving
                ) {
                    if (state.isSaving) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                    } else {
                        Text("Save Changes")
                    }
                }
            }
        }
    }
}
