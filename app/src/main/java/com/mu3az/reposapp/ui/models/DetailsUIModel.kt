package com.mu3az.reposapp.ui.models

data class DetailsUIModel(
    val imageUrl: String,
    val repositoryName: String,
    val starsNumber: Int,
    val language: String,
    val forkNumber: Int,
    val description: String,
    val owner: String

    )