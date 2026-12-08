package com.example.mvvm_demo.presentation.profile

/*sealed interface ProfileUiState {
    // 1. Idle state before any action happens (Stateless -> Singleton)
    data object Idle : ProfileUiState

    // 2. Loading state while fetching data (Stateless -> Singleton)
    data object Loading : ProfileUiState

    // 3. Success state holding the fetched data (Stateful -> Dynamic Heap Allocation)
    //data class Success(val profile: Profile): ProfileUiState
    // if there are any class type so use that one instead of below one
    data class Success(
        val username: String,
        val email: String,
        val followersCount: Int
    ) : ProfileUiState

    // 4. Error state holding the failure reason (Stateful -> Dynamic Heap Allocation)
    data class Error(val message: String) : ProfileUiState
}*/

// The MVI Model (Immutable Screen State)
data class UserProfileUiState(
    val isLoading: Boolean = false,
    val userName: String = "",
    val email: String = "",
    val isSaving: Boolean = false
)

// The MVI Intent (User/System Actions)
sealed interface UserProfileIntent {
    object LoadProfile : UserProfileIntent
    data class EmailChanged(val newEmail: String) : UserProfileIntent
    object SaveClicked : UserProfileIntent
}

// MVI Side Effects (One-time events that don't alter permanent state)
sealed interface UserProfileUiEffect {
    data class ShowSnackbar(val message: String) : UserProfileUiEffect
    object NavigateBack : UserProfileUiEffect
}
