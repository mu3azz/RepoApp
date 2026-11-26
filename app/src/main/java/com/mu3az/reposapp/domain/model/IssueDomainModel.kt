package com.mu3az.reposapp.domain.model

data class IssueDomainModel(
    val id: Long,
    val number: Int,
    val title: String,
    val state: String,
    val author: String,
    val authorAvatar: String,
    val createdAt: String,
    val body: String?,
    val comments: Int
)
