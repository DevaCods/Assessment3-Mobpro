package com.devakisatya0003.mobproasesmen3.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devakisatya0003.mobproasesmen3.data.remote.response.StoryItem
import com.devakisatya0003.mobproasesmen3.data.repository.StoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class DetailUiState(
    val isLoading: Boolean = false,
    val story: StoryItem? = null,
    val errorMessage: String? = null
)

class DetailViewModel(
    private val storyRepository: StoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState

    fun getDetail(token: String, id: String) {
        viewModelScope.launch {
            _uiState.value = DetailUiState(isLoading = true)
            try {
                val response = storyRepository.getDetailStory(token, id)
                if (!response.error) {
                    _uiState.value = DetailUiState(story = response.story)
                } else {
                    _uiState.value = DetailUiState(errorMessage = response.message)
                }
            } catch (e: Exception) {
                _uiState.value = DetailUiState(errorMessage = "Tidak ada koneksi internet")
            }
        }
    }
}