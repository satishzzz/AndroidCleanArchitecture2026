package com.example.mvvm_demo.domain.model

data class LoginUserModel(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val refreshToken: String
)
