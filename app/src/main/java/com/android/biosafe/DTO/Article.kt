package com.android.biosafe.DTO

import java.sql.Date

data class Article(
    val articleId: Int,
    val name: String,
    val text: String,
    val creationDate: String,
    val category: ArticleCategories
)