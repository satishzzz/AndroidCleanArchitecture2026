package com.example.mvvm_demo.domain.use_case.get_profile

import com.example.mvvm_demo.domain.model.ProfileUser
import com.example.mvvm_demo.domain.repository.CoinRepository
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(private val repository: CoinRepository) {
    suspend operator fun invoke(): Result<ProfileUser> = repository.getProfile()
}