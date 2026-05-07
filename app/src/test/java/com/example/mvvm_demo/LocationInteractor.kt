package com.example.mvvm_demo

import com.example.mvvm_demo.data.remote.ApiService

class LocationInteractor(private val apiService: ApiService) {
    suspend fun execute() = apiService.getCoinById("coinID")
}