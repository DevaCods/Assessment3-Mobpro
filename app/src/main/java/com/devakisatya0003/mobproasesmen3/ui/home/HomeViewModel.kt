package com.devakisatya0003.mobproasesmen3.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devakisatya0003.mobproasesmen3.data.remote.response.StoryItem
import com.devakisatya0003.mobproasesmen3.data.repository.StoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = false,
    val stories: List<StoryItem> = emptyList(),
    val errorMessage: String? = null
)

class HomeViewModel(
    private val storyRepository: StoryRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

    fun getStories(email: String) {
        viewModelScope.launch {
            _uiState.value = HomeUiState(isLoading = true)
            try {
                val stories = storyRepository.getStories(email)
                _uiState.value = HomeUiState(stories = stories)
            } catch (e: Exception) {
                _uiState.value = HomeUiState(errorMessage = "Tidak ada koneksi internet")
            }
        }
    }

    fun setOfflineError() {
        _uiState.value = HomeUiState(errorMessage = "Tidak ada koneksi internet")
    }

    fun deleteStory(id: String, email: String) {
        viewModelScope.launch {
            try {
                storyRepository.deleteStory(id)
                getStories(email)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(errorMessage = "Gagal menghapus story")
            }
        }
    }
}