package com.mu3az.reposapp.domain.repositorys

import com.mu3az.reposapp.domain.model.IssueDomainModel
import com.mu3az.reposapp.domain.model.RepositoryDomainModel

interface ReposRepository {
    suspend fun fetchRepos(): List<RepositoryDomainModel>
    suspend fun fetchRepoIssues(owner: String, repo: String): List<IssueDomainModel>
}
