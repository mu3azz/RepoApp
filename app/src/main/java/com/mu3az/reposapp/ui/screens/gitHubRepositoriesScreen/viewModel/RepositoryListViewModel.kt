package com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.viewModel

import androidx.lifecycle.ViewModel
import com.mu3az.reposapp.domain.useCase.FetchReposUseCase
import com.mu3az.reposapp.ui.mapper.ToReposUiModel
import com.mu3az.reposapp.ui.models.RepositoryUIModel

class RepositoryListViewModel(private val fetchReposUseCase: FetchReposUseCase) : ViewModel() {
    suspend fun fetchRepos(): List<RepositoryUIModel> {

        return fetchReposUseCase().ToReposUiModel()
    }
}