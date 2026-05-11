package com.example.mvvm_demo.presentation.login

import com.example.mvvm_demo.domain.model.LoginUserModel

data class LoginUiState(

    val email: String = "",

    val password: String = "",

    val isLoading: Boolean = false,

    val user: LoginUserModel? = null,

    val errorMessage: String? = null
)
