package com.mu3az.reposapp.ui.AppNavigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mu3az.reposapp.ui.models.DetailsUIModel
import com.mu3az.reposapp.ui.models.IssueUIMdel
import com.mu3az.reposapp.ui.screens.DetailsScreen.DetailsScreen
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.GitHubRepositoriessScreen
import com.mu3az.reposapp.ui.screens.issueDetailsScreen.IssueDetailsScreen
import com.mu3az.reposapp.ui.screens.issuesScreen.IssuesContent

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AppDestinations.githubReposScreen,
        modifier = modifier
    ) {
        composable(AppDestinations.githubReposScreen) {
            GitHubRepositoriessScreen(
                onClickRepo = { repoPath ->
                    navController.navigate(AppDestinations.detailsScreen + repoPath)
                }
            )
        }
        composable(
            "${AppDestinations.detailsScreen}/{name}/{imageUrl}/{stars}/{language}/{forks}/{description}/{owner}",
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("imageUrl") { type = NavType.StringType },
                navArgument("stars") { type = NavType.IntType },
                navArgument("language") { type = NavType.StringType },
                navArgument("forks") { type = NavType.IntType },
                navArgument("description") { type = NavType.StringType },
                navArgument("owner") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val imageUrl = backStackEntry.arguments?.getString("imageUrl") ?: ""
            val stars = backStackEntry.arguments?.getInt("stars") ?: 0
            val language = backStackEntry.arguments?.getString("language") ?: ""
            val forks = backStackEntry.arguments?.getInt("forks") ?: 0
            val description = backStackEntry.arguments?.getString("description") ?: ""
            val owner = backStackEntry.arguments?.getString("owner") ?: ""

            DetailsScreen(
                onClickBack = {
                    navController.popBackStack()
                },
                onClickShowIssuse = {
                    navController.navigate("${AppDestinations.issuesScreen}/$owner/$name")
                },
                details = DetailsUIModel(
                    imageUrl = imageUrl,
                    repositoryName = name,
                    starsNumber = stars,
                    language = language,
                    forkNumber = forks,
                    description = description,
                    owner = owner
                )
            )
        }
        composable(
            "${AppDestinations.issuesScreen}/{owner}/{repo}",
            arguments = listOf(
                navArgument("owner") { type = NavType.StringType },
                navArgument("repo") { type = NavType.StringType }
            )
        ) { backStack ->
            val owner = backStack.arguments?.getString("owner") ?: ""
            val repo = backStack.arguments?.getString("repo") ?: ""

            IssuesContent(
                owner = owner,
                repo = repo,
                onClickBack = {
                    navController.popBackStack()
                },
                onClickIssue = { issue ->
                    val safeTitle = Uri.encode(issue.name.ifBlank { "Issue" })
                    val safeState = Uri.encode(issue.isOpend.ifBlank { "open" })
                    val safeAuthor = Uri.encode(issue.author.ifBlank { "Unknown" })
                    val safeAvatar = Uri.encode(issue.authorAvatar.ifBlank { "none" })
                    val safeDate = Uri.encode(issue.date.ifBlank { "Unknown date" })
                    val safeBody = Uri.encode(issue.body.ifBlank { "No description provided." })

                    navController.navigate(
                        "${AppDestinations.issueDetailsScreen}/${issue.number}/$safeTitle/$safeState/$safeAuthor/$safeAvatar/$safeDate/$safeBody"
                    )
                }
            )
        }
        composable(
            "${AppDestinations.issueDetailsScreen}/{number}/{title}/{state}/{author}/{authorAvatar}/{date}/{body}",
            arguments = listOf(
                navArgument("number") { type = NavType.IntType },
                navArgument("title") { type = NavType.StringType },
                navArgument("state") { type = NavType.StringType },
                navArgument("author") { type = NavType.StringType },
                navArgument("authorAvatar") { type = NavType.StringType },
                navArgument("date") { type = NavType.StringType },
                navArgument("body") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val number = backStackEntry.arguments?.getInt("number") ?: 0
            val title = backStackEntry.arguments?.getString("title") ?: ""
            val state = backStackEntry.arguments?.getString("state") ?: ""
            val author = backStackEntry.arguments?.getString("author") ?: ""
            val authorAvatar = backStackEntry.arguments?.getString("authorAvatar") ?: ""
            val date = backStackEntry.arguments?.getString("date") ?: ""
            val body = backStackEntry.arguments?.getString("body") ?: ""

            IssueDetailsScreen(
                issue = IssueUIMdel(
                    number = number,
                    name = title,
                    isOpend = state,
                    author = author,
                    authorAvatar = authorAvatar,
                    date = date,
                    body = body
                ),
                onClickBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
