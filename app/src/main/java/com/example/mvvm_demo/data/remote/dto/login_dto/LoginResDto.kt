package com.example.mvvm_demo.data.remote.dto.login_dto

import com.example.mvvm_demo.domain.model.LoginUserModel
import com.google.gson.annotations.SerializedName

data class LoginResDto(
    val status: Boolean,
    val message: String,
    val token: String,
    @SerializedName("refresh_token")
    val refreshToken: String,
    val user: UserDto
)

data class UserDto(
    val id: Int,
    val name: String,
    val email: String,
    val phone: String,
    val address: String,
    val updated_at: String
)

// make mapper with LoginUserModel
fun LoginResDto.toLoginUserModel(): LoginUserModel {
    return LoginUserModel(
        id = user.id,
        name = user.name,
        email = user.email,
        phone = user.phone,
        refreshToken = refreshToken
    )
}
