package com.mu3az.reposapp.data.data_source.remote.Retrofit

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

fun
        provideGitHubRetrofit(): ReposService {
    return Retrofit.Builder()
        .baseUrl(Constanse.BASE_URL)
        .addConverterFactory(
            GsonConverterFactory.create()
        ).build().create(ReposService::class.java)
}