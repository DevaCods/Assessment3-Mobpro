package com.devakisatya0003.mobproasesmen3.data.remote.api

import com.devakisatya0003.mobproasesmen3.data.remote.response.StoryItem
import okhttp3.RequestBody
import retrofit2.http.*

interface SupabaseService {

    @GET("rest/v1/stories")
    suspend fun getStories(
        @Header("apikey") apiKey: String,
        @Query("email") email: String,
        @Query("select") select: String = "*",
        @Query("order") order: String = "created_at.desc"
    ): List<StoryItem>

    @GET("rest/v1/stories")
    suspend fun getStoryDetail(
        @Header("apikey") apiKey: String,
        @Query("id") id: String,
        @Query("select") select: String = "*"
    ): List<StoryItem>

    @POST("rest/v1/stories")
    @Headers("Prefer: return=representation")
    suspend fun addStory(
        @Header("apikey") apiKey: String,
        @Body body: Map<String, String>
    ): List<StoryItem>

    @PATCH("rest/v1/stories")
    @Headers("Prefer: return=representation")
    suspend fun updateStory(
        @Header("apikey") apiKey: String,
        @Query("id") id: String,
        @Body body: Map<String, String>
    ): List<StoryItem>

    @DELETE("rest/v1/stories")
    suspend fun deleteStory(
        @Header("apikey") apiKey: String,
        @Query("id") id: String
    ): retrofit2.Response<Unit>

    @PUT("storage/v1/object/story-photos/{fileName}")
    suspend fun uploadPhoto(
        @Header("apikey") apiKey: String,
        @Header("Content-Type") contentType: String,
        @Path("fileName") fileName: String,
        @Body file: RequestBody
    )
}