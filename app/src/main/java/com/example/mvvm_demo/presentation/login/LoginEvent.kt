package com.example.mvvm_demo.presentation.login

sealed class LoginEvent {
    data class EmailChanged(val newEmail: String) : LoginEvent()
    data class PasswordChanged(val newPassword: String) : LoginEvent()
    data object LoginClicked : LoginEvent()
}