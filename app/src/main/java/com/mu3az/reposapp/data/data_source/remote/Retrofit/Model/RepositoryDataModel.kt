package com.mu3az.reposapp.data.data_source.remote.Retrofit.Model

import com.google.gson.annotations.SerializedName

data class RepositoryDataModel(
    @SerializedName("total_count")
    val totalCount: Int,
    @SerializedName("incomplete_results")
    val incompleteResults: Boolean,
    @SerializedName("items")
    val repos: List<Repository>,
) {}
