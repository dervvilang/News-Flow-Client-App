package com.example.newsflowclientapp.presentation.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.newsflowclientapp.data.mock.MockArticles
import com.example.newsflowclientapp.domain.Article
import com.example.newsflowclientapp.ui.theme.NewsFlowClientAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleDetailsScreen(
    article: Article?,
    onBackClick: () -> Unit,
    onOpenOriginalClick: (Article) -> Unit,
    onShareClick: (Article) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Article details") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text(text = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        if (article == null) {
            ArticleNotFound(
                innerPadding = innerPadding,
                onBackClick = onBackClick
            )
        } else {
            ArticleDetailsContent(
                article = article,
                innerPadding = innerPadding,
                onOpenOriginalClick = onOpenOriginalClick,
                onShareClick = onShareClick
            )
        }
    }
}

@Composable
private fun ArticleDetailsContent(
    article: Article,
    innerPadding: PaddingValues,
    onOpenOriginalClick: (Article) -> Unit,
    onShareClick: (Article) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (article.imageUrl != null) {
            AsyncImage(
                model = article.imageUrl,
                contentDescription = article.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f),
                contentScale = ContentScale.Crop
            )
        }

        Text(
            text = article.title,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "${article.section} - ${article.publicationDate}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (!article.author.isNullOrBlank()) {
            Text(
                text = "Author: ${article.author}",
                style = MaterialTheme.typography.bodyMedium
            )
        }

        Text(
            text = article.bodyText ?: article.summary.orEmpty(),
            style = MaterialTheme.typography.bodyLarge
        )

        Text(
            text = article.webUrl,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.primary
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = { onOpenOriginalClick(article) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Open original")
            }

            OutlinedButton(
                onClick = { onShareClick(article) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Share")
            }
        }
    }
}

@Composable
private fun ArticleNotFound(
    innerPadding: PaddingValues,
    onBackClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Article not found",
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "The selected article is not available in the current list.",
            style = MaterialTheme.typography.bodyMedium
        )

        Button(onClick = onBackClick) {
            Text(text = "Back to news")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun ArticleDetailsScreenPreview() {
    NewsFlowClientAppTheme {
        ArticleDetailsScreen(
            article = MockArticles.items.first(),
            onBackClick = { },
            onOpenOriginalClick = { },
            onShareClick = { }
        )
    }
}
