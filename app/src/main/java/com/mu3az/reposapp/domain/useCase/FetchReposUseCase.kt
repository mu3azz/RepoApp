package com.mu3az.reposapp.domain.useCase

import com.mu3az.reposapp.domain.model.RepositoryDomainModel
import com.mu3az.reposapp.domain.repositorys.ReposRepository

class FetchReposUseCase(
    private val reposRepositorys: ReposRepository,
) {
    suspend operator fun invoke(): List<RepositoryDomainModel> {

        return reposRepositorys.feachRepos()
    }
}