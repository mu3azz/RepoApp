package com.mu3az.reposapp.ui.screens.issuesScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mu3az.reposapp.R
import com.mu3az.reposapp.ui.models.IssueUIMdel
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.components.RepositoryItemLoading
import com.mu3az.reposapp.ui.screens.issuesScreen.components.issueItem
import com.mu3az.reposapp.ui.screens.issuesScreen.viewModel.IssuesUiState
import com.mu3az.reposapp.ui.screens.issuesScreen.viewModel.IssuesViewModel
import com.mu3az.reposapp.ui.screens.networkErrorScreen.NetworkErrorContent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IssuesContent(
    owner: String,
    repo: String,
    onClickBack: () -> Unit,
    onClickIssue: (IssueUIMdel) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: IssuesViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(owner, repo) {
        viewModel.loadIssues(owner, repo)
    }

    when (val state = uiState) {
        is IssuesUiState.Loading -> {
            Scaffold(
                modifier = modifier.fillMaxSize(),
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text(text = "Issues") },
                        navigationIcon = {
                            IconButton(onClick = onClickBack) {
                                Icon(
                                    painter = painterResource(id = R.drawable.arrow_back),
                                    contentDescription = "Back"
                                )
                            }
                        }
                    )
                }
            ) { innerPadding ->
                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(horizontal = 8.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(10) {
                        RepositoryItemLoading()
                    }
                }
            }
        }

        is IssuesUiState.Error -> {
            NetworkErrorContent(
                title = "Issues",
                errorMessage = state.message,
                onRetry = { viewModel.loadIssues(owner, repo) },
                onBack = onClickBack
            )
        }

        is IssuesUiState.Empty -> {
            Scaffold(
                modifier = modifier.fillMaxSize(),
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text(text = "Issues") },
                        navigationIcon = {
                            IconButton(onClick = onClickBack) {
                                Icon(
                                    painter = painterResource(id = R.drawable.arrow_back),
                                    contentDescription = "Back"
                                )
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_issue),
                            contentDescription = "No Issues",
                            modifier = Modifier.size(56.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "No Issues Found",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "This repository doesn't have any open issues.",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }

        is IssuesUiState.Success -> {
            Scaffold(
                modifier = modifier.fillMaxSize(),
                topBar = {
                    CenterAlignedTopAppBar(
                        title = { Text(text = "Issues") },
                        navigationIcon = {
                            IconButton(onClick = onClickBack) {
                                Icon(
                                    painter = painterResource(id = R.drawable.arrow_back),
                                    contentDescription = "Back"
                                )
                            }
                        }
                    )
                }
            ) { innerPadding ->
                LazyColumn(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(horizontal = 8.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    items(items = state.issues, key = { it.id }) { issue ->
                        issueItem(
                            issue = issue,
                            onClick = { onClickIssue(issue) }
                        )
                    }
                }
            }
        }
    }
}
