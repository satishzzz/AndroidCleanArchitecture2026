package com.example.mvvm_demo.presentation.profile

import androidx.compose.runtime.Composable

@Composable
fun ProfileUi() {
    fun renderUi(state: ProfileUiState) {
        // The compiler forces exhaustiveness here. No 'else' branch is required!
        when (state) {
            ProfileUiState.Idle -> {
                println("Show blank placeholder or a 'Fetch Data' button.")
            }

            ProfileUiState.Loading -> {
                println("Show a spinning loading indicator on screen.")
            }

            is ProfileUiState.Success -> {
                // Smart casting lets us access variables directly without explicit casting
                println("Render Profile: ${state.username} with ${state.followersCount} followers.")
            }

            is ProfileUiState.Error -> {
                println("Show error dialogue or snackbar: ${state.message}")
            }
        }
    }
}