package com.devakisatya0003.mobproasesmen3.data.remote.response

import com.google.gson.annotations.SerializedName

data class StoryItem(
    val id: String,
    val name: String,
    val email: String,
    val description: String,
    @SerializedName("photo_url")
    val photoUrl: String,
    @SerializedName("created_at")
    val createdAt: String
)