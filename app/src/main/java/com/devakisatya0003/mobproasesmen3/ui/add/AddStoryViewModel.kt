package com.devakisatya0003.mobproasesmen3.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devakisatya0003.mobproasesmen3.data.repository.StoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.MultipartBody
import okhttp3.RequestBody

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

    fun addStory(token: String, photo: MultipartBody.Part, description: RequestBody) {
        viewModelScope.launch {
            _uiState.value = AddStoryUiState(isLoading = true)
            try {
                val response = storyRepository.addStory(token, photo, description)
                if (!response.error) {
                    _uiState.value = AddStoryUiState(isSuccess = true)
                } else {
                    _uiState.value = AddStoryUiState(errorMessage = response.message)
                }
            } catch (e: Exception) {
                _uiState.value = AddStoryUiState(errorMessage = "Tidak ada koneksi internet")
            }
        }
    }
}