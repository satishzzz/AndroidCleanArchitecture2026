package com.example.mvvm_demo.domain.use_case.get_login

import com.example.mvvm_demo.common.Resource
import com.example.mvvm_demo.data.remote.dto.login_dto.LoginReqDto
import com.example.mvvm_demo.domain.model.LoginUserModel
import com.example.mvvm_demo.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetLoginUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(reqDto: LoginReqDto): Flow<Resource<LoginUserModel>> = flow {
        try {
            emit(Resource.Loading<LoginUserModel>())
            val coins = repository.login(reqDto)
            emit(Resource.Success<LoginUserModel>(data = coins))
        } catch(e: HttpException) {
            emit(Resource.Error<LoginUserModel>(e.localizedMessage ?: "An unexpected error occurred"))
        } catch(e: IOException) {
            emit(Resource.Error<LoginUserModel>("Couldn't reach server. Check your internet connection."))
        }
    }
}