package com.example.mvvm_demo.presentation.profile

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvm_demo.domain.use_case.get_profile.GetProfileUseCase
import com.example.mvvm_demo.domain.use_case.get_profile.UpdateEmailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val updateEmailUseCase: UpdateEmailUseCase
) : ViewModel() {

    // Immutable MVI Model State
    private val _uiState = MutableStateFlow(UserProfileUiState())
    val uiState: StateFlow<UserProfileUiState> = _uiState.asStateFlow()

    // Side Effects Channel
    private val _uiEffect = Channel<UserProfileUiEffect>()
    val uiEffect: Flow<UserProfileUiEffect> = _uiEffect.receiveAsFlow()

    // Single Entry Point for actions
    fun handleIntent(intent: UserProfileIntent) {
        when (intent) {
            is UserProfileIntent.LoadProfile -> loadUserProfile()
            is UserProfileIntent.EmailChanged -> updateEmailField(intent.newEmail)
            is UserProfileIntent.SaveClicked -> saveProfileChanges()
        }
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            getProfileUseCase().fold(
                onSuccess = { user ->
                    _uiState.update { it.copy(isLoading = false, userName = user.name, email = user.email) }
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isLoading = false) }
                    _uiEffect.send(UserProfileUiEffect.ShowSnackbar(error.message ?: "Failed to load profile"))
                }
            )
        }
    }

    private fun updateEmailField(newEmail: String) {
        _uiState.update { it.copy(email = newEmail) }
    }

    private fun saveProfileChanges() {
        viewModelScope.launch {
            val currentEmail = _uiState.value.email
            _uiState.update { it.copy(isSaving = true) }

            updateEmailUseCase(currentEmail).fold(
                onSuccess = {
                    _uiState.update { it.copy(isSaving = false) }
                    _uiEffect.send(UserProfileUiEffect.ShowSnackbar("Profile updated successfully!"))
                    _uiEffect.send(UserProfileUiEffect.NavigateBack)
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isSaving = false) }
                    _uiEffect.send(UserProfileUiEffect.ShowSnackbar(error.message ?: "Save failed"))
                }
            )
        }
    }
}
