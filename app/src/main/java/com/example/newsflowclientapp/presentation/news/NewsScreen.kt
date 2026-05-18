package com.example.newsflowclientapp.presentation.news

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.newsflowclientapp.core.ui.EmptyView
import com.example.newsflowclientapp.core.ui.ErrorView
import com.example.newsflowclientapp.core.ui.LoadingView
import com.example.newsflowclientapp.data.mock.MockArticles
import com.example.newsflowclientapp.domain.Article
import com.example.newsflowclientapp.domain.NewsCategory
import com.example.newsflowclientapp.ui.theme.NewsFlowClientAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsScreen(
    state: NewsUiState,
    onArticleClick: (Article) -> Unit,
    onShareClick: (Article) -> Unit,
    onRetryClick: () -> Unit,
    onRefreshClick: () -> Unit,
    onCategorySelected: (NewsCategory) -> Unit,
    onSearchQueryChanged: (String) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(text = "News Client")
                        Text(
                            text = "Guardian news",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onRefreshClick) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Refresh news"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            SearchPanel(
                query = state.searchQuery,
                onQueryChanged = onSearchQueryChanged,
                onSearchClick = onSearchClick
            )

            CategoryChips(
                selectedCategory = state.selectedCategory,
                onCategorySelected = onCategorySelected
            )

            NewsContent(
                state = state,
                onArticleClick = onArticleClick,
                onShareClick = onShareClick,
                onRetryClick = onRetryClick,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun NewsContent(
    state: NewsUiState,
    onArticleClick: (Article) -> Unit,
    onShareClick: (Article) -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    when {
        state.isLoading -> LoadingView(modifier = modifier)
        state.errorMessage != null && state.articles.isEmpty() -> {
            ErrorView(
                message = state.errorMessage,
                onRetryClick = onRetryClick,
                modifier = modifier
            )
        }
        state.articles.isEmpty() -> EmptyView(modifier = modifier)
        else -> NewsList(
            state = state,
            onArticleClick = onArticleClick,
            onShareClick = onShareClick,
            modifier = modifier
        )
    }
}

@Composable
private fun NewsList(
    state: NewsUiState,
    onArticleClick: (Article) -> Unit,
    onShareClick: (Article) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Latest news",
                    style = MaterialTheme.typography.titleLarge
                )

                if (state.isFromCache) {
                    Text(
                        text = "Showing cached news",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                if (state.errorMessage != null) {
                    Text(
                        text = state.errorMessage,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        items(
            items = state.articles,
            key = { article -> article.id }
        ) { article ->
            ArticleCard(
                article = article,
                onClick = { onArticleClick(article) },
                onShareClick = { onShareClick(article) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun NewsScreenPreview() {
    NewsFlowClientAppTheme {
        NewsScreen(
            state = NewsUiState(articles = MockArticles.items),
            onArticleClick = { },
            onShareClick = { },
            onRetryClick = { },
            onRefreshClick = { },
            onCategorySelected = { },
            onSearchQueryChanged = { },
            onSearchClick = { }
        )
    }
}
