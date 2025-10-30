package com.android.biosafe

import com.android.biosafe.DTO.Article

interface SlidingPanelController {
    fun openPanel()
    fun closePanel()
    fun populatePanel(content: List<Article>)
    fun setPanelTitle(title: String)
}