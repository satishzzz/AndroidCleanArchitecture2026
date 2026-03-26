package com.example.mvvm_demo

import com.example.mvvm_demo.LocationInteractor
import com.example.mvvm_demo.data.remote.CoinPaprikaApi
import okhttp3.mockwebserver.MockWebServer

class MyMockWebServer {
    private val mockWebServer = MockWebServer
    private lateinit var apiService: CoinPaprikaApi
    private lateinit var locationInteractor: LocationInteractor

}