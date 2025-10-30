package com.mu3az.reposapp.domain.repositorys

import com.mu3az.reposapp.domain.model.RepositoryDomainModel

interface ReposRepository {
    suspend fun feachRepos(): List<RepositoryDomainModel>
}