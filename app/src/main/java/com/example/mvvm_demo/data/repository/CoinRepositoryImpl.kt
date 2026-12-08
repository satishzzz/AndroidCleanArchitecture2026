package com.example.mvvm_demo.data.repository

import com.example.mvvm_demo.data.remote.ApiService
import com.example.mvvm_demo.data.remote.dto.CoinDetailDto
import com.example.mvvm_demo.data.remote.dto.CoinDto
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginReqDto
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginResDto
import com.example.mvvm_demo.data.remote.dto.login_dto.toLoginUserModel
import com.example.mvvm_demo.domain.model.LoginUserModel
import com.example.mvvm_demo.domain.model.ProfileUser
import com.example.mvvm_demo.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: ApiService
) : CoinRepository {

    override suspend fun getCoins(): List<CoinDto> {
        return api.getCoins()
    }

    override suspend fun getCoinById(coinId: String): CoinDetailDto {
        return api.getCoinById(coinId)
    }

    override suspend fun login(req: LoginReqDto): LoginUserModel {
       return api.login(request = req).toLoginUserModel()
    }

    override suspend fun getProfile(): Result<ProfileUser> {
        TODO("Not yet implemented")
    }
}