package com.android.biosafe

interface ActionBarController {
    fun showActionBar(show: Boolean)
    fun showBackButton(show: Boolean)
    fun showSearchButton(show: Boolean)
    fun showMoreButton(show: Boolean)
    fun setActionBarTitle(text: String)
}