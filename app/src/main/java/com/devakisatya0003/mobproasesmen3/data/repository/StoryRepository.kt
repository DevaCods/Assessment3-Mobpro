package com.devakisatya0003.mobproasesmen3.data.repository

import com.devakisatya0003.mobproasesmen3.data.remote.api.SupabaseConfig
import com.devakisatya0003.mobproasesmen3.data.remote.api.SupabaseService
import com.devakisatya0003.mobproasesmen3.data.remote.response.StoryItem
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.UUID

class StoryRepository(
    private val supabaseService: SupabaseService
) {
    private val apiKey = SupabaseConfig.API_KEY

    suspend fun getStories(email: String): List<StoryItem> {
        return supabaseService.getStories(apiKey, "eq.$email")
    }

    suspend fun getDetailStory(id: String): StoryItem? {
        val result = supabaseService.getStoryDetail(apiKey, "eq.$id")
        return result.firstOrNull()
    }

    suspend fun addStory(
        name: String,
        email: String,
        description: String,
        photoBytes: ByteArray
    ): StoryItem {
        val fileName = "${UUID.randomUUID()}.jpg"
        val requestBody = photoBytes.toRequestBody("image/jpeg".toMediaType())
        supabaseService.uploadPhoto(apiKey, "image/jpeg", fileName, requestBody)

        val photoUrl = "${SupabaseConfig.BASE_URL}/storage/v1/object/public/story-photos/$fileName"

        val body = mapOf(
            "name" to name,
            "email" to email,
            "description" to description,
            "photo_url" to photoUrl
        )
        val result = supabaseService.addStory(apiKey, body)
        return result.first()
    }

    suspend fun updateStory(
        id: String,
        description: String,
        photoBytes: ByteArray?
    ): StoryItem {
        val body = mutableMapOf(
            "description" to description
        )

        if (photoBytes != null) {
            val fileName = "${UUID.randomUUID()}.jpg"
            val requestBody = photoBytes.toRequestBody("image/jpeg".toMediaType())
            supabaseService.uploadPhoto(apiKey, "image/jpeg", fileName, requestBody)
            val photoUrl = "${SupabaseConfig.BASE_URL}/storage/v1/object/public/story-photos/$fileName"
            body["photo_url"] = photoUrl
        }

        val result = supabaseService.updateStory(apiKey, "eq.$id", body)
        return result.first()
    }

    suspend fun deleteStory(id: String) {
        supabaseService.deleteStory(apiKey, "eq.$id")
    }
}