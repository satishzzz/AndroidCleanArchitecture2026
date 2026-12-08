package com.example.mvvm_demo.domain.use_case.token

import com.example.mvvm_demo.domain.repository.SecureStorageRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAuthTokenUseCase @Inject constructor(
    private val repository: SecureStorageRepository
) {
    operator fun invoke(): Flow<String?> =
        repository.getString(SaveAuthTokenUseCase.KEY_AUTH_TOKEN)
}