package com.mu3az.reposapp.domain.mapper

import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.IssueDataModel
import com.mu3az.reposapp.domain.model.IssueDomainModel

fun List<IssueDataModel>.toIssueDomainModel(): List<IssueDomainModel> {
    return this.map { issue ->
        IssueDomainModel(
            id = issue.id,
            number = issue.number,
            title = issue.title,
            state = issue.state,
            author = issue.user.login,
            authorAvatar = issue.user.avatar_url,
            createdAt = issue.created_at,
            body = issue.body,
            comments = issue.comments
        )
    }
}
