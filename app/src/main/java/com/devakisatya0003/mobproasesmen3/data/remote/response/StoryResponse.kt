package com.devakisatya0003.mobproasesmen3.data.remote.response

data class StoryResponse(
    val error: Boolean,
    val message: String,
    val listStory: List<StoryItem> = emptyList()
)

data class DetailStoryResponse(
    val error: Boolean,
    val message: String,
    val story: StoryItem? = null
)

data class StoryItem(
    val id: String,
    val name: String,
    val description: String,
    val photoUrl: String,
    val createdAt: String,
    val lat: Double? = null,
    val lon: Double? = null
)