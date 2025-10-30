package com.mu3az.reposapp.domain.model

class RepositoryDomainModel(
    val id: Int,
    val name: String,
    val owner: String,
    val description: String,
    val stars: Int,
    val avatarRes: String,
    val language: String,
    val forks: Int
) {
}