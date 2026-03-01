package com.example.mvvm_demo.domain.use_case.get_coin

import com.example.mvvm_demo.common.Resource
import com.example.mvvm_demo.data.remote.dto.toCoinDetail
import com.example.mvvm_demo.domain.model.CoinDetail
import com.example.mvvm_demo.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetCoinUseCase @Inject constructor(
    // 1. we ae not using @inject because inside the module we used @provide for best practices,
    // 2. If you want to use  @inject, then first remove @provides for best practices
    // in above only one be used and we are using first one.
    private val repository: CoinRepository
) {
    operator fun invoke(coinId: String): Flow<Resource<CoinDetail>> = flow {
        try {
            emit(Resource.Loading<CoinDetail>())
            val coin = repository.getCoinById(coinId).toCoinDetail()
            emit(Resource.Success<CoinDetail>(coin))
        } catch(e: HttpException) {
            emit(Resource.Error<CoinDetail>(e.localizedMessage ?: "An unexpected error occurred"))
        } catch(e: IOException) {
            emit(Resource.Error<CoinDetail>("Couldn't reach server. Check your internet connection."))
        }
    }
}