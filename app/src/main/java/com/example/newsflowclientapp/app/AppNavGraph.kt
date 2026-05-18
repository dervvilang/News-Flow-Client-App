package com.example.newsflowclientapp.app

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.newsflowclientapp.domain.Article
import com.example.newsflowclientapp.presentation.details.ArticleDetailsScreen
import com.example.newsflowclientapp.presentation.news.NewsScreen
import com.example.newsflowclientapp.presentation.news.NewsViewModel

private object AppRoutes {
    const val NEWS = "news"
    const val DETAILS = "details/{articleId}"
}

@Composable
fun AppNavGraph(
    newsViewModel: NewsViewModel = viewModel()
) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val state = newsViewModel.uiState
    val currentArticles = state.articles

    NavHost(
        navController = navController,
        startDestination = AppRoutes.NEWS
    ) {
        composable(AppRoutes.NEWS) {
            NewsScreen(
                state = state,
                onArticleClick = { article ->
                    navController.navigate("details/${Uri.encode(article.id)}")
                },
                onShareClick = { article -> shareArticle(context, article) },
                onRetryClick = { newsViewModel.loadNews() },
                onRefreshClick = { newsViewModel.refreshNews() },
                onCategorySelected = { category -> newsViewModel.onCategorySelected(category) },
                onSearchQueryChanged = { query -> newsViewModel.onSearchQueryChanged(query) },
                onSearchClick = { newsViewModel.searchNews() }
            )
        }

        composable(
            route = AppRoutes.DETAILS,
            arguments = listOf(navArgument("articleId") { type = NavType.StringType })
        ) { backStackEntry ->
            val articleId = backStackEntry.arguments?.getString("articleId")
            val article = currentArticles.firstOrNull { it.id == articleId }

            ArticleDetailsScreen(
                article = article,
                onBackClick = { navController.popBackStack() },
                onOpenOriginalClick = { selectedArticle -> openOriginal(context, selectedArticle) },
                onShareClick = { selectedArticle -> shareArticle(context, selectedArticle) }
            )
        }
    }
}

private fun openOriginal(context: Context, article: Article) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(article.webUrl))
    context.startActivity(intent)
}

private fun shareArticle(context: Context, article: Article) {
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, article.webUrl)
    }
    context.startActivity(Intent.createChooser(intent, "Share article"))
}
