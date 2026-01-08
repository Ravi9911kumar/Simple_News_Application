package com.example.newsapp.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navDeepLink
import com.example.newsapp.Screens.NewsDetailScreen
import com.example.newsapp.Screens.detailspage
import com.example.newsapp.Screens.homepage


import com.example.newsapp.Screens.routes
import com.example.newsapp.Screens.userdataUi
import com.example.newsapp.models.MyViewModel
import kotlin.toString

@Composable
fun AppNavigation(viewModel: MyViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = routes.homepage.toString()) {
        composable(routes.homepage.toString()) {
           homepage(viewModel,navController)
        }
        composable(
            "newsDetail/{title}/{imgUrl}/{description}/{authors}/{publishedAt}"
        ) { backStackEntry ->
            val title=backStackEntry.arguments?.getString("title").let { Uri.decode(it) } ?: "No Title"
                       val imgUrl = backStackEntry.arguments?.getString("imgUrl")?.let { Uri.decode(it) } ?: ""
            val description = backStackEntry.arguments?.getString("description")?.let { Uri.decode(it) } ?: "No Description"
            val authors = backStackEntry.arguments?.getString("authors")?.let { Uri.decode(it) } ?: "Unknown Author"
            val publishedAt = backStackEntry.arguments?.getString("publishedAt")?.let { Uri.decode(it) } ?: "Unknown Date"

            NewsDetailScreen(navController,title,imgUrl,description,authors,publishedAt)

        }
    }
}

