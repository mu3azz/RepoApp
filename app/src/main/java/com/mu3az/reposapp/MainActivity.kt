package com.mu3az.reposapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.mu3az.reposapp.data.IssueDataClass
import com.mu3az.reposapp.screens.issuesContent
import com.mu3az.reposapp.ui.theme.ReposAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val issues =getlist()
            issuesContent(issues)

        }

    }
}
fun getlist(): List<IssueDataClass>{
    val issuesList = listOf(
        IssueDataClass("Crash on Login", "2023-11-02, 9:38 AM", true),
        IssueDataClass("UI not responsive", "2023-11-03, 2:15 PM", false),
        IssueDataClass("Slow API response", "2023-11-05, 11:00 AM", true),
        IssueDataClass("Error 404 on profile", "2023-11-06, 10:30 AM", true),
        IssueDataClass("Dark mode bug", "2023-11-07, 1:20 PM", false),
        IssueDataClass("Notification not showing", "2023-11-08, 5:45 PM", true),
        IssueDataClass("App freezes on settings", "2023-11-09, 8:10 AM", false),
        IssueDataClass("Login button misaligned", "2023-11-10, 9:50 AM", true),
        IssueDataClass("Image upload fails", "2023-11-11, 7:15 PM", true),
        IssueDataClass("Search not returning results", "2023-11-12, 4:00 PM", false),
        IssueDataClass("Crash on rotate screen", "2023-11-13, 11:25 AM", true),
        IssueDataClass("Keyboard overlaps input", "2023-11-14, 3:40 PM", false),
        IssueDataClass("Memory leak detected", "2023-11-15, 12:05 PM", true),
        IssueDataClass("No internet error handling", "2023-11-16, 6:30 PM", true),
        IssueDataClass("Payment gateway timeout", "2023-11-17, 8:00 AM", false),
        IssueDataClass("App icon missing", "2023-11-18, 9:45 AM", true),
        IssueDataClass("Push token not updating", "2023-11-19, 1:10 PM", true),
        IssueDataClass("Font size too small", "2023-11-20, 2:55 PM", false),
        IssueDataClass("Translation issue in Arabic", "2023-11-21, 5:25 PM", true),
        IssueDataClass("Battery drain issue", "2023-11-22, 7:45 AM", false)
    )
    return issuesList
}