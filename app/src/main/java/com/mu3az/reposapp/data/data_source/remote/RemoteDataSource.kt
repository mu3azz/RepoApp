package com.mu3az.reposapp.data.data_source.remote

import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.IssueDataModel
import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.RepositoryDataModel
import com.mu3az.reposapp.data.data_source.remote.Retrofit.ReposService

class RemoteDataSource(
    private val reposApi: ReposService,
) {
    suspend fun fetchRepos(): RepositoryDataModel {
        val response = reposApi.getRepositories()
        if (response.isSuccessful && response.body() != null) {
            return response.body()!!
        } else {
            throw Exception("Failed to fetch repositories: ${response.code()} ${response.message()}")
        }
    }

    suspend fun fetchRepoIssues(owner: String, repo: String): List<IssueDataModel> {
        return reposApi.getRepoIssues(owner, repo)
    }
}
