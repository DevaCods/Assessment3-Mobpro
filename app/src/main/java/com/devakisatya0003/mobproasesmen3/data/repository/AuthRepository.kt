package com.devakisatya0003.mobproasesmen3.data.repository

import com.devakisatya0003.mobproasesmen3.data.local.datastore.UserPreferences
import com.devakisatya0003.mobproasesmen3.utils.GoogleUserData

class AuthRepository(
    private val userPreferences: UserPreferences
) {
    suspend fun loginWithGoogle(googleUser: GoogleUserData) {
        userPreferences.saveUser(
            token = "",
            userId = googleUser.email,
            name = googleUser.name,
            email = googleUser.email,
            photoUrl = googleUser.photoUrl
        )
    }

    suspend fun logout() {
        userPreferences.clearUser()
    }

    fun getToken() = userPreferences.token
    fun getUserName() = userPreferences.name
    fun getUserEmail() = userPreferences.email
    fun getUserPhoto() = userPreferences.photoUrl
}