package com.devakisatya0003.mobproasesmen3.data.remote.api

import com.devakisatya0003.mobproasesmen3.BuildConfig
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SupabaseConfig {
    const val BASE_URL = BuildConfig.SUPABASE_URL
    const val API_KEY = BuildConfig.SUPABASE_KEY

    fun getSupabaseService(): SupabaseService {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        val client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()

        return Retrofit.Builder()
            .baseUrl("$BASE_URL/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(SupabaseService::class.java)
    }
}