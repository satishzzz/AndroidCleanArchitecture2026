package com.example.mvvm_demo.data.repository

import com.example.mvvm_demo.data.remote.CoinPaprikaApi
import com.example.mvvm_demo.data.remote.dto.CoinDetailDto
import com.example.mvvm_demo.data.remote.dto.CoinDto
import com.example.mvvm_demo.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: CoinPaprikaApi
) : CoinRepository {

    override suspend fun getCoins(): List<CoinDto> {
        return api.getCoins()
    }

    override suspend fun getCoinById(coinId: String): CoinDetailDto {
        return api.getCoinById(coinId)
    }
}