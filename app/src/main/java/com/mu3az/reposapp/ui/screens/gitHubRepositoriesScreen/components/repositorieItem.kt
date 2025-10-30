package com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.mu3az.reposapp.R
import com.mu3az.reposapp.ui.models.RepositoryUIModel

@Composable
fun RepositoriesItem(repo: RepositoryUIModel, modifier: Modifier = Modifier, onClickRepo :()-> Unit  ) {
    Card(
        onClick = onClickRepo,
        modifier = modifier.fillMaxWidth().padding(5.dp)
    ) {
        Column(modifier = Modifier.padding(bottom = 10.dp)) {
            Row(modifier = Modifier.fillMaxWidth()) {
                AsyncImage(
                    model = repo.avatarRes,
                    contentDescription = "${repo.owner} avatar",
                    modifier = Modifier
                        .clip(CircleShape)
                        .size(50.dp)
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp, top = 8.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(modifier = Modifier.padding(bottom = 4.dp), text = repo.name)
                    Text(text = repo.owner)
                }

                Row(
                    modifier = Modifier.padding(top = 8.dp, end = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = repo.stars.toString())
                    Image(
                        contentDescription = "star",
                        painter = painterResource(R.drawable.star),
                        modifier = Modifier
                            .padding(start = 5.dp)
                            .size(20.dp)
                    )
                }
            }
            Text(
                repo.description,
                modifier = Modifier.padding(start = 54.dp, top = 6.dp),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                fontSize = 15.sp
            )
        }
    }
}
