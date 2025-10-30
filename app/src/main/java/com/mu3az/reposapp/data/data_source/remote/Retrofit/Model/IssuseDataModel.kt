package com.mu3az.reposapp.data.data_source.remote.Retrofit.Model

data class IssueDataModel(
    val id: Long,
    val number: Int,
    val title: String,
    val state: String,
    val user: User,
    val comments: Int,
    val created_at: String,
    val body: String?
)

data class User(
    val login: String,
    val avatar_url: String
)