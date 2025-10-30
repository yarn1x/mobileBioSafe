package com.android.biosafe.DTO

import java.time.OffsetDateTime

data class Message(
    val messageID: Int,
    val text: String,
    val createDate: String,
    val regionText: String)