package com.mu3az.reposapp.data

import com.mu3az.reposapp.R
data class RepositoryUIModel(
    val id: Int,
    val name: String,
    val owner: String,
    val description: String,
    val stars: Int,
    val avatarRes: String,
    val language: String,
    val forks: Int
)
