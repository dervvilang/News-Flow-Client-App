package com.example.newsflowclientapp.presentation.news

import android.app.Application
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsflowclientapp.BuildConfig
import com.example.newsflowclientapp.data.local.AppDatabase
import com.example.newsflowclientapp.data.remote.RetrofitClient
import com.example.newsflowclientapp.data.repository.NewsRepository
import com.example.newsflowclientapp.domain.NewsCategory
import kotlinx.coroutines.launch

class NewsViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = NewsRepository(
        apiService = RetrofitClient.apiService,
        articleDao = database.articleDao(),
        apiKey = BuildConfig.GUARDIAN_API_KEY
    )

    var uiState by mutableStateOf(NewsUiState())
        private set

    init {
        loadNews()
    }

    fun loadNews() {
        if (BuildConfig.GUARDIAN_API_KEY.isBlank()) {
            val message = "Guardian API key is empty. Add guardianApiKey=YOUR_KEY to local.properties"
            uiState = uiState.copy(
                isLoading = false,
                articles = emptyList(),
                errorMessage = message,
                isFromCache = false
            )
            Log.e(TAG, message)
            return
        }

        uiState = uiState.copy(
            isLoading = true,
            errorMessage = null,
            isFromCache = false
        )

        viewModelScope.launch {
            val result = repository.loadNews(
                category = uiState.selectedCategory,
                query = uiState.searchQuery
            )

            uiState = uiState.copy(
                isLoading = false,
                articles = result.articles,
                errorMessage = result.errorMessage,
                isFromCache = result.isFromCache
            )

            Log.d(TAG, "Articles: ${result.articles.size}, cache: ${result.isFromCache}")
            Log.d(TAG, "First article: ${result.articles.firstOrNull()?.title}")
        }
    }

    fun refreshNews() {
        loadNews()
    }

    fun onCategorySelected(category: NewsCategory) {
        uiState = uiState.copy(selectedCategory = category)
        loadNews()
    }

    fun onSearchQueryChanged(query: String) {
        uiState = uiState.copy(searchQuery = query)
    }

    fun searchNews() {
        loadNews()
    }

    private companion object {
        const val TAG = "NewsViewModel"
    }
}
