package com.mu3az.reposapp.Retrofit

import com.mu3az.reposapp.Retrofit.Model.RepositoryDataModel
import retrofit2.Response
import retrofit2.http.GET

interface ReposService {
    @GET(Constanse.ENDPOINT)
    suspend fun getRepositories(): Response<RepositoryDataModel>

}