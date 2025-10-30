package com.android.biosafe

import com.android.biosafe.DTO.Message
import com.android.biosafe.DTO.Article
import com.android.biosafe.DTO.ArticleCategories
import com.android.biosafe.DTO.New
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService
{
    @GET("/api/messages")
    suspend fun getAllMessages(): List<Message>

    @GET("/api/articles")
    suspend fun getArticles(
        @Query("categoryId") categoryId: Int? = null
    ): List<Article>
    @GET("/api/articles/categories")
    suspend fun getArticleCategories(): List<ArticleCategories>
    @GET("/api/news")
    suspend fun getNews(): List<New>
}