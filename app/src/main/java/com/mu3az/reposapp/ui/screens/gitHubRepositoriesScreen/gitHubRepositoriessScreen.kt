package com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen

import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.components.RepositoriesItem
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.components.RepositoryItemLoading
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.viewModel.ReposUiState
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.viewModel.RepositoryListViewModel
import com.mu3az.reposapp.ui.screens.networkErrorScreen.NetworkErrorContent

@Composable
fun GitHubRepositoriessScreen(
    modifier: Modifier = Modifier,
    onClickRepo: (String) -> Unit,
) {
    GitHubRepoContent(modifier = modifier, onClickRepo = onClickRepo)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GitHubRepoContent(
    modifier: Modifier = Modifier,
    onClickRepo: (String) -> Unit,
) {
    val viewModel: RepositoryListViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {
        is ReposUiState.Loading -> {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text(text = "Repositories") }
                    )
                }
            ) { innerPadding ->
                LazyColumn(modifier = modifier.padding(innerPadding)) {
                    items(10) {
                        RepositoryItemLoading()
                    }
                }
            }
        }

        is ReposUiState.Error -> {
            NetworkErrorContent(
                errorMessage = state.message,
                onRetry = { viewModel.loadRepos() }
            )
        }

        is ReposUiState.Success -> {
            Scaffold(
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text(text = "Repositories") }
                    )
                }
            ) { innerPadding ->
                LazyColumn(modifier = modifier.padding(innerPadding)) {
                    items(items = state.repos, key = { it.id }) { repo ->
                        RepositoriesItem(
                            repo = repo,
                            onClickRepo = {
                                val encodedName = Uri.encode(repo.name)
                                val encodedImageUrl = Uri.encode(repo.avatarRes)
                                val safeDescription = if (repo.description.isBlank()) "No description provided" else repo.description
                                val encodedDescription = Uri.encode(safeDescription)
                                val safeLanguage = if (repo.language.isBlank()) "Unknown" else repo.language
                                val encodedLanguage = Uri.encode(safeLanguage)
                                val encodedOwner = Uri.encode(repo.owner)

                                onClickRepo(
                                    "/$encodedName/$encodedImageUrl/${repo.stars}/$encodedLanguage/${repo.forks}/$encodedDescription/$encodedOwner"
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}
