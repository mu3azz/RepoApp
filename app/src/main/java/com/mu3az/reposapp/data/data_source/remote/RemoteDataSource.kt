package com.mu3az.reposapp.data.data_source.remote

import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.RepositoryDataModel
import com.mu3az.reposapp.data.data_source.remote.Retrofit.ReposService

class RemoteDataSource(
    private val reposApi: ReposService,
) {
    suspend fun fechRepos(): RepositoryDataModel {
        try {


            return reposApi.getRepositories().body() as RepositoryDataModel
        } catch (e: Exception) {
            throw e
        }
    }
}