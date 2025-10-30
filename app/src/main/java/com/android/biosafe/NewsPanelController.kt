package com.android.biosafe

import android.graphics.drawable.Drawable
import android.media.Image

interface NewsPanelController {
    fun openNewsPanel()
    fun closeNewsPanel()
    fun fillNewsPanel(header: String, text: String, header_image: String)
}