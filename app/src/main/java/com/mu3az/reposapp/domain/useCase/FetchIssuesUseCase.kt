package com.mu3az.reposapp.domain.useCase

import com.mu3az.reposapp.domain.model.IssueDomainModel
import com.mu3az.reposapp.domain.repositorys.ReposRepository

class FetchIssuesUseCase(
    private val reposRepository: ReposRepository,
) {
    suspend operator fun invoke(owner: String, repo: String): List<IssueDomainModel> {
        return reposRepository.fetchRepoIssues(owner, repo)
    }
}
