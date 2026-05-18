package com.example.newsflowclientapp.domain

enum class NewsCategory(
    val title: String,
    val apiName: String
) {
    TECHNOLOGY("Technology", "technology"),
    WORLD("World", "world"),
    SPORT("Sport", "sport"),
    CULTURE("Culture", "culture"),
    BUSINESS("Business", "business"),
    SCIENCE("Science", "science")
}
