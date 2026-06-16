package com.devakisatya0003.mobproasesmen3.data.repository

import com.devakisatya0003.mobproasesmen3.data.remote.api.ApiService
import com.devakisatya0003.mobproasesmen3.data.remote.response.DetailStoryResponse
import com.devakisatya0003.mobproasesmen3.data.remote.response.GeneralResponse
import com.devakisatya0003.mobproasesmen3.data.remote.response.StoryResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody

class StoryRepository(
    private val apiService: ApiService
) {
    suspend fun getStories(token: String): StoryResponse {
        return apiService.getStories("Bearer $token")
    }

    suspend fun getDetailStory(token: String, id: String): DetailStoryResponse {
        return apiService.getDetailStory("Bearer $token", id)
    }

    suspend fun addStory(
        token: String,
        photo: MultipartBody.Part,
        description: RequestBody
    ): GeneralResponse {
        return apiService.addStory("Bearer $token", photo, description)
    }

    suspend fun deleteStory(token: String, id: String): GeneralResponse {
        return apiService.deleteStory("Bearer $token", id)
    }
}