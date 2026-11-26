package com.mu3az.reposapp.ui.models

data class IssueUIMdel(
    val id: Long = 0,
    val number: Int = 0,
    val name: String,
    val date: String,
    val isOpend: String,
    val author: String = "",
    val authorAvatar: String = "",
    val body: String = "",
    val comments: Int = 0
)
