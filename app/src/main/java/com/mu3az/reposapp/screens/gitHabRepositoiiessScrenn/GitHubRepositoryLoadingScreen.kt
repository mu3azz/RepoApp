@file:OptIn(ExperimentalMaterial3Api::class)

package com.mu3az.reposapp.screens.gitHabRepositoiiessScrenn

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mu3az.reposapp.screens.gitHabRepositoiiessScrenn.components.RepositoryItemLoading


@Composable
fun gitHabRepositoiiessLoadingScrenn(modifier: Modifier = Modifier) {
    Scaffold(topBar = {
        CenterAlignedTopAppBar(
            title = {
                Text("repos")
            }
        )
    }

    ) { innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
     items(10) {

         RepositoryItemLoading()
     }
        }
    }
}

@Preview
@Composable
private fun prev() {
    gitHabRepositoiiessLoadingScrenn()
}