package com.example.mvvm_demo.data.mapper

import com.example.mvvm_demo.data.remote.dto.CoinDetailDto
import com.example.mvvm_demo.data.remote.dto.CoinDto
import com.example.mvvm_demo.domain.model.Coin
import com.example.mvvm_demo.domain.model.CoinDetail

fun CoinDto.toCoin(): Coin {
    return Coin(
        id = id,
        isActive = isActive,
        name = name,
        rank = rank,
        symbol = symbol
    )
}

fun CoinDetailDto.toCoinDetail(): CoinDetail {
    return CoinDetail(
        coinId = id,
        name = name,
        description = description,
        symbol = symbol,
        rank = rank,
        isActive = isActive,
        tags = tags.map { it.name },
        team = team
    )
}
