package com.mu3az.reposapp.ui.screens.issuesScreen

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.mu3az.reposapp.R
import com.mu3az.reposapp.data.data_source.remote.Retrofit.Model.IssueDataModel
import com.mu3az.reposapp.data.data_source.remote.Retrofit.provideGitHubRetrofit
import com.mu3az.reposapp.mapper.ToIssueUIModel
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.components.RepositoryItemLoading
import com.mu3az.reposapp.ui.screens.issuesScreen.components.issueItem

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun IssuesContent(owner: String, rpeo: String, onClickBack:()-> Unit){
    var issues by remember { mutableStateOf<List<IssueDataModel>>(emptyList()) }

    LaunchedEffect(Unit) {
        try {
            val response = provideGitHubRetrofit().getRepoIssues(owner,rpeo)
          issues=response
        }catch (e: Exception){
            e.printStackTrace()

        }
    }

    Scaffold (
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {Text(text = "issues",
                modifier = Modifier.padding(horizontal = 120.dp))},
                navigationIcon = {IconButton(
                    onClick = onClickBack,
                    content = {
                       Icon(contentDescription = "",
                           painter = painterResource(id = R.drawable.arrow_back),)
                    }

                )},
            )
        }

    ){ innerPadding ->


        LazyColumn (
            modifier = Modifier
                .padding(innerPadding)
                .padding(horizontal = 3.dp),
            contentPadding = PaddingValues(5.dp)){
            if (issues.isEmpty()){
                items(10){issue->
                  RepositoryItemLoading()
                }
            }else {
                issues.let { issuess->
                    items(items = issuess.ToIssueUIModel()) { issue ->
                        issueItem(issue)
                        HorizontalDivider(
                            thickness = 1.dp,
                            modifier = Modifier.padding(top = 5.dp)
                        )

                    } }

            }
        }

    }

}





