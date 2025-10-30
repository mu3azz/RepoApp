package com.mu3az.reposapp.data.data_source.remote.Retrofit

import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.IssueDataModel
import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.RepositoryDataModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ReposService {
    @GET(Constanse.ENDPOINT)
    suspend fun getRepositories(): Response<RepositoryDataModel>
    @GET("repos/{owner}/{repo}/issues")
    suspend fun getRepoIssues(
        @Path("owner") owner: String,
        @Path("repo") repo: String
    ): List<IssueDataModel>



}