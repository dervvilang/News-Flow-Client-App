package com.example.newsflowclientapp.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://content.guardianapis.com/"

    val apiService: GuardianApiService by lazy {
        // Retrofit из интерфейса GuardianApiService сам сделает объект для запросов
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(GuardianApiService::class.java)
    }
}
