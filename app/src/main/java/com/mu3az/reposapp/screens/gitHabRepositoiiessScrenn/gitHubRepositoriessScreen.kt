package com.mu3az.reposapp.screens.gitHabRepositoiiessScrenn

import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mu3az.reposapp.screens.gitHabRepositoiiessScrenn.components.RepositoriesItem
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.mu3az.reposapp.Retrofit.Model.RepositoryDataModel
import com.mu3az.reposapp.Retrofit.provideGitHubRetrofit
import com.mu3az.reposapp.data.RepositoryUIModel
import com.mu3az.reposapp.mapper.ToReposUIModel
import com.mu3az.reposapp.screens.gitHabRepositoiiessScrenn.components.RepositoryItemLoading

@Composable
fun GitHubRepositoriessScreen(
    modifier: Modifier = Modifier,

    onClickRepo: (String) -> Unit,
) {
    GitHubRepoContent(onClickRepo = onClickRepo)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun GitHubRepoContent(
    modifier: Modifier = Modifier,
    onClickRepo: (String) -> Unit,
) {
    var repos by remember { mutableStateOf<RepositoryDataModel?>(null) }

    LaunchedEffect(Unit) {
        try {
            val response = provideGitHubRetrofit().getRepositories()
            if (response.isSuccessful) {
                repos = response.body()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Repositories") },
                navigationIcon = {
                }
            )
        }
    ) { innerPadding ->

        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            if (repos == null) {
                items(10) {
                    RepositoryItemLoading()
                }
            } else {
                repos?.let { reposList ->
                    items(items = reposList.ToReposUIModel()) { repo ->
                        val incodedImage = Uri.encode(repo.avatarRes)

                        RepositoriesItem(
                            repo,
                            onClickRepo = {
                                val encodedImageUrl = Uri.encode(repo.avatarRes)
                                val encodedDescription = Uri.encode(repo.description ?: "")
                                val encodedLanguage = Uri.encode(repo.language ?: "Unknown")

                                onClickRepo(
                                    "/${repo.name}/$encodedImageUrl/${repo.stars}/$encodedLanguage/${repo.forks}/$encodedDescription"
                                )
                            }
                        )
                    }
                }
            }
        }

    }
}
