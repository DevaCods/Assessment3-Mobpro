package com.devakisatya0003.mobproasesmen3.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devakisatya0003.mobproasesmen3.data.repository.StoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AddStoryUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val errorMessage: String? = null
)

class AddStoryViewModel(
    private val storyRepository: StoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddStoryUiState())
    val uiState: StateFlow<AddStoryUiState> = _uiState

    fun addStory(name: String, email: String, description: String, photoBytes: ByteArray) {
        viewModelScope.launch {
            _uiState.value = AddStoryUiState(isLoading = true)
            try {
                storyRepository.addStory(name, email, description, photoBytes)
                _uiState.value = AddStoryUiState(isSuccess = true)
            } catch (e: Exception) {
                _uiState.value = AddStoryUiState(errorMessage = "Tidak ada koneksi internet")
            }
        }
    }
}