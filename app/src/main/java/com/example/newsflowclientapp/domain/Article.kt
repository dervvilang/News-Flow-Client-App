package com.example.newsflowclientapp.domain

data class Article(
    val id: String,
    val title: String,
    val section: String,
    val publicationDate: String,
    val webUrl: String,
    val imageUrl: String?,
    val summary: String?,
    val bodyText: String?,
    val author: String?
)
