package com.example.newsflowclientapp.data.repository

import com.example.newsflowclientapp.data.local.ArticleDao
import com.example.newsflowclientapp.data.mapper.toArticle
import com.example.newsflowclientapp.data.mapper.toEntity
import com.example.newsflowclientapp.data.remote.GuardianApiService
import com.example.newsflowclientapp.domain.NewsCategory
import retrofit2.HttpException
import java.io.IOException

class NewsRepository(
    private val apiService: GuardianApiService,
    private val articleDao: ArticleDao,
    private val apiKey: String
) {
    suspend fun loadNews(
        category: NewsCategory,
        query: String
    ): NewsLoadResult {
        return try {
            // сначала интернет
            val articles = loadFromApi(category, query)

            // храним только последнюю успешную ленту, без разбивки по категориям
            if (articles.isNotEmpty()) {
                articleDao.clearArticles()
                articleDao.insertArticles(articles.map { it.toEntity() })
            }

            NewsLoadResult(articles = articles)
        } catch (exception: Exception) {
            // если сеть/API упали, достать то, что сохранилось в Room
            val cachedArticles = articleDao.getAllArticles().map { it.toArticle() }

            if (cachedArticles.isNotEmpty()) {
                NewsLoadResult(
                    articles = cachedArticles,
                    errorMessage = getErrorMessage(exception),
                    isFromCache = true
                )
            } else {
                NewsLoadResult(
                    articles = emptyList(),
                    errorMessage = getErrorMessage(exception),
                    isFromCache = false
                )
            }
        }
    }

    private suspend fun loadFromApi(
        category: NewsCategory,
        query: String
    ): List<com.example.newsflowclientapp.domain.Article> {
        val response = apiService.getNews(
            // пустой q не отправлять, иначе API ищет странный пустой запрос
            query = query.trim().ifBlank { null },
            section = category.apiName,
            pageSize = 50,
            apiKey = apiKey
        )

        return response.response.results.map { articleDto ->
            articleDto.toArticle()
        }
    }

    private fun getErrorMessage(exception: Exception): String {
        return when (exception) {
            is IOException -> "No internet connection. Showing saved news if possible."
            is HttpException -> when (exception.code()) {
                401, 403 -> "API authorization error. Check Guardian API key."
                429 -> "Request limit exceeded. Try again later."
                else -> "API error: ${exception.code()}"
            }
            else -> exception.message ?: "Unknown loading error"
        }
    }
}
