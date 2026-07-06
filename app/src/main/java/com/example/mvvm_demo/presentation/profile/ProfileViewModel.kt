import com.example.mvvm_demo.presentation.profile.ProfileUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfileViewModel {
    // Backing property to mutate state internally
    private val _uiState = MutableStateFlow<ProfileUiState>(ProfileUiState.Idle)

    // Public read-only exposure to the UI layer
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    fun fetchUserProfile(userId: String) {
        _uiState.value = ProfileUiState.Loading

        try {
            // Fake API call logic simulation
            val successData = ProfileUiState.Success(
                username = "KotlinDev",
                email = "dev@kotlin.org",
                followersCount = 9500
            )
            _uiState.value = successData
        } catch (e: Exception) {
            _uiState.value = ProfileUiState.Error(e.message ?: "Unknown Error")
        }
    }
}