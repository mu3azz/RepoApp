package com.mu3az.reposapp.mapper

import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.IssueDataModel
import com.mu3az.reposapp.ui.models.IssueUIMdel


fun List<IssueDataModel>.ToIssueUIModel(): List<IssueUIMdel>{
return this.map { issueDataModel ->
    IssueUIMdel(issueDataModel.title.toString(),
        issueDataModel.created_at.toString(),
        issueDataModel.state.toString())

}

}