package com.mu3az.reposapp.ui.screens.DetailsScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mu3az.reposapp.R
import com.mu3az.reposapp.ui.models.DetailsUIModel
import com.mu3az.reposapp.ui.theme.FirstComposeAppTheme
import com.mu3az.reposapp.ui.theme.composeAppShape


@Composable
fun DetailsScreen(
    modifier: Modifier = Modifier, details: DetailsUIModel,
    onClickBack: () -> Unit, onClickShowIssuse: (String) -> Unit,
) {
    DetailsContent(details, onClickBack, onClickShowIssuse)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DetailsContent(
    details: DetailsUIModel,
    onClickBack: () -> Unit,
    onClickShowIssuse: (String) -> Unit,
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(text = "Details")
                },
                navigationIcon = {
                    IconButton(onClick = onClickBack)
                    {
                        Icon(
                            contentDescription = " ",
                            painter = painterResource(id = R.drawable.arrow_back)
                        )


                    }
                })

        }) { innerBading: PaddingValues ->
        Column(
            modifier = Modifier
                .padding(innerBading)
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background),
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            AsyncImage(
                model = details.imageUrl,
                contentDescription = "Google logo",
                modifier = Modifier
                    .size(170.dp)
                    .padding(top = 10.dp)
            )
            Spacer(Modifier.padding(5.dp))

            Text(details.repositoryName, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.padding(10.dp))

            Row {
                Text(details.starsNumber.toString())
                Image(
                    contentDescription = "star",
                    painter = painterResource(R.drawable.star),
                    modifier = Modifier
                        .padding(start = 5.dp)
                        .size(20.dp)
                )
                Spacer(Modifier.padding(10.dp))

                Text(details.language)
                Image(
                    contentDescription = " ",
                    painter = painterResource(R.drawable.circle)
                )
                Spacer(Modifier.padding(10.dp))

                Text(details.forkNumber.toString())
                Icon(
                    contentDescription = "",
                    painter = painterResource(R.drawable.branch_1),
                    modifier = Modifier.size(40.dp)
                )

            }
            Text(
                details.description,
                fontSize = 30.sp, modifier = Modifier
                    .padding(horizontal = 40.dp)
                    .weight(1f)
            )

            Button(
                onClick = { onClickShowIssuse("${details.owner}/${details.repositoryName}/") }, modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp)
                    .padding(bottom = 20.dp),
                shape = composeAppShape.small,
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.secondary)
            ) {
                Text("Show Issues", color = MaterialTheme.colorScheme.onSecondary)
            }

        }
    }
}

@Preview
@Composable
private fun zz() {
    FirstComposeAppTheme {

        DetailsContent(
            details = DetailsUIModel("qq", "qq", 10, "qq", 20, "qq","z"),
            onClickBack = {},
            onClickShowIssuse = {})
    }
}