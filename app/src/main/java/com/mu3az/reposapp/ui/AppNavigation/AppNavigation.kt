package com.mu3az.reposapp.ui.AppNavigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mu3az.reposapp.ui.models.DetailsUIModel
import com.mu3az.reposapp.data.data_source.local.dummy.DummyData
import com.mu3az.reposapp.ui.screens.DetailsScreen.DetailsScreen
import com.mu3az.reposapp.ui.screens.gitHubRepositoriesScreen.GitHubRepositoriessScreen
import com.mu3az.reposapp.ui.screens.issuesScreen.IssuesContent

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppDestinations.githubReposScreen) {
        composable(AppDestinations.githubReposScreen) {
            val reposDummy = DummyData.Repositorys
            GitHubRepositoriessScreen(
                onClickRepo = { repo ->
                    navController.navigate(AppDestinations.detailsScreen + repo)
                })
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
            )) { backStackEntry ->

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
                }, onClickShowIssuse = {
                    navController.navigate("${AppDestinations.issuesScreen}/${owner}/${name}")
                },
                details = DetailsUIModel(
                    imageUrl = imageUrl,
                    name,
                    stars,
                    language,
                    forks,
                    description,
                    owner
                )
            )
        }
        composable("${AppDestinations.issuesScreen}/{owner}/{repo}"
        , arguments = listOf(
                navArgument("owner") { type = NavType.StringType },
                navArgument("repo") { type = NavType.StringType }
        )
        ) {backStack->
            val owner =backStack.arguments?.getString("owner")?:""
            val repo =backStack.arguments?.getString("repo")?:""


            val issuesDummy = DummyData.Issues
            IssuesContent(
                owner=owner,
                rpeo = repo,
                onClickBack = {
                    navController.popBackStack()
                })

        }


    }
}