package com.mu3az.reposapp.ui.screens.issuesScreen.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mu3az.reposapp.data.data_source.remote.RemoteDataSource
import com.mu3az.reposapp.data.data_source.remote.Retrofit.provideGitHubRetrofit
import com.mu3az.reposapp.data.repositorys.ReposRepositoryImpl
import com.mu3az.reposapp.domain.useCase.FetchIssuesUseCase
import com.mu3az.reposapp.ui.mapper.toIssueUIModel
import com.mu3az.reposapp.ui.models.IssueUIMdel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface IssuesUiState {
    data object Loading : IssuesUiState
    data class Success(val issues: List<IssueUIMdel>) : IssuesUiState
    data object Empty : IssuesUiState
    data class Error(val message: String) : IssuesUiState
}

class IssuesViewModel(
    private val fetchIssuesUseCase: FetchIssuesUseCase = FetchIssuesUseCase(
        ReposRepositoryImpl(RemoteDataSource(provideGitHubRetrofit()))
    )
) : ViewModel() {

    private val _uiState = MutableStateFlow<IssuesUiState>(IssuesUiState.Loading)
    val uiState: StateFlow<IssuesUiState> = _uiState.asStateFlow()

    fun loadIssues(owner: String, repo: String) {
        viewModelScope.launch {
            _uiState.value = IssuesUiState.Loading
            try {
                val issues = fetchIssuesUseCase(owner, repo).toIssueUIModel()
                if (issues.isEmpty()) {
                    _uiState.value = IssuesUiState.Empty
                } else {
                    _uiState.value = IssuesUiState.Success(issues)
                }
            } catch (e: Exception) {
                _uiState.value = IssuesUiState.Error(e.localizedMessage ?: "Failed to load issues")
            }
        }
    }
}
