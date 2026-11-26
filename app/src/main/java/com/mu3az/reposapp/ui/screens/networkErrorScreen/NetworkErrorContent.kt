package com.mu3az.reposapp.ui.screens.networkErrorScreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mu3az.reposapp.R
import com.mu3az.reposapp.ui.theme.FirstComposeAppTheme
import com.mu3az.reposapp.ui.theme.LightGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NetworkErrorContent(
    modifier: Modifier = Modifier,
    title: String = "Something went wrong",
    errorMessage: String = "Network connection error. Please check your internet connection and try again.",
    onRetry: () -> Unit,
    onBack: (() -> Unit)? = null
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = title) },
                navigationIcon = {
                    if (onBack != null) {
                        IconButton(onClick = onBack) {
                            Icon(
                                painter = painterResource(id = R.drawable.arrow_back),
                                contentDescription = "Back"
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Connection Error",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = errorMessage,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(28.dp))

            Button(
                onClick = onRetry,
                border = BorderStroke(width = 2.dp, color = LightGreen),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = LightGreen),
                shape = MaterialTheme.shapes.small,
                modifier = Modifier
                    .size(width = 180.dp, height = 48.dp)
            ) {
                Text(text = "Try Again", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            }
        }
    }
}

@Preview
@Composable
private fun NetworkErrorContentPreview() {
    FirstComposeAppTheme {
        NetworkErrorContent(
            onRetry = {}
        )
    }
}
