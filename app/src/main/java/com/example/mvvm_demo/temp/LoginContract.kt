package com.example.mvvm_demo.temp

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isPasswordVisible: Boolean = false,
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoginButtonEnabled: Boolean = false
)

sealed interface LoginUiEvent {
    data class EmailChanged(val newEmail: String) : LoginUiEvent
    data class PasswordChanged(val newPassword: String) : LoginUiEvent
    data object TogglePasswordVisibility : LoginUiEvent
    data object LoginClicked : LoginUiEvent
}

sealed interface LoginUiEffects {
    data object NavigateToHome : LoginUiEffects
    data class ShowToast(val message: String) : LoginUiEffects
}
