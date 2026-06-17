package com.devakisatya0003.mobproasesmen3.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

class UserPreferences private constructor(private val dataStore: DataStore<Preferences>) {

    private val tokenKey = stringPreferencesKey("token")
    private val userIdKey = stringPreferencesKey("user_id")
    private val nameKey = stringPreferencesKey("name")
    private val emailKey = stringPreferencesKey("email")
    private val photoUrlKey = stringPreferencesKey("photo_url")

    val token: Flow<String> = dataStore.data.map { prefs -> prefs[tokenKey] ?: "" }
    val userId: Flow<String> = dataStore.data.map { prefs -> prefs[userIdKey] ?: "" }
    val name: Flow<String> = dataStore.data.map { prefs -> prefs[nameKey] ?: "" }
    val email: Flow<String> = dataStore.data.map { prefs -> prefs[emailKey] ?: "" }
    val photoUrl: Flow<String> = dataStore.data.map { prefs -> prefs[photoUrlKey] ?: "" }

    suspend fun saveUser(token: String, userId: String, name: String, email: String, photoUrl: String) {
        dataStore.edit { prefs ->
            prefs[tokenKey] = token
            prefs[userIdKey] = userId
            prefs[nameKey] = name
            prefs[emailKey] = email
            prefs[photoUrlKey] = photoUrl
        }
    }

    suspend fun clearUser() {
        dataStore.edit { it.clear() }
    }

    companion object {
        @Volatile
        private var instance: UserPreferences? = null

        fun getInstance(dataStore: DataStore<Preferences>): UserPreferences {
            return instance ?: synchronized(this) {
                val newInstance = UserPreferences(dataStore)
                instance = newInstance
                newInstance
            }
        }
    }
}