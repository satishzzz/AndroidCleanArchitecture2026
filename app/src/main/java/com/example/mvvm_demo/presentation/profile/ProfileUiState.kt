package com.example.mvvm_demo.presentation.profile

sealed interface ProfileUiState {
    // 1. Idle state before any action happens (Stateless -> Singleton)
    data object Idle : ProfileUiState

    // 2. Loading state while fetching data (Stateless -> Singleton)
    data object Loading : ProfileUiState

    // 3. Success state holding the fetched data (Stateful -> Dynamic Heap Allocation)
    //data class Success(val profile: Profile): ProfileUiState
    data class Success(
        val username: String,
        val email: String,
        val followersCount: Int
    ) : ProfileUiState

    // 4. Error state holding the failure reason (Stateful -> Dynamic Heap Allocation)
    data class Error(val message: String) : ProfileUiState
}
