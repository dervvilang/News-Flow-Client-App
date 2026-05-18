package com.example.newsflowclientapp.data.remote

import com.example.newsflowclientapp.data.remote.dto.GuardianResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface GuardianApiService {
    @GET("search")
    suspend fun getNews(
        // превращает параметры функции в параметры URL после знака ?
        @Query("q") query: String? = null,
        @Query("section") section: String? = null,
        @Query("page-size") pageSize: Int = 50,
        @Query("show-fields") fields: String = "headline,trailText,bodyText,thumbnail,byline",
        @Query("api-key") apiKey: String
    ): GuardianResponseDto
}
