package com.mu3az.reposapp.screens.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mu3az.reposapp.R
import com.mu3az.reposapp.data.IssueDataClass

@Composable
fun issueItem(issue : IssueDataClass) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .height(95.dp)) {
        Row(modifier = Modifier
            .fillMaxWidth()
            .padding( 3.dp)
            .weight(1f)) {
            Image(
                contentDescription = "",
                painter = painterResource(R.drawable.ic_issue),
                modifier = Modifier
                    .padding(bottom = 40.dp, end = 5.dp)
                    .size(40.dp)

            )
            Column ( verticalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(vertical = 4.dp)){
                Text(
                    issue.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                    )
                Text("NONE")
                Row {
                    Text("Created At :", fontWeight = FontWeight.Bold)
                    Text(issue.date)
                }

            }
            var opend: String = "Not Opend"
            if (issue.isOpend)
                opend="Opend"
            Text(opend,
                modifier = Modifier
                    .padding(end = 10.dp))

        }
    }
}