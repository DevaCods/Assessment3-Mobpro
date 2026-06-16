package com.devakisatya0003.mobproasesmen3.utils

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.devakisatya0003.mobproasesmen3.data.local.datastore.UserPreferences
import com.devakisatya0003.mobproasesmen3.data.local.datastore.dataStore
import com.devakisatya0003.mobproasesmen3.data.remote.api.ApiConfig
import com.devakisatya0003.mobproasesmen3.data.repository.AuthRepository
import com.devakisatya0003.mobproasesmen3.data.repository.StoryRepository
import com.devakisatya0003.mobproasesmen3.ui.add.AddStoryViewModel
import com.devakisatya0003.mobproasesmen3.ui.auth.AuthViewModel
import com.devakisatya0003.mobproasesmen3.ui.detail.DetailViewModel
import com.devakisatya0003.mobproasesmen3.ui.home.HomeViewModel

class ViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    private val userPreferences by lazy {
        UserPreferences.getInstance(context.dataStore)
    }

    private val apiService by lazy {
        ApiConfig.getApiService()
    }

    private val authRepository by lazy {
        AuthRepository(apiService, userPreferences)
    }

    private val storyRepository by lazy {
        StoryRepository(apiService)
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AuthViewModel::class.java) ->
                AuthViewModel(authRepository) as T
            modelClass.isAssignableFrom(HomeViewModel::class.java) ->
                HomeViewModel(storyRepository) as T
            modelClass.isAssignableFrom(DetailViewModel::class.java) ->
                DetailViewModel(storyRepository) as T
            modelClass.isAssignableFrom(AddStoryViewModel::class.java) ->
                AddStoryViewModel(storyRepository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        }
    }
}