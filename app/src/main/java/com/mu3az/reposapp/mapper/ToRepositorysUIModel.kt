package com.mu3az.reposapp.mapper

import com.mu3az.reposapp.Retrofit.Model.RepositoryDataModel
import com.mu3az.reposapp.data.RepositoryUIModel

fun RepositoryDataModel.ToReposUIModel(): List<RepositoryUIModel> {
    return this.repos.map { repository ->
        RepositoryUIModel(
            repository.id.toInt(), repository.name,
            repository.owner.login,
            repository.description!!,
            repository.stargazers_count,
            repository.owner.avatar_url,
            language = repository.language?:"",
            forks = repository.forks_count
        )
    }
}