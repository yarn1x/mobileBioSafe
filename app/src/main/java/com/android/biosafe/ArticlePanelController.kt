package com.android.biosafe

interface ArticlePanelController {
    fun openArticle()
    fun closeArticle()
    fun fillArticle(hatTitle: String, name: String, content: String)
}