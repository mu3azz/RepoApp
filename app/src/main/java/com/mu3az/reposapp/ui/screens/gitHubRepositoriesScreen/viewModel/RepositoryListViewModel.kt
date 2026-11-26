package com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mu3az.reposapp.data.data_source.remote.RemoteDataSource
import com.mu3az.reposapp.data.data_source.remote.Retrofit.provideGitHubRetrofit
import com.mu3az.reposapp.data.repositorys.ReposRepositoryImpl
import com.mu3az.reposapp.domain.useCase.FetchReposUseCase
import com.mu3az.reposapp.ui.mapper.ToReposUiModel
import com.mu3az.reposapp.ui.models.RepositoryUIModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface ReposUiState {
    data object Loading : ReposUiState
    data class Success(val repos: List<RepositoryUIModel>) : ReposUiState
    data class Error(val message: String) : ReposUiState
}

class RepositoryListViewModel(
    private val fetchReposUseCase: FetchReposUseCase = FetchReposUseCase(
        ReposRepositoryImpl(RemoteDataSource(provideGitHubRetrofit()))
    )
) : ViewModel() {

    private val _uiState = MutableStateFlow<ReposUiState>(ReposUiState.Loading)
    val uiState: StateFlow<ReposUiState> = _uiState.asStateFlow()

    init {
        loadRepos()
    }

    fun loadRepos() {
        viewModelScope.launch {
            _uiState.value = ReposUiState.Loading
            try {
                val repos = fetchReposUseCase().ToReposUiModel()
                _uiState.value = ReposUiState.Success(repos)
            } catch (e: Exception) {
                _uiState.value = ReposUiState.Error(e.localizedMessage ?: "Something went wrong")
            }
        }
    }

    suspend fun fetchRepos(): List<RepositoryUIModel> {
        return fetchReposUseCase().ToReposUiModel()
    }
}
