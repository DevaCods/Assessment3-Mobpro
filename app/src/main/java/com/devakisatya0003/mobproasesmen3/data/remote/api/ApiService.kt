package com.devakisatya0003.mobproasesmen3.data.remote.api

import com.devakisatya0003.mobproasesmen3.data.remote.response.AuthResponse
import com.devakisatya0003.mobproasesmen3.data.remote.response.DetailStoryResponse
import com.devakisatya0003.mobproasesmen3.data.remote.response.GeneralResponse
import com.devakisatya0003.mobproasesmen3.data.remote.response.StoryResponse
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.*

interface ApiService {

    @FormUrlEncoded
    @POST("register")
    suspend fun register(
        @Field("name") name: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): AuthResponse

    @FormUrlEncoded
    @POST("login")
    suspend fun login(
        @Field("email") email: String,
        @Field("password") password: String
    ): AuthResponse

    @GET("stories")
    suspend fun getStories(
        @Header("Authorization") token: String,
        @Query("page") page: Int = 1,
        @Query("size") size: Int = 20
    ): StoryResponse

    @GET("stories/{id}")
    suspend fun getDetailStory(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): DetailStoryResponse

    @Multipart
    @POST("stories")
    suspend fun addStory(
        @Header("Authorization") token: String,
        @Part photo: MultipartBody.Part,
        @Part("description") description: RequestBody
    ): GeneralResponse

    @DELETE("stories/{id}")
    suspend fun deleteStory(
        @Header("Authorization") token: String,
        @Path("id") id: String
    ): GeneralResponse
}