package com.example.mvvm_demo.temp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
// This class code is updated one and only some code is inside the login folder
// for e.g onEvent function and need to merge MutableSharedFlow code
class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    // below code is used for one time event for eg show toast, navigate to another screen
    private val _effect = MutableSharedFlow<LoginUiEffects>()
    val effect: SharedFlow<LoginUiEffects> = _effect.asSharedFlow()

    fun onEvent(event: LoginUiEvent) {
        when (event) {
            is LoginUiEvent.EmailChanged -> {
                _uiState.update {
                    it.copy(
                        email = event.newEmail,
                        emailError = null
                    )
                }
            }

            is LoginUiEvent.PasswordChanged -> {
               _uiState.update {
                   it.copy(
                       password = event.newPassword,
                       passwordError = null
                   )
               }
            }
            is LoginUiEvent.TogglePasswordVisibility -> {
                _uiState.update {
                    it.copy(
                        isPasswordVisible = !it.isPasswordVisible
                    )
                }
            }
            is LoginUiEvent.LoginClicked -> {
                login()

            }

            else -> {}
        }
    }

    private fun login() {
        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true)
            }

            delay(2000)

            _uiState.update {
                it.copy(isLoading = false)
            }

            _effect.emit(
                LoginUiEffects.NavigateToHome
            )
        }
    }

}