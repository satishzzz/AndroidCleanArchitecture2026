package com.example.mvvm_demo.domain.use_case.get_profile

import com.example.mvvm_demo.domain.model.ProfileUser
import com.example.mvvm_demo.domain.repository.CoinRepository
import javax.inject.Inject

class UpdateEmailUseCase @Inject constructor(private val repository: CoinRepository) {
    suspend operator fun invoke(currentEmail: String): Result<ProfileUser> = repository.getProfile()
}