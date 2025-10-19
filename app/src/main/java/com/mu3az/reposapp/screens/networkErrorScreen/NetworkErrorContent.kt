package com.mu3az.reposapp.screens.networkErrorScreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mu3az.reposapp.ui.theme.FirstComposeAppTheme
import com.mu3az.reposapp.ui.theme.LightGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NetworkErrorContent(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = {
                Text("Examble")
            })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {},
                border = BorderStroke(
                    width = 2.dp,
                    color = LightGreen
                ),
                colors = ButtonColors(
                    contentColor = LightGreen,
                    containerColor = Color.Transparent,
                    disabledContentColor = Color.DarkGray,
                    disabledContainerColor = Color.DarkGray

                )
                ,
                shape = MaterialTheme .shapes.extraSmall,
                modifier = Modifier.size( width = 170.dp, height = 50.dp).padding(bottom = 10.dp)
            ) {
                Text("try again")
            }


        }

    }

}

@Preview
@Composable
private fun zz() {
    FirstComposeAppTheme {
        NetworkErrorContent()
    }
}