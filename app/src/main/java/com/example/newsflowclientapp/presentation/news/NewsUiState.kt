package com.example.newsflowclientapp.presentation.news

import com.example.newsflowclientapp.domain.Article
import com.example.newsflowclientapp.domain.NewsCategory

data class NewsUiState(
    val isLoading: Boolean = false,
    val articles: List<Article> = emptyList(),
    val selectedCategory: NewsCategory = NewsCategory.TECHNOLOGY,
    val searchQuery: String = "",
    val errorMessage: String? = null,
    val isFromCache: Boolean = false
)
