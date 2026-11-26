package com.mu3az.reposapp.ui.mapper

import com.mu3az.reposapp.domain.model.IssueDomainModel
import com.mu3az.reposapp.ui.models.IssueUIMdel

fun List<IssueDomainModel>.toIssueUIModel(): List<IssueUIMdel> {
    return this.map { issue ->
        val formattedDate = issue.createdAt.take(10)
        IssueUIMdel(
            id = issue.id,
            number = issue.number,
            name = issue.title,
            date = formattedDate,
            isOpend = issue.state,
            author = issue.author,
            authorAvatar = issue.authorAvatar,
            body = if (issue.body.isNullOrBlank()) "No description provided." else issue.body,
            comments = issue.comments
        )
    }
}
