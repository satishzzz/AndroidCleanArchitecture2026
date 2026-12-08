package com.example.mvvm_demo.domain.repository

import com.example.mvvm_demo.data.remote.dto.CoinDetailDto
import com.example.mvvm_demo.data.remote.dto.CoinDto
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginReqDto
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginResDto
import com.example.mvvm_demo.domain.model.LoginUserModel
import com.example.mvvm_demo.domain.model.ProfileUser

interface CoinRepository {

    suspend fun getCoins(): List<CoinDto>

    suspend fun getCoinById(coinId: String): CoinDetailDto
    suspend fun login(req: LoginReqDto): LoginUserModel
    suspend fun getProfile(): Result<ProfileUser>
}