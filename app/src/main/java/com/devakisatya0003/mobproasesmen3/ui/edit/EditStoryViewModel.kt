package com.devakisatya0003.mobproasesmen3.ui.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devakisatya0003.mobproasesmen3.data.remote.response.StoryItem
import com.devakisatya0003.mobproasesmen3.data.repository.StoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class EditStoryUiState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val story: StoryItem? = null,
    val errorMessage: String? = null
)

class EditStoryViewModel(
    private val storyRepository: StoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditStoryUiState())
    val uiState: StateFlow<EditStoryUiState> = _uiState

    fun getDetail(id: String) {
        viewModelScope.launch {
            _uiState.value = EditStoryUiState(isLoading = true)
            try {
                val story = storyRepository.getDetailStory(id)
                _uiState.value = EditStoryUiState(story = story)
            } catch (e: Exception) {
                _uiState.value = EditStoryUiState(errorMessage = "Tidak ada koneksi internet")
            }
        }
    }

    fun updateStory(id: String, description: String, photoBytes: ByteArray?) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                storyRepository.updateStory(id, description, photoBytes)
                _uiState.value = _uiState.value.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Gagal mengubah jurnal"
                )
            }
        }
    }
}