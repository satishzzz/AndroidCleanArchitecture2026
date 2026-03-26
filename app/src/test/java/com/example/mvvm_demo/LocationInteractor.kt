package com.example.mvvm_demo

import com.example.mvvm_demo.data.remote.CoinPaprikaApi

class LocationInteractor(private val apiService: CoinPaprikaApi) {
    suspend fun execute() = apiService.getCoinById("coinID")
}