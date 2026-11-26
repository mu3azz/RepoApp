package com.mu3az.reposapp.data.repositorys

import com.mu3az.reposapp.data.data_source.remote.RemoteDataSource
import com.mu3az.reposapp.domain.mapper.ToReposDomainModel
import com.mu3az.reposapp.domain.mapper.toIssueDomainModel
import com.mu3az.reposapp.domain.model.IssueDomainModel
import com.mu3az.reposapp.domain.model.RepositoryDomainModel
import com.mu3az.reposapp.domain.repositorys.ReposRepository

class ReposRepositoryImpl(private val remoteDataSource: RemoteDataSource) : ReposRepository {
    override suspend fun fetchRepos(): List<RepositoryDomainModel> {
        return remoteDataSource.fetchRepos().ToReposDomainModel()
    }

    override suspend fun fetchRepoIssues(owner: String, repo: String): List<IssueDomainModel> {
        return remoteDataSource.fetchRepoIssues(owner, repo).toIssueDomainModel()
    }
}
