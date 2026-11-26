package com.mu3az.reposapp.ui.screens.DetailsScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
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
    details: DetailsUIModel,
    onClickBack: () -> Unit,
    onClickShowIssuse: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    DetailsContent(
        details = details,
        onClickBack = onClickBack,
        onClickShowIssuse = onClickShowIssuse,
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DetailsContent(
    details: DetailsUIModel,
    onClickBack: () -> Unit,
    onClickShowIssuse: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Details") },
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
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(color = MaterialTheme.colorScheme.background)
                .padding(horizontal = 24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            AsyncImage(
                model = details.imageUrl,
                contentDescription = "${details.owner} Avatar",
                modifier = Modifier
                    .size(130.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = details.repositoryName,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "by ${details.owner}",
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "${details.starsNumber}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
                Image(
                    painter = painterResource(R.drawable.star),
                    contentDescription = "Stars",
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .size(18.dp)
                )

                Spacer(modifier = Modifier.width(20.dp))

                Text(
                    text = details.language,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
                Image(
                    painter = painterResource(R.drawable.circle),
                    contentDescription = "Language",
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .size(12.dp)
                )

                Spacer(modifier = Modifier.width(20.dp))

                Text(
                    text = "${details.forkNumber}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
                Icon(
                    painter = painterResource(R.drawable.branch_1),
                    contentDescription = "Forks",
                    modifier = Modifier
                        .padding(start = 4.dp)
                        .size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = details.description,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                textAlign = TextAlign.Start,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f, fill = false))
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { onClickShowIssuse("${details.owner}/${details.repositoryName}") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .padding(bottom = 8.dp),
                shape = composeAppShape.small,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
            ) {
                Text(
                    text = "Show Issues",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSecondary
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview
@Composable
private fun DetailsContentPreview() {
    FirstComposeAppTheme {
        DetailsContent(
            details = DetailsUIModel(
                imageUrl = "",
                repositoryName = "Sample Repo",
                starsNumber = 1250,
                language = "Kotlin",
                forkNumber = 340,
                description = "This is a sample description of the repository to demonstrate the layout and design.",
                owner = "SampleOwner"
            ),
            onClickBack = {},
            onClickShowIssuse = {}
        )
    }
}
