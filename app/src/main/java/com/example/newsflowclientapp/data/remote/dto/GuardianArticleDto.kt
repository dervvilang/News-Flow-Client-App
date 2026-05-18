package com.example.newsflowclientapp.data.remote.dto

data class GuardianArticleDto(
    val id: String,
    val sectionName: String,
    val webPublicationDate: String,
    val webTitle: String,
    val webUrl: String,
    val fields: GuardianFieldsDto?
)
