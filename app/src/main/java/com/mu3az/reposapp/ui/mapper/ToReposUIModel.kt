package com.mu3az.reposapp.ui.mapper

import com.mu3az.reposapp.domain.model.RepositoryDomainModel
import com.mu3az.reposapp.ui.models.RepositoryUIModel

fun List< RepositoryDomainModel>.ToReposUiModel(): List<RepositoryUIModel> {
return map { repositoryDomainModel ->




         RepositoryUIModel(
             id = repositoryDomainModel.id,
             name = repositoryDomainModel.name,
             owner = repositoryDomainModel.owner,
             description = repositoryDomainModel.description,
             stars = repositoryDomainModel.stars,
             avatarRes = repositoryDomainModel.avatarRes,
             language = repositoryDomainModel.language,
             forks = repositoryDomainModel.forks
         )

}
}