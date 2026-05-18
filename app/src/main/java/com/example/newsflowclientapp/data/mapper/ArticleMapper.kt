package com.example.newsflowclientapp.data.mapper

import com.example.newsflowclientapp.data.local.ArticleEntity
import com.example.newsflowclientapp.data.remote.dto.GuardianArticleDto
import com.example.newsflowclientapp.domain.Article

fun GuardianArticleDto.toArticle(): Article {
    return Article(
        id = id,
        title = fields?.headline ?: webTitle,
        section = sectionName,
        publicationDate = webPublicationDate,
        webUrl = webUrl,
        imageUrl = fields?.thumbnail,
        summary = fields?.trailText?.removeHtmlTags(),
        bodyText = fields?.bodyText,
        author = fields?.byline
    )
}

fun Article.toEntity(): ArticleEntity {
    return ArticleEntity(
        id = id,
        title = title,
        section = section,
        publicationDate = publicationDate,
        webUrl = webUrl,
        imageUrl = imageUrl,
        summary = summary,
        bodyText = bodyText,
        author = author
    )
}

fun ArticleEntity.toArticle(): Article {
    return Article(
        id = id,
        title = title,
        section = section,
        publicationDate = publicationDate,
        webUrl = webUrl,
        imageUrl = imageUrl,
        summary = summary,
        bodyText = bodyText,
        author = author
    )
}

private fun String.removeHtmlTags(): String {
    return replace(Regex("<.*?>"), "")
}
