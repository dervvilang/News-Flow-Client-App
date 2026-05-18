package com.example.newsflowclientapp.data.mock

import com.example.newsflowclientapp.domain.Article

object MockArticles {
    val items = listOf(
        Article(
            id = "1",
            title = "Technology companies prepare new AI tools for everyday work",
            section = "Technology",
            publicationDate = "16 May 2026",
            webUrl = "https://www.theguardian.com/technology",
            imageUrl = "mock",
            summary = "Developers and companies are testing simpler tools that can help people write, search and organise information faster.",
            bodyText = null,
            author = "News Flow"
        ),
        Article(
            id = "2",
            title = "World leaders meet to discuss climate plans",
            section = "World",
            publicationDate = "15 May 2026",
            webUrl = "https://www.theguardian.com/world",
            imageUrl = "mock",
            summary = "The meeting focuses on new environmental goals, energy projects and support for countries affected by extreme weather.",
            bodyText = null,
            author = "News Flow"
        ),
        Article(
            id = "3",
            title = "Local team wins important match after late goal",
            section = "Sport",
            publicationDate = "14 May 2026",
            webUrl = "https://www.theguardian.com/sport",
            imageUrl = null,
            summary = "Fans celebrated after a close game finished with a goal in the final minutes.",
            bodyText = null,
            author = "News Flow"
        ),
        Article(
            id = "4",
            title = "New exhibition opens with modern art and photography",
            section = "Culture",
            publicationDate = "13 May 2026",
            webUrl = "https://www.theguardian.com/culture",
            imageUrl = "mock",
            summary = "The exhibition brings together paintings, photographs and digital projects from young artists.",
            bodyText = null,
            author = "News Flow"
        ),
        Article(
            id = "5",
            title = "Scientists publish fresh research about ocean temperatures",
            section = "Science",
            publicationDate = "12 May 2026",
            webUrl = "https://www.theguardian.com/science",
            imageUrl = null,
            summary = "Researchers say long-term observation is important for understanding changes in marine ecosystems.",
            bodyText = null,
            author = "News Flow"
        )
    )
}
