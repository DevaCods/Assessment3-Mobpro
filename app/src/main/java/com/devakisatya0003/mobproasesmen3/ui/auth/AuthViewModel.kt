package com.devakisatya0003.mobproasesmen3.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devakisatya0003.mobproasesmen3.data.repository.AuthRepository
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

    fun login(email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            try {
                val response = repository.login(email, password)
                if (!response.error) {
                    _uiState.value = AuthUiState(isSuccess = true)
                } else {
                    _uiState.value = AuthUiState(errorMessage = response.message)
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState(errorMessage = e.message ?: "Terjadi kesalahan")
            }
        }
    }

    fun register(name: String, email: String, password: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(isLoading = true)
            try {
                val response = repository.register(name, email, password)
                if (!response.error) {
                    _uiState.value = AuthUiState(isSuccess = true)
                } else {
                    _uiState.value = AuthUiState(errorMessage = response.message)
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState(errorMessage = e.message ?: "Terjadi kesalahan")
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
        }
    }

    fun getToken() = repository.getToken()
    fun getName() = repository.getUserName()
    fun getEmail() = repository.getUserEmail()
}