package com.example.mvvm_demo.domain.use_case.token

import com.example.mvvm_demo.domain.repository.SecureStorageRepository
import javax.inject.Inject

class SaveAuthTokenUseCase @Inject constructor(private val repository: SecureStorageRepository) {

    companion object {
        const val KEY_AUTH_TOKEN = "auth_token"
    }

    suspend fun saveToken(token: String) {
        repository.saveString(KEY_AUTH_TOKEN, token)
    }
}