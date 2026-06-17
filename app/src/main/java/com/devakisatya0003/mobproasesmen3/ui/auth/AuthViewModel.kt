package com.devakisatya0003.mobproasesmen3.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devakisatya0003.mobproasesmen3.data.repository.AuthRepository
import com.devakisatya0003.mobproasesmen3.utils.GoogleUserData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)

class AuthViewModel(
    private val repository: AuthRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    fun signInWithGoogle(googleUser: GoogleUserData) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            val result = repository.loginWithGoogle(googleUser)
            result.onSuccess {
                _uiState.value = AuthUiState(isSuccess = true)
            }.onFailure { e ->
                _uiState.value = AuthUiState(errorMessage = e.message ?: "Login gagal")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
        }
    }

    fun resetState() {
        _uiState.value = AuthUiState()
    }

    fun getToken() = repository.getToken()
    fun getName() = repository.getUserName()
    fun getEmail() = repository.getUserEmail()
    fun getPhoto() = repository.getUserPhoto()
}