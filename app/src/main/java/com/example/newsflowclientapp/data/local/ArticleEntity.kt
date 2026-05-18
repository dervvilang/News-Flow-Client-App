package com.example.newsflowclientapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "articles")
data class ArticleEntity(
    @PrimaryKey val id: String,
    val title: String,
    val section: String,
    val publicationDate: String,
    val webUrl: String,
    val imageUrl: String?,
    val summary: String?,
    val bodyText: String?,
    val author: String?
)
