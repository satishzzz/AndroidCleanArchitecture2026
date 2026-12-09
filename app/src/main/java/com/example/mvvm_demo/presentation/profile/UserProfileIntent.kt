package com.example.mvvm_demo.presentation.profile

// The MVI Intent or some time naming convention Event (User/System Actions)
sealed interface UserProfileIntent {
    data object LoadProfile : UserProfileIntent
    data class EmailChanged(val newEmail: String) : UserProfileIntent
    data object SaveClicked : UserProfileIntent
}
