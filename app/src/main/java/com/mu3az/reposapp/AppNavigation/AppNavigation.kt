package com.mu3az.reposapp.AppNavigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.mu3az.reposapp.data.DetailsDataClass
import com.mu3az.reposapp.data.DummyData
import com.mu3az.reposapp.screens.DetailsScreen.DetailsScreen
import com.mu3az.reposapp.screens.gitHabRepositoiiessScrenn.GitHubRepositoriessScreen
import com.mu3az.reposapp.screens.issuesScreen.IssuesContent

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppDestinations.githubReposScreen) {
        composable(AppDestinations.githubReposScreen) {
            val reposDummy = DummyData.Repositorys
            GitHubRepositoriessScreen(
                onClickRepo = { repo->
                    navController.navigate(AppDestinations.detailsScreen+repo)
                })
        }
        composable("${AppDestinations.detailsScreen}/{name}/{imageUrl}/{stars}/{language}/{forks}/{description}",
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("imageUrl") { type = NavType.StringType },
                navArgument("stars") { type = NavType.IntType },
                navArgument("language") { type = NavType.StringType },
                navArgument("forks") { type = NavType.IntType },
                navArgument("description") { type = NavType.StringType },
            )) {backStackEntry->

            val name = backStackEntry.arguments?.getString("name")?:""
            val imageUrl =backStackEntry.arguments?.getString("imageUrl")?:""
            val stars =backStackEntry.arguments?.getInt("stars")?:0
            val language =backStackEntry.arguments?.getString("language")?:""
            val forks =backStackEntry.arguments?.getInt("forks")?:0
            val description =backStackEntry.arguments?.getString("description")?:""




            DetailsScreen(

                onClickBack = {
                    navController.popBackStack()
                }, onClickShowIssuse = {
                    navController.navigate(AppDestinations.issuesScreen)
                },
                details = DetailsDataClass(imageUrl=imageUrl,name,stars,language,forks,description)
            )
        }
        composable(AppDestinations.issuesScreen) {
            val issuesDummy = DummyData.Issues
            IssuesContent(
                issuesDummy,
                onClickBack = {
                    navController.popBackStack()
                })

        }


    }
}