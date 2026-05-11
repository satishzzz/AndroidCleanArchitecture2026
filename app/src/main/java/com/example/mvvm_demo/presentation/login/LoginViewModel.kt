package com.example.mvvm_demo.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvm_demo.common.Resource
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginReqDto
import com.example.mvvm_demo.domain.use_case.get_login.GetLoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: GetLoginUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())

    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEvent(event: LoginEvent) {

        when (event) {

            is LoginEvent.EmailChanged -> {

                _uiState.update {
                    it.copy(
                        email = event.newEmail
                    )
                }
            }

            is LoginEvent.PasswordChanged -> {

                _uiState.update {
                    it.copy(
                        password = event.newPassword
                    )
                }
            }

            LoginEvent.LoginClicked -> {
                login()
            }

            else -> {}
        }
    }

    private fun login() {

        viewModelScope.launch {
            loginUseCase(
                LoginReqDto(
                    email = _uiState.value.email,
                    password = _uiState.value.password
                )
            ).collect { result ->

                when (result) {

                    is Resource.Loading -> {

                        _uiState.update {
                            it.copy(
                                isLoading = true,
                                errorMessage = null
                            )
                        }
                    }

                    is Resource.Success -> {

                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                user = result.data,
                                errorMessage = null
                            )
                        }
                    }

                    is Resource.Error -> {

                        _uiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = result.message
                            )
                        }
                    }

                    else -> {}
                }
            }
        }
    }
}