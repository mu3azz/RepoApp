package com.mu3az.reposapp.screens.gitHabRepositoiiessScrenn.components

import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mu3az.reposapp.ui.theme.light_gray

@Composable
fun RepositoryItemLoading(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth().padding(5.dp)
    ) {
        Row(Modifier.fillMaxWidth().padding(bottom = 10.dp)) {
            Box(
                Modifier
                    .padding(start = 12.dp, top = 12.dp, end = 12.dp)
                    .size(60.dp)
                    .background(color = light_gray, CircleShape)

            ) { }
            Column(Modifier.fillMaxWidth().padding(12.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Box(
                        Modifier
                            .size(width = 130.dp, height = 15.dp)
                            .background(color = light_gray, CircleShape)
                    ) {
                    }
                    Box(
                        Modifier
                            .size(width = 50.dp, height = 15.dp)
                            .background(color = light_gray, CircleShape)
                    ) {
                    }

                }
                Box(
                    Modifier.padding(top = 12.dp)
                        .size(width = 130.dp, height = 15.dp)
                        .background(color = light_gray, CircleShape)
                ) {
                }
                Box(
                    Modifier.padding(top = 12.dp)
                        .size(width = 270.dp, height = 25.dp)
                        .background(color = light_gray, CircleShape)
                ) {
                }

            }
        }
        HorizontalDivider(Modifier.fillMaxWidth(), thickness = 1.dp, color = light_gray)
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun prev() {
    RepositoryItemLoading()

}