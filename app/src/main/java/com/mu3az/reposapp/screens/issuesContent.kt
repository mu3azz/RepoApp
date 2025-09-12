package com.mu3az.reposapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mu3az.reposapp.R
import com.mu3az.reposapp.data.IssueDataClass
import com.mu3az.reposapp.screens.component.issueItem

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun issuesContent(issues : List<IssueDataClass>){
    Scaffold (
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {Text(text = "issues",
                modifier = Modifier.padding(horizontal = 120.dp))},
                navigationIcon = {IconButton(
                    onClick = {},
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
            items(issues){issue->
                issueItem(issue)
                HorizontalDivider(thickness = 1.dp,
                    modifier = Modifier.padding(top =5.dp))

            }
        }

    }

}





