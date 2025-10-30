package com.mu3az.reposapp.domain.mapper

import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.RepositoryDataModel
import com.mu3az.reposapp.domain.model.RepositoryDomainModel

fun RepositoryDataModel.ToReposDomainModel(): List<RepositoryDomainModel>{
    return repos.map { repository ->
        val id =repository.id.toInt()
        val name =repository.name
        val owner = repository.owner.login
        val discreption = repository.description?:"راجع صفحة ToReposDomainModel"
        val stars =repository.stargazers_count
        val avatarRes =repository.owner.avatar_url
        val lang =repository.language?:"راجع صفحة ToReposDomainModel"
        val forks =repository.forks_count


        RepositoryDomainModel(id,name,owner,discreption,stars,avatarRes,lang,forks)
    }
}