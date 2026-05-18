package com.example.newsflowclientapp.data.remote.dto

data class GuardianResponseDto(
    val response: GuardianContentDto
)

data class GuardianContentDto(
    val status: String,
    val total: Int,
    val results: List<GuardianArticleDto>
)
