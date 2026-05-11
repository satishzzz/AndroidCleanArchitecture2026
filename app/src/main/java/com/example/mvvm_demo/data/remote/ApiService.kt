package com.example.mvvm_demo.data.remote

import com.example.mvvm_demo.data.remote.dto.CoinDetailDto
import com.example.mvvm_demo.data.remote.dto.CoinDto
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginReqDto
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginResDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("coins")
    suspend fun getCoins(): List<CoinDto>

    @GET("coins/{coinId}")
    suspend fun getCoinById(@Path("coinId") coinId: String): CoinDetailDto

    @GET("search")
    suspend fun getCoinSearch(
        @Query("q") query: String
    )

    @POST(value = "login")
    suspend fun login(@Body request: LoginReqDto): LoginResDto
}