package com.example.mvvm_demo.presentation.profile

// MVI Side Effects (One-time events that don't alter permanent state)
sealed interface UserProfileUiEffect {
    data class ShowSnackBar(val message: String) : UserProfileUiEffect
    data object NavigateBack : UserProfileUiEffect
}
