package com.devakisatya0003.mobproasesmen3.data.repository

import com.devakisatya0003.mobproasesmen3.data.local.datastore.UserPreferences
import com.devakisatya0003.mobproasesmen3.data.remote.api.ApiService
import com.devakisatya0003.mobproasesmen3.utils.GoogleUserData
import java.security.MessageDigest

class AuthRepository(
    private val apiService: ApiService,
    private val userPreferences: UserPreferences
) {
    private fun generatePassword(email: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(email.toByteArray())
        return bytes.joinToString("") { "%02x".format(it) }.take(20)
    }

    suspend fun loginWithGoogle(googleUser: GoogleUserData): Result<Unit> {
        val password = generatePassword(googleUser.email)

        return try {
            val loginResponse = apiService.login(googleUser.email, password)

            if (!loginResponse.error && loginResponse.loginResult != null) {
                userPreferences.saveUser(
                    token = loginResponse.loginResult.token,
                    userId = loginResponse.loginResult.userId,
                    name = googleUser.name,
                    email = googleUser.email,
                    photoUrl = googleUser.photoUrl
                )
                Result.success(Unit)
            } else {
                registerThenLogin(googleUser, password)
            }
        } catch (e: Exception) {
            registerThenLogin(googleUser, password)
        }
    }

    private suspend fun registerThenLogin(googleUser: GoogleUserData, password: String): Result<Unit> {
        return try {
            apiService.register(googleUser.name, googleUser.email, password)
            val loginResponse = apiService.login(googleUser.email, password)

            if (!loginResponse.error && loginResponse.loginResult != null) {
                userPreferences.saveUser(
                    token = loginResponse.loginResult.token,
                    userId = loginResponse.loginResult.userId,
                    name = googleUser.name,
                    email = googleUser.email,
                    photoUrl = googleUser.photoUrl
                )
                Result.success(Unit)
            } else {
                Result.failure(Exception(loginResponse.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun logout() {
        userPreferences.clearUser()
    }

    fun getToken() = userPreferences.token
    fun getUserName() = userPreferences.name
    fun getUserEmail() = userPreferences.email
    fun getUserPhoto() = userPreferences.photoUrl
}