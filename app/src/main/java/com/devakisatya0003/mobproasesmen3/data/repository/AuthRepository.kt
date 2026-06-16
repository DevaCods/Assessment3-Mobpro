package com.devakisatya0003.mobproasesmen3.data.repository

import com.devakisatya0003.mobproasesmen3.data.local.datastore.UserPreferences
import com.devakisatya0003.mobproasesmen3.data.remote.api.ApiService
import com.devakisatya0003.mobproasesmen3.data.remote.response.AuthResponse

class AuthRepository(
    private val apiService: ApiService,
    private val userPreferences: UserPreferences
) {
    suspend fun register(name: String, email: String, password: String): AuthResponse {
        return apiService.register(name, email, password)
    }

    suspend fun login(email: String, password: String): AuthResponse {
        val response = apiService.login(email, password)
        if (!response.error && response.loginResult != null) {
            userPreferences.saveUser(
                token = response.loginResult.token,
                userId = response.loginResult.userId,
                name = response.loginResult.name,
                email = email
            )
        }
        return response
    }

    suspend fun logout() {
        userPreferences.clearUser()
    }

    fun getToken() = userPreferences.token
    fun getUserName() = userPreferences.name
    fun getUserEmail() = userPreferences.email
}