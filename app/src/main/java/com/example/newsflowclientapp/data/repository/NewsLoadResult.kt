package com.example.newsflowclientapp.data.repository

import com.example.newsflowclientapp.domain.Article

data class NewsLoadResult(
    val articles: List<Article>,
    val errorMessage: String? = null,
    val isFromCache: Boolean = false
)
